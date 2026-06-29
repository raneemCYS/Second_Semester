/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practic2024;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;

/**
 *
 * @author ranwi
 */
public class Practic2024 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ArrayList<Caffeinated> c = new ArrayList<>();
        c.add(new Drops("a1", 'S', 40, new Company("hala", 2000)));
        c.add(new pills(9, "wo", 'D', 99.0, new Company("hala", 2000)));
        c.add(new Coffee("Dark", 9));
        for (Caffeinated o : c) {
           
          System.out.println(o.Dosage());
          
            if (o instanceof Coffee) {

                ((Coffee) o).setRoast("light");

            }

        }
        try {
            Formatter write = new Formatter("StudentName.txt");
            for (Caffeinated o : c) {
                write.format("%s%n", o);

            }
       write.close();
        } catch (FileNotFoundException e) {
            System.err.println("File Not Found");
        
        } catch (Exception e) {
            System.err.println("error ");
        }

    }

}


