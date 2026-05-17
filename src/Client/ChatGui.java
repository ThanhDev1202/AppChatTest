/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Client;

import java.awt.event.ActionEvent;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import javax.swing.JOptionPane;

/**
 *
 * @author admin
 */
public class ChatGui extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ChatGui.class.getName());

    // --- CÁC BIẾN LOGIC CHAT ĐƯỢC THÊM VÀO ---
    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;
    private String myName;
    private String targetUser = ""; // Để trống nghĩa là đang Chat chung (Room), có tên là Chat riêng
    public ChatGui() {
        initComponents();
        connectToServer(); //kết nối tưới server
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField1 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jButton1.setText("Send");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        jLabel1.setText("Chat with User:");

        jLabel2.setText(".");

        jButton2.setText("choose User");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jScrollPane1)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 273, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jButton1))))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton2)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2)
                    .addComponent(jButton2))
                .addGap(25, 25, 25)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 181, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        //send message to user
        sendMessageAction();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        //choose user to send
        chooseUserAction();
    }//GEN-LAST:event_jButton2ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new ChatGui().setVisible(true));
    }
    private void connectToServer() {
        // Hiện hộp thoại yêu cầu người dùng nhập tên trước khi vào chat
        myName = JOptionPane.showInputDialog(this, "Nhập tên hiển thị của bạn:", "Xác thực Client", JOptionPane.PLAIN_MESSAGE);
        if (myName == null || myName.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tên không hợp lệ! Ứng dụng sẽ đóng.");
            System.exit(0);
        }
        setTitle("Chat Client - [" + myName + "]");
        try {
            // Kết nối đến Server chạy ở máy cục bộ (localhost), cổng 1234
            socket = new Socket("localhost", 1234);
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
           // Gửi dòng đầu tiên lên Server làm tên định danh của ClientHandler
            out.println(myName);
            jTextArea1.append("[HỆ THỐNG]: Đã kết nối thành công tới Server!\n");
            // Sinh một Luồng phụ (Thread) chạy ngầm để liên tục nghe dữ liệu từ Server gửi về
            new Thread(() -> {
                try {
                    String response;
                    while ((response = in.readLine()) != null) {
                        // Cập nhật tin nhắn nhận được lên màn hình lịch sử chat công khai
                        jTextArea1.append(response + "\n");
                    }
                } catch (Exception e) {
                    jTextArea1.append("[HỆ THỐNG]: Mất kết nối tới máy chủ.\n");
                }
            }).start();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Không thể kết nối đến Server! Hãy chắc chắn Server đã được bật.", "Lỗi kết nối", JOptionPane.ERROR_MESSAGE);
            System.exit(0);
        }
    }
    private void chooseUserAction() {
        // Hiển thị hộp thoại để chọn người muốn chat riêng, nếu nhập đúng tên -> chat riêng, không nhập gì -> chat all
        String input = JOptionPane.showInputDialog(this, "Nhập tên chính xác của người muốn chat riêng:\n(Để trống hoặc nhập 'all' để quay lại chat chung)", "Chọn người nhận", JOptionPane.QUESTION_MESSAGE);
        
        if (input == null) return; 
        
        String cleanInput = input.trim();
        if (cleanInput.isEmpty() || cleanInput.equalsIgnoreCase("all")) {
            targetUser = "";
            jLabel2.setText("Mọi người (Phòng chung)");
            jTextArea1.append("[HỆ THỐNG]: Bạn đã quay trở lại chế độ CHAT CHUNG.\n");
        } else {
            if (cleanInput.equalsIgnoreCase(myName)) {
                JOptionPane.showMessageDialog(this, "Bạn không thể tự chat riêng với chính mình!");
                return;
            }
            targetUser = cleanInput;
            jLabel2.setText(targetUser);
            jTextArea1.append("[HỆ THỐNG]: Chuyển sang chế độ CHAT RIÊNG với [" + targetUser + "].\n");
        }
    }    
    private void sendMessageAction() {
        String content = jTextField1.getText().trim();
        if (content.isEmpty()) return;

        if (targetUser.isEmpty()) {
            // Trường hợp 1: Đang ở chế độ Chat Chung (Room)
            out.println(content);
            jTextArea1.append("Bạn (Phòng chung): " + content + "\n");
        } else {
            // Trường hợp 2: Đang ở chế độ Chat Riêng (Private) 
            // Đóng gói dữ liệu theo chuẩn giao thức: PRIVATE//TênNgườiNhận//Nội dung văn bản
            out.println("PRIVATE// " + targetUser + " // " + content);
            jTextArea1.append("Bạn gửi riêng tới [" + targetUser + "]: " + content + "\n");
        }
        
        jTextField1.setText(""); // Xóa rỗng ô nhập liệu
        jTextField1.requestFocus(); // Đặt lại con trỏ chuột vào ô nhập liệu
    }    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}
