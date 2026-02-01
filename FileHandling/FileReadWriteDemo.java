import java.io.*;

public class FileReadWriteDemo {
    public static void main(String[] args) throws IOException {

        FileWriter fw = new FileWriter("demo.txt");
        fw.write("Hello Java File Handling");
        fw.close();

        FileReader fr = new FileReader("demo.txt");
        int i;
        while ((i = fr.read()) != -1) {
            System.out.print((char) i);
        }
        fr.close();
    }
}
