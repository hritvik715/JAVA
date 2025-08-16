

// import java.io.BufferedReader;
// import java.io.IOException;
// import java.io.InputStreamReader;
// import java.io.PrintWriter;
// import java.net.InetAddress;
// import java.net.Socket;

// public class Client {

//     public Runnable getRunnable(){
//         return new Runnable(){
//             @Override
//             public void run() {
//                 int port = 8010;
//                 try {
//                     InetAddress address = InetAddress.getByName("localhost");
//                     Socket socket = new Socket(address, port);
//                     try (PrintWriter toSocket = new PrintWriter(socket.getOutputStream(), true);
//                          BufferedReader fromSocket = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

//                         toSocket.println("Hello from Client " + socket.getLocalSocketAddress());
//                         String line = fromSocket.readLine();
//                         System.out.println("Response from Server " + line);
//                     } catch (IOException e) {
//                         // The socket will be closed automatically when leaving the try-with-resources block
//                         e.printStackTrace();
//                     }
//                 } catch (IOException e) {
//                     e.printStackTrace();
//                 }
//             }
//         };
//     }









//     public static void main(String[] args){
//         Client client = new Client();
//         for(int i = 0; i<100; i++){
//             try{
//                 Thread thread = new Thread(client.getRunnable());//imp-> runnable ek functional interface hai jo sirf fxn ko call karta hai
//                 thread.start();
//             }catch(Exception ex){
//                 return;
//             }
//         }
//     }
// }













import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;

public class Client {

    public Runnable getRunnable(){
        return new Runnable(){
            @Override
            public void run() {
                int port = 8010;
                try {
                    InetAddress address = InetAddress.getByName("localhost");
                    // Use try-with-resources for proper socket management
                    try (Socket socket = new Socket(address, port);
                         PrintWriter toSocket = new PrintWriter(socket.getOutputStream(), true);
                         BufferedReader fromSocket = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

                        toSocket.println("Hello from Client " + socket.getLocalSocketAddress());
                        String line = fromSocket.readLine();
                        System.out.println("Response from Server: " + line);
                        
                    } catch (IOException e) {
                        System.err.println("Error communicating with server: " + e.getMessage());
                    }
                } catch (IOException e) {
                    System.err.println("Error connecting to server: " + e.getMessage());
                }
            }
        };
    }

    public static void main(String[] args){
        Client client = new Client();
        for(int i = 0; i < 100; i++){
            try{
                Thread thread = new Thread(client.getRunnable());
                thread.start();
                // Add small delay to prevent overwhelming the server
                Thread.sleep(100);
            }catch(Exception ex){
                ex.printStackTrace();  // Better error handling
                return;
            }
        }
    }
}