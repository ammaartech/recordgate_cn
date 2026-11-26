import java.io.*;
import java.net.*;
import java.nio.file.*;

public class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(6789);
        Socket s = ss.accept();

        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        String usn = in.readUTF();
        String result = "USN not found";

        for (String line : Files.readAllLines(Paths.get("marks.txt")))
            for (String word : line.split(" "))
                if (word.equals(usn))
                    result = line;

        out.writeUTF(result);

        s.close();
        ss.close();
    }
}
