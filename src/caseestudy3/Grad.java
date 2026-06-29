
package caseestudy3;


public class Grad extends Student {
   private String thesisTitle;
   
    public Grad(String thesisTitle, String major, String name, int id) {
        super(major, name, id);
        this.thesisTitle = thesisTitle;
    }

    public void setThesisTitle(String thesisTitle) {
        this.thesisTitle = thesisTitle;
    }

    public String getThesisTitle() {
        return thesisTitle;
    }
    
    
    @Override
    public String toString() {
    return  "Grad[name= "+getName()+" , id="+getId()+",major :"+getMajor()+", Thesis Title:"+getThesisTitle()+"]"; }
    
    
    
}
