package Level2;

import java.io .*;

public class FileHandling {
    public static void main(String[] args) {
        int wordCount = 0, lineCount = 0;

        try (BufferedReader br = new BufferedReader(new FileReader("input.txt"));
             BufferedWriter bw = new BufferedWriter(new FileWriter("output.txt"))) {

            String line;
            while ((line = br.readLine()) != null) {
                lineCount++;
                wordCount += line.split("\\s+").length;
            }

            bw.write("Lines: " + lineCount);
            bw.newLine();
            bw.write("Words: " + wordCount);

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
