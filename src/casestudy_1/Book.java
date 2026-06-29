
package casestudy_1;



public class Book {
    private String title;
    private String author;
    private int pages;
    private boolean isBorrowed;
    //////////
    public Book(String title,String author,int pages){
    this.author=author;
    this.title=title;
    this.pages=pages;   }
    public Book(String author,int pages,String title){
    this.author=author;
    this.title=title;
    this.pages=pages;   }
    public Book(String title,String author){
    this(title,author,0);}
    public Book(){  }
     
    ///////
    public void borrowBook(){
    if (isBorrowed==true){
    System.out.println("Already borrowed");
    }else isBorrowed=true;}
    
    public void returnBook(){
    isBorrowed=false;}
   
    public void displayInfo(){
        String state;
        if (isBorrowed==true){
        state=" borrowed ";
         }else state=" available ";
        
       
         System.out.println("title : "+title);
         System.out.println("author : "+ author);
         System.out.println("pages : "+pages);  
         System.out.println("State :"+state);  }
  
    /////////////
    
    public String getTitle(){
    return title;}
    public int getPages(){
    return pages;}
    
/////////////
    public void setAuthor(String author){
    this.author=author;}
    public void setPages(int pages){
    if (pages>0) this.pages=pages; }

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
