import java.io.*;

public class FileManager {

    public static void save(String filename, String data) {
        try {
            FileWriter fw = new FileWriter(filename, true);
            fw.write(data + "\n");
            fw.close();
        } catch (Exception e) {
            System.out.println("File Error");
        }
    }
}
