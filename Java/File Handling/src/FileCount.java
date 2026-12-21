
import java.io.*;

public class FileCount {
    public static void main(String[] args) throws IOException {

        FileReader fr = new FileReader("data.txt");

        int ch;
        int charCount = 0;
        int wordCount = 0;
        boolean inWord = false;

        while ((ch = fr.read()) != -1) {

            charCount++;

            if (Character.isWhitespace(ch)) {
                inWord = false;
            }
            else if (!inWord) {
                wordCount++;
                inWord = true;
            }
        }

        System.out.println("Total Characters: " + charCount);
        System.out.println("Total Words: " + wordCount);

        fr.close();
    }
}


