package java0526;

/**
 * @author sunhang
 * @data 2022/6/9 - 10:11
 */
import java.io.*;
import java.net.*;
public class TCPSingleUserServer
{
        public static final int PORT = 8080;
        public static void main(String[] args) throws IOException
        {
         	ServerSocket server = new ServerSocket(PORT);
         	System.out.println("Started: " + server);
         	try {Socket socket = server.accept();
 		        try {System.out.println("Connection accepted: "+ socket);
     			BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
     			PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socket.getOutputStream())),true);
        			while (true)
                    {
        				String str = in.readLine();
         				if (str.equals("END")) break;
         				System.out.println("Echoing: " + str);
         				out.println(str);
         			}
         		}
        		finally
               {System.out.println("closing...");
        			socket.close(); }
         	}
        	finally
            { server.close(); }
        }
        }
