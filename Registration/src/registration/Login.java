
package registration;
import java.util.Scanner;
import javax.swing.JOptionPane;
 

public class Login {
    
    //declaring and initializing variables
    
    public String name;
    public String LastName;
    public String unsername;
    public String password;
    public String SAnumber;
    
    public String LoginUnsername;
    public String LoginPassword;
    public String LoginSAnumber;
    
    public boolean nameValidation;
    public boolean passwordValidation;
    public boolean numberValidation;
    
    Scanner scanner=new Scanner(System.in);
    
    public Login(String name,String LastName,String UserName,String Password,String CellPhoneNumber)
    {
        this.LastName=LastName;
        this.name=name;
        this.unsername=UserName;
        this.password=Password;
        this.SAnumber=CellPhoneNumber;
    }
    public void LoginInput()
    {
        System.out.println("  ");
        System.out.println("UserName successfully captured ");
        System.out.println("Password successfully captured");
        System.out.println("Cell phone number successfully added ");
        System.out.println("  ");
        System.out.println("====================================");
        System.out.println("LOGIN");
        System.out.println("====================================");
        
        JOptionPane.showMessageDialog(null,"UserName successfully captured"
                + "\n Password successfully captured"
                + "\n Cell phone number successfully added ");
    }
    public boolean checkUserName()
    {
        boolean checking=false;
        
        while(checking==false)
      {
      
        this.LoginUnsername=JOptionPane.showInputDialog(null,"Please enter UserName");
        
        if(this.LoginUnsername.equals(unsername))
        {
           checking=true;
            System.out.println("username correct");
            
        }
        else
            {
                
                JOptionPane.showMessageDialog(null,"INCORRECT USERNAME.PLEASE THE ENTER CORRENT USERNAME");
            }
      
     }
        nameValidation=checking;
        return checking;
    }
    
    public boolean CellphoneNumber()
    {
        boolean checking=false;
        
        while(checking==false)
        {
            
            this.LoginSAnumber=JOptionPane.showInputDialog(null,"Please enter the SA Cellphone number");
            
            if(this.LoginSAnumber.equals(SAnumber))
            {
                System.out.println("SA Cellphone number correct");
                checking=true;
            }
            else
            {
                
                JOptionPane.showMessageDialog(null,"INCORRECT SA CELLPHONE NUMBER.PLEASE THE ENTER CORRENT CELLPHONE NUMBER");
            }
            
        }
        numberValidation = checking;
        return checking;
    }
    
    public boolean checkPasswordComplexity()
    {
        boolean checking=false;
        
        while(checking==false)
        {
            
            this.LoginPassword=JOptionPane.showInputDialog(null,"Please enter Password");
            
            if(this.LoginPassword.equals(password))
            {
                 System.out.println("Password correct");
                checking=true;
            }
            else
            {
                
                JOptionPane.showMessageDialog(null,"INCORRECT PASSWORD.PLEASE THE ENTER CORRENT PASSWORD");
            }
        }
        passwordValidation=checking;
        return checking;
        
    }
    public String User()
    {
        String logging;
        if(this.nameValidation==true && this.passwordValidation==true  && this.numberValidation==true)
        {
            System.out.println("Successfully Logged in");
          logging="Successfully Logged in";  
     
        }
        else
        {
            System.out.println("Not Successfully Logged in");
            logging="Not Successfully Logged in";
        }
        return logging;
    }
    
    public void Display()
    {
        System.out.println(this.User());
        System.out.println(" ");
        System.out.println("Welcome "+this.name+ " " +this.LastName +" let's great to see you again");
        JOptionPane.showMessageDialog(null,this.User()+"\n Welcome "+this.name+ " " +this.LastName +" let's great to see you again");
    }
    
    
}
    