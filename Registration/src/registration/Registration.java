

package registration;
import java.util.Scanner;
import javax.swing.JOptionPane;


public class Registration {
    
    //declaring and initializing variables
    
    public static String name;
    public static String LastName;
    public static String UserName;
    public static String Password;
    public static String CellPhoneNumber;
    
    public static boolean NameValidation=false;
    public static boolean LastNameValidation=false;
    public static boolean PasswordValidation=false;
    public static boolean UserNameValidation=false;
    public static boolean CellPhoneValidation=false;
    
    

    public static void main(String[] args) {
        
        // using a scanner method for user input
        
       Scanner input= new Scanner(System.in);
       
        System.out.println("           QuickChat");
        System.out.println("====================================");
        System.out.println("REGISTRATION");
        System.out.println("====================================");
       
       
        //promptting the user 
        
        
        name=JOptionPane.showInputDialog(null,"Please enter name");
        
        LastName=JOptionPane.showInputDialog(null,"Please enter last name");
        
        UserName=JOptionPane.showInputDialog(null,"Please enter UseName");
        
        CellPhoneNumber=JOptionPane.showInputDialog(null,"Please enter SA Cellphone number");
        
        Password=JOptionPane.showInputDialog(null,"Please enter Password");
        
        //using if statement to unsure that it meet the requiments
        
        //checking if the username meet the requiment
        if(UserName.contains("_") && UserName.length()<=5)
        {
          UserNameValidation=true;
        }
        
        //checking if the password meet the requiment
        
        if(Password.length()<=8 && Password.matches(".*[A-Z]*.") && Password.matches(".*[1-9]*.") && Password.matches(".*[!@#$%^&*()].*") )
        {
            PasswordValidation=true;
        }
        
        //checking if the unser has SA cell phone number
        
        if(CellPhoneNumber.contains("+27") && CellPhoneNumber.startsWith("+27") && CellPhoneNumber.length()>=12)
        {
            CellPhoneValidation=true;
        }
        
        //using a while loop to check of the unser meet ALL the requirement
        
        //if the requiment are not met the user will be looped
        
        while(PasswordValidation==false || UserNameValidation==false || CellPhoneValidation==false)
        {
            if(UserNameValidation==false)
            {
              
                JOptionPane.showMessageDialog(null,"Username is not corrent formatted,Please ensure username contains"
                        + "\n an underscore and not more than five characters in length");
                
                UserName=JOptionPane.showInputDialog(null,"Please enter UseName");
                
                if(UserName.contains("_") && UserName.length()<=5)
                  {
                    UserNameValidation=true;
                  }
        
                
            }
            
            if(CellPhoneValidation==false)
            {
                
                JOptionPane.showMessageDialog(null,"Cell phone number incorrect formatted or does not contain international code");
                
                CellPhoneNumber=JOptionPane.showInputDialog(null,"Please enter SA Cellphone number");
              
              if(CellPhoneNumber.contains("+27") && CellPhoneNumber.startsWith("+27") && CellPhoneNumber.length()>=12)
               {
                 CellPhoneValidation=true;
               }
              
            }
            
            if(PasswordValidation==false)
            {
                
                JOptionPane.showMessageDialog(null,"Password is not corrent formatted; Please ensure that the password"
                        + "\n contains at least eaght character, capital letter, a number , and special character");
                
                Password=JOptionPane.showInputDialog(null,"Please enter Password");
                 
                 if(Password.length()<=8 && Password.matches(".*[A-Z]*.") && Password.matches(".*[1-9]*.") && Password.matches(".*[!@#$%^&*()].*") )
              {
            PasswordValidation=true;
              }
                
            }
            
        }
      
        // calling the method in the Login page
        
        Login info= new Login(name,LastName,UserName,Password,CellPhoneNumber);
        info.LoginInput();
        info.checkUserName();
        info.CellphoneNumber();
        info.checkPasswordComplexity();
        info.User();
        info.Display();
        
        messages info2= new messages();
        info2.Menu();
        
        
    }
    
}
