
package casestudy_1;

public class CaseStudy_1 {

    public static void main(String[] args) {
        Book book1=new Book();
        Book book2=new Book("sea","raneem",100);
        Book book3=new Book("ran",100,"the");
        Book book4=new Book("r","the women who kill");
        book2.displayInfo();
        book2.borrowBook();
        book2.displayInfo();
        System.out.println(book4.getTitle());
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
