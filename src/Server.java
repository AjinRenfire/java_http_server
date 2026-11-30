import java.net.ServerSocket;
import java.net.Socket;
import java.io.InputStream;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Server {
    public static void main(String args[]) {
        try {
            ServerSocket serverSocket = new ServerSocket(8069);
            System.out.println("Server is running ...");
            while(true){
                Socket socket = serverSocket.accept();
                BufferedReader bufferReader = new BufferedReader( 
                                                new InputStreamReader(
                                                    socket.getInputStream()
                                                )
                                            );
                StringBuilder responseBuffer = new StringBuilder();
                int asciiValue = -1;
                int count = 0;
                int prevValue = -1;
                while((asciiValue = bufferReader.read())!= -1){
                    responseBuffer.append((char)asciiValue);
                    if( asciiValue != 10 && asciiValue != 13 ) count = 0;
                    if(prevValue == 13 && asciiValue == 10) count++;
                    if(count >= 2) break;
                    prevValue = asciiValue;

                }
                System.out.println(responseBuffer.toString());
                socket.close();
            }
        }
        catch(IOException exp) {
            System.err.println("IO exception occured");
        }
    }
}
