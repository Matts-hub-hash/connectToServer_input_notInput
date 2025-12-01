import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class Client {

    private String serverIP;
    private int serverPort;
    private Socket socket = null;

    public void start() {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Inserisci l'indirizzo IP del server: ");
        serverIP = scanner.nextLine();

        System.out.print("Inserisci la porta del server: ");
        serverPort = scanner.nextInt();

        try {
            System.out.print("Connessione al server... ");
            socket = new Socket(serverIP, serverPort);
        }
        catch(IOException e) {
            System.out.println("Impossibile connettersi al server.");
            System.out.println("Verificare che il server sia in esecuzione e che indirizzo IP / porta logica siano corretti.");
        }

        if(socket != null) {
            System.out.println("OK");

            try {
                socket.close();
                System.out.println("Connessione chiusa correttamente");
            }
            catch(IOException e) {
                System.out.println("Errore: " + e.getMessage());
            }
        }

        scanner.close();
    }

    public static void main(String[] args) {
        Client client = new Client();
        client.start();
    }
}
