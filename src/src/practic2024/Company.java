
package practic2024;

public class Company {
    private String Name;
    private int year;

    public Company(String Name, int year) {
        this.Name = Name;
        this.year = year;
    }

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return "Name=" + Name + ", year=" + year;
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
