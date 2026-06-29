
package lap5;

public class Date {

    private int day;
    private int month;
    private int year;

    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    @Override
    public String toString() {
        return day + "/" + month + "/" + year ;
    }

    public int differenceInDays(Date current) {

        int total1 = year * 365 + month * 30 + day;
        int total2 = current.year * 365 + current.month * 30 + current.day;
        return total2 - total1;
    }
 }
    
 
    
    
    
    
    
    
   
    
    
    
    
    
    
    
    
    
    
    
    
    

