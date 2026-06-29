package cs111_ran_lap9;

import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.io.IOException;
import java.util.Formatter;
import java.util.InputMismatchException;
public class CS111_Ran_Lap9 {

    public static void main(String[] args) throws FileNotFoundException {
        ArrayList<Vehicle> v = new ArrayList<>();
        try {
            File f = new File("vehicles.txt");
            Scanner input = new Scanner(f);
            while (input.hasNextLine()) {
                char type = input.next().charAt(0);
                String brand = input.next();
                String model = input.next();
                double price = input.nextDouble();

                switch (type) {

                    case 'C': {
                        int numOfdoors = input.nextInt();

                        Car c1 = new Car(numOfdoors, brand, model, price);
                        v.add(c1);
                    }break;

                    case 'M': {

                        int engineCapacity = input.nextInt();

                        Motorcycle M1 = new Motorcycle(engineCapacity, brand, model, price);
                        v.add(M1);
                    }break;
                    default: {
                        throw new IllegalArgumentException("Invalid vehicle type");
                    }
                }

            }
            input.close();
            
            Formatter write=new Formatter("output.txt");
    
            for (int i=v.size()-1;i>=0;i--) {

                write.format("%s%n",v.get(i));
            }

            write.close();
        
        }catch (FileNotFoundException e) {
            System.err.println("file does not exist or cannot be opened.");
        } catch (InputMismatchException e) {
            System.err.println("data type in the file is incorrect.");

        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        } catch (IOException e) {
            System.err.println(e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error");
        }


        
        
    }
    
}
