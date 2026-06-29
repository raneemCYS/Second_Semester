
package lap9practic;

import java.io.File;
import java.io.FileNotFoundException;//1 When the file does not exist or cannot be opened. 
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Formatter;
import java.io.IOException; //4. For general input/output errors during file operations. 
import java.util.InputMismatchException; //2. When the data type in the file is incorrect. 
import java.lang.ArithmeticException;
import java.lang.IllegalArgumentException; // For invalid values (generated from setter methods using throw). 
import java.lang.Exception; //5. A general catch block for any unexpected errors. 




public class Lap9practic {

    public static void main(String[] args){
        ArrayList<Vehicle> v=new  ArrayList<>();  
        try{
             
            Scanner input = new Scanner(new File("vehicles.txt"));
            while (input.hasNext()) {
                char type = input.next().charAt(0);
                String model = input.next();
                double price = input.nextDouble();
         switch(type){
         case'C':{
             int numOfDoors=input.nextInt();
             Car c1=new Car( model,  price, numOfDoors);
         v.add(c1);
         
         }break;
        case'M':{
             int engineCapacity=input.nextInt();
             Motorcycle m1=new Motorcycle( model,price,engineCapacity);
         v.add(m1);
        }break;     
         
        default:throw new IllegalArgumentException("must match the types C and M");

         
         }
             }input.close();
     
            Formatter output = new Formatter("output.txt");
            for (int i = v.size() - 1; i >= 0; i--) {

                output.format("%s%n", v.get(i));

            }

      output.close();
                
                }catch(FileNotFoundException e){System.err.println("file not found");}
                catch(InputMismatchException e){System.err.println("data type in the file is incorrect");}
                catch(IllegalArgumentException e){System.err.println("invalid values");}
                catch(IOException e){System.err.println(e.getMessage());}
                catch(Exception e){System.err.println("error");}

//        Write w=new Write();
//        w.openfile("try_output.txt");
//        for(Vehicle o:v){
//        w.writeToFile(o);
//        }
//        w.closeFile();
//        
//        
//        Read r=new Read();
//        r.Openfile("try_input.txt");
//        
//        r.readFromFile();
//        r.closeFile();
        
        
        
        
        
        
        
        
        
    }
    
    
 
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
