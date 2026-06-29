package lap9practic;

import java.util.Scanner;
import java.io.File;
import java.util.NoSuchElementException;
import java.io.FileNotFoundException;
//IllegalStateException;

public class Read {

    private Scanner input;

    public void Openfile(String FileName) {
        try {
            input = new Scanner(new File(FileName));

        } catch (FileNotFoundException e) {
            System.err.print("file not found");
        }

    }

    public void readFromFile() {
        try {
            while (input.hasNext()) {

                System.out.println(input.nextLine());
            }

        } catch (NoSuchElementException e) {
            System.err.print("file not formed right");
        } catch (IllegalStateException e) {
            System.err.print("error reading from file");
        }
    }

    public void closeFile() {

        if (input != null) {
            input.close();
        }

    }

}
