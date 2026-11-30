import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileInspector {
    void main() {
        JFileChooser chooser = new JFileChooser();
        File selectedFile;
        String rec = "";

        int stringLength = 0;
        int wordCount = 0;
        int line = 0;

        try {
            File workingDirectory = new File(System.getProperty("user.dir"), "src");
            chooser.setCurrentDirectory(workingDirectory);

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
                Path file = selectedFile.toPath();

                InputStream in =
                        new BufferedInputStream(Files.newInputStream(file));
                BufferedReader reader =
                        new BufferedReader(new InputStreamReader(in));

                while ((rec = reader.readLine()) != null) {
                    stringLength += rec.length();
                    line++;

                    if (!rec.isBlank()) {
                        wordCount += rec.trim().split("\\s+").length;
                    }

                    IO.print(String.format("\nLine %4d %-60s ", line, rec));
                }

                reader.close();

                IO.println("\n\nData file read!");
                IO.println("File name: " + selectedFile.getName());
                IO.println("File path: " + selectedFile.getAbsolutePath());
                IO.println("Number of lines: " + line);
                IO.println("Number of characters: " + stringLength);
                IO.println("Number of words: " + wordCount);
            }
            else {
                IO.println("No file selected!");
                IO.println("Run the program again and select a file.");
            }
        }
        catch (IOException e) {
            IO.println("Error reading file!");
            e.printStackTrace();
        }
    }
}