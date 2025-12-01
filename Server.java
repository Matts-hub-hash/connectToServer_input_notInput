import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    private final int porta = 8000;				// porta logica su cui gira il server
    private ServerSocket serverSocket = null;	// connection socket
    private Socket socket = null;				// data socket

    public void start() {

        try {
            serverSocket = new ServerSocket(porta);   // Connection socket
        }
        catch(IOException e) {
            System.out.println("Errore durante l'avvio del server sulla porta " + porta + ": " + e.getMessage());
            return;		// Termino il processo server
        }

        try {
            String IP = InetAddress.getLocalHost().getHostAddress();
            System.out.println("\nSERVER (" + IP + " : " + porta + ") in esecuzione...\n");
        }
        catch(IOException e) {
            System.out.println("Errore nel recupero delle informazioni di rete del SERVER: " + e.getMessage());
        }

        // Questo ciclo infinito viene utilizzato per creare un nuovo "Data socket" ogni volta che il server accetta una nuova connessione da un client.
        while(true) {
            try {
                socket = serverSocket.accept();   // Accettazione della richiesta di connessione da parte di un client e creazione di un nuovo Data socket.
                String remoteIP = socket.getInetAddress().getHostAddress();
                int remotePort = socket.getPort();
                System.out.println("Nuovo client connesso. Indirizzo IP remoto: " + remoteIP + ", Porta remota: " + remotePort);
            }
            catch(IOException e) {
                System.out.println("Errore: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {

        Server server = new Server();
        server.start();
    }
}