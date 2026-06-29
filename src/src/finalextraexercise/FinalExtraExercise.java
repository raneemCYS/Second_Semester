package finalextraexercise;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.File;
import java.util.*;
import java.util.InputMismatchException;

public class FinalExtraExercise {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        ArrayList<Vehicle> v = new ArrayList<>();
        Motorcycle[] array = new Motorcycle[2];
        try {
            for (int i = 0; i < array.length; i++) {

                array[i] = new Motorcycle();

                System.out.println("Motorcycle (" + (i + 1) + ") Enter the model :");
                String model = input.next();
                array[i].setModel(model);

                System.out.println("Motorcycle (" + (i + 1) + ") Enter the price :");
                int price = input.nextInt();
                array[i].setPrice(price);

                System.out.println("Owner info for Motorcycle (" + (i + 1) + ") \nEnter name :");
                String name = input.next();

                System.out.println("Enter ID :");
                int id = input.nextInt();

                array[i].setOwner(new Owner(name, id));
            }
        } catch (InputMismatchException e) {
            System.out.println(e.getMessage());
        }

        CAR c = new CAR();
        c.setModel("tOP");
        c.setPrice(7654321);
        c.setOwner(new Owner("nana", 90764));
        v.add(c);

        Motorcycle m = new Motorcycle();
        m.setModel("nXX");
        m.setPrice(120000);
        m.setOwner(new Owner("gogo", 1333333));
        v.add(m);

        System.out.println("Total Vehicles :" + Vehicle.getVehicleCount());

        for (Vehicle o : v) {
            System.out.println(o);
            System.out.println("----------------------");
        }
        for (Vehicle o : v) {
            System.out.println(o.calculateInsurance());
            if (o instanceof CAR) {
                ((CAR) o).startMoving();

            }
        }

        try {

            Formatter f = new Formatter("Extra.txt");
            for (Vehicle o : v) {
                f.format("%s%n", o);

            }
            f.close();

            ///////////
    Read_File(new File("Extra.txt"));

        }  catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
  
     
    }

    public static void Read_File(File fileName) {

        try {
            Scanner i = new Scanner(fileName);
            while (i.hasNextLine()) {
                System.out.println(i.nextLine());
            }
            i.close();

        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

}
