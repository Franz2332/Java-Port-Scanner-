import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Scanner;

public class PortScanner {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter host to scan: ");
        String host = input.nextLine();

        System.out.print("Enter starting port: ");
        int startPort = input.nextInt();

        System.out.print("Enter ending port: ");
        int endPort = input.nextInt();

        System.out.println("Starting scan on " + host);

        for (int port = startPort; port <= endPort; port++) {
            int currentPort = port;
            Thread thread = new Thread(() -> scanPort(host, currentPort));
            thread.start();
        }
        input.close();
    }
    public static void scanPort(String host, int port) {
        try {
            Socket socket = new Socket();
            socket.connect(new InetSocketAddress(host, port), 200);
            System.out.println("Port " + port + " is OPEN");
            socket.close();
        } catch (Exception e) {
        }
    }
}