package lap9practic;

import java.util.Formatter;
import java.util.FormatterClosedException;
import java.io.FileNotFoundException;
//SecurityException


public class Write{
    private Formatter output;

    public void openfile(String fileName) {
        try {
            output = new Formatter(fileName);

        } catch (FileNotFoundException e) {
            System.err.print("file not found");
        } catch (SecurityException e) {
            System.err.print("cant accses file");
        }
    }

    public void writeToFile(Vehicle v) {
        try {
            output.format("%s%n", v);
        } catch (FormatterClosedException e) {
            System.err.print(" error cant write");
        }
    }

    public void closeFile() {
        if (output != null) {
            output.close();
        }
    }


    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
