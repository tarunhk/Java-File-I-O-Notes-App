import java.io.*;
import java.util.*;

public class NotesApp {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n1. Write Note");
            System.out.println("2. View Notes");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            if(choice==1) writeNote();
            if(choice==2) readNotes();

        } while(choice!=3);
    }

    static void writeNote() {
        try (FileWriter fw = new FileWriter("notes.txt", true)) {
            System.out.print("Enter note: ");
            String note = sc.nextLine();
            fw.write(note + "\n");
            System.out.println("Note saved");
        } catch(IOException e) {
            System.out.println("Error writing file");
        }
    }

    static void readNotes() {
        try (BufferedReader br = new BufferedReader(new FileReader("notes.txt"))) {
            String line;
            System.out.println("\n--- Notes ---");
            while((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch(IOException e) {
            System.out.println("No notes found");
        }
    }
}
