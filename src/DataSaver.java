import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class DataSaver {
    void main() {
        Scanner in = new Scanner(System.in);
        ArrayList<String> recs = new ArrayList<>();

        boolean done = false;
        int idNum = 1;

        String firstName = "";
        String lastName = "";
        String id = "";
        String email = "";
        String rec = "";
        String fileName = "";
        int yob = 0;

        SafeInput.prettyHeader("Data Saver");

        do {
            firstName = SafeInput.getNonZeroLenString(in, "Enter first name");
            lastName = SafeInput.getNonZeroLenString(in, "Enter last name");

            id = String.format("%06d", idNum);
            IO.println("Assigned ID: " + id);

            email = SafeInput.getRegExString(in, "Enter email",
                    "^[^\\s@,]+@[^\\s@,]+\\.[^\\s@,]+$");

            yob = SafeInput.getRangedInt(in, "Enter year of birth", 1000, 9999);

            rec = firstName + ", " + lastName + ", " + id
                    + ", " + email + ", " + yob;

            recs.add(rec);
            idNum++;

            done = !SafeInput.getYNConfirm(in, "Enter another record");

        }while(!done);

        fileName = SafeInput.getNonZeroLenString(in, "Enter file name");

        if (!fileName.endsWith(".csv")) {
            fileName += ".csv";
        }

        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDirectory.getPath(), "src", fileName);

        try {
            OutputStream out =
                    new BufferedOutputStream(Files.newOutputStream(file));

            BufferedWriter writer =
                    new BufferedWriter(new OutputStreamWriter(out));

            for (int i = 0; i < recs.size(); i++) {
                writer.write(recs.get(i));
                writer.newLine();
            }

            writer.close();

            IO.println("Data file saved!");
            IO.println("File name: " + fileName);
            IO.println("Records saved: " + recs.size());
        }
        catch (IOException e) {
            IO.println("Error writing file!");
            e.printStackTrace();
        }
    }
}