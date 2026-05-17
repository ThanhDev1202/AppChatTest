package Server;

import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;

public class Server {

    private static final int port = 1234;

    private final Map<String, ClientHandler> clientHandlers = new HashMap<>();//lưu các luồng hoạt động tương ứng với các client

    public static void main(String[] args) {
        Server server = new Server();
        server.startServer();
    }

    public void startServer() {
        System.out.println("server opening on port: " + port);
        try (ServerSocket server_socket = new ServerSocket(port)) {
            while (true) {
                Socket client_socket = server_socket.accept();
                System.out.println("da nhan 1 ket noi tu "+ client_socket.getRemoteSocketAddress());
                ClientHandler handler =new ClientHandler(client_socket, this);
                handler.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // thêm client
    public synchronized void addClient(String name,ClientHandler client) {
        clientHandlers.put(name, client);//hàm put: thêm dữ liệu vào map
        System.out.println(name + " da tham gia");
    }

    // xóa client
    public synchronized void removeClient(String name) {
        clientHandlers.remove(name);
        System.out.println(name + " da roi phong");
    }

    // gửi toàn bộ
    public synchronized void broadcast(String message,ClientHandler excludeUser) {
        for (ClientHandler client : clientHandlers.values()) {
            if (client != excludeUser) {
                client.sendMessage(message);
            }
        }
    }
    
    // gửi riêng
    public synchronized void sendPrivateMessage(String sender,String receiver, String message) {
        ClientHandler targetClient =clientHandlers.get(receiver);
        if (targetClient != null) {
            targetClient.sendMessage("PRIVATE_MSG//"+ sender+ "//"+ message);
        } else {
            ClientHandler senderClient =clientHandlers.get(sender);
            if (senderClient != null) {
                senderClient.sendMessage("[HE THONG]: Khong tim thay nguoi dung "+ receiver);
            }
        }
    }
}


//hádasdasd