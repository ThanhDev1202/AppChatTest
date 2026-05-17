package Server;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler extends Thread {
    private Socket socket;
    private Server server;
    private PrintWriter out;
    private BufferedReader in;
    private String clientName;
    public ClientHandler(Socket socket, Server server) {
        this.socket = socket;
        this.server = server;
    }
    public String getClientName() {
        return this.clientName;
    }
    @Override
    public void run() {

        try {
            //khởi tạo luồng in - out
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);
            // nhận username
            clientName = in.readLine();
            // thêm vào server
            server.addClient(clientName, this);
            // thông báo vào phòng
            server.broadcast("[HE THONG]: "+ clientName+ " da tham gia phong chat!",this);
            String message;
            while ((message = in.readLine()) != null) {
   
                // private message
                if (message.startsWith("PRIVATE//")) {
                    String[] tokens =message.split("//", 3);
                    if (tokens.length == 3) {
                        String receiverName = tokens[1];
                        String privateContent = tokens[2];
                        server.sendPrivateMessage(this.clientName,receiverName,privateContent);
                    }
                }else{
                    // broadcast
                    server.broadcast(clientName + ": " + message,this);
                }
            }
        } catch (Exception e) {
            System.out.println("-> Ngat ket noi dot ngot voi client: " + clientName);
        } finally {
            closeEverything();
        }
    }

    // gửi message tới client này
    public void sendMessage(String message) {
        if (out != null) {
            out.println(message);
        }
    }

    // đóng tài nguyên
    private void closeEverything() {
        try {
            if (clientName != null) {
                server.removeClient(clientName);
                server.broadcast( "[HE THONG]: "+ clientName+ " da roi phong chat.",null);
            }
            if (in != null) in.close();           
            if (out != null) out.close();           
            if (socket != null&& !socket.isClosed()) socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}