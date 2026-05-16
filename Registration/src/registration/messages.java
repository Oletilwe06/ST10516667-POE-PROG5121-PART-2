package registration;
import javax.swing.JOptionPane;
import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class messages {
    
//declaring and initializing variables
    
    public String option;
    public String recipientNumber;
    public String message;
    public String PhoneNumber;
    public String messageID;
    public String FirstAndLastWords;
    public String messagehash;
    public int CounterMessgeID = 0; // Initialize to 0
    public int numberOfMessages;
    public int NumberSentMessages;
    
//Creating a Menu method to display the menu or option
    
    public void Menu()
    {   
   //using a while loop to constantly display the menu until the user inputs a 3     
        
        while(!"3".equals(option))
        {
          System.out.println("====================================");
          System.out.println("MENU");
          System.out.println("====================================");
        
            option=JOptionPane.showInputDialog(null,"Choose the following Options"
                    + "\n 1.Send Messages"
                    + "\n 2.Show recently sent Messages"
                    + "\n 3.Quit");
            
//numbers from 1-3 are mainly used to select the option shown in the menu 

            if(option.equals("1"))
            {
                numberOfMessages=Integer.parseInt(JOptionPane.showInputDialog(null,"Please enter the number of messages"));
                
               for(int i=1;i<=numberOfMessages;i++)
                 {
                   recipientNumber=CheckRecipient();                            //calling all Method to form the message
                   message=Message();                                           
                   CheckMessageID();                                            
                   FirstAndLastWords=HashWords(message);                        
                   messagehash=MassageHash();                                   
                   NumberSentMessages=Integer.parseInt(SentMessages());          
                 }
               
            }
            else if(option.equals("2"))
            {
//comming soom
                viewStoredMessages();
            }
            
//the application will exit when the option input is equals to 3
            
            else if(option.equals("3"))
            {
               System.exit(0);
            }
        }
    }
    
//calling the checkRecipient method to check the SA phonenumber
    
    public String CheckRecipient()
    {
        boolean PhoneNumberValidation =false;
        
        PhoneNumber=JOptionPane.showInputDialog(null,"please enter the recipient CellPhone Number");
        
//checking if the unser has SA cell phone number

        if(PhoneNumber.contains("+27") && PhoneNumber.startsWith("+27") && PhoneNumber.length()>=12)
        {
            System.out.println("correct recipient number");
            PhoneNumberValidation =true;
        }
        
        while(PhoneNumberValidation ==false)
        {
   //displaying the message to show the user that the input is an incorrect SA number
            
            JOptionPane.showMessageDialog(null,"Cell phone number incorrect formatted or does not contain international code");
            
            PhoneNumber=JOptionPane.showInputDialog(null,"please Renter the recipient CellPhone Number");
        
            if(PhoneNumber.contains("+27") && PhoneNumber.startsWith("+27") && PhoneNumber.length()>=12)
                {
                  PhoneNumberValidation =true;
                }
        }
        
        return PhoneNumber;
    }
    
//calling the message metheod to form the messge accordingly the lenth
    
    public String Message()
    {
        String MessageInput=JOptionPane.showInputDialog(null,"Please enter your messges");
        
//using a while loop to check the if the meassge length is less than 250 characters 

        while(MessageInput.length()>=250)
        {
           MessageInput=JOptionPane.showInputDialog(null,"Please Renter your messges"
                   + "and ensure that the number characters are belong 250"); 
        }
        
        return MessageInput;
    }
    
//calling the CheckMessage method to form the message ID
    
    public Boolean CheckMessageID()
    {
        boolean CheckingLength=false;
        
  //used a counter that is in a for loop to count the number of messages
        
        CounterMessgeID=CounterMessgeID+1;
   
  //the counter is now added to the MessageID to from the different messageID
        
        messageID="000"+CounterMessgeID;
        
       
        if(messageID.length()<=10)
        {
            CheckingLength=true;
            System.out.println("checkmessageID correct");
        }
        
        return CheckingLength;
    }
    
  //calling the HashWord method from form the start snd end word form
    
    public String HashWords(String message)
    {
        
   //using String manupulation to for the first and last word then returned the combined word
        
        String[] words = message.split(" ");
        if (words.length == 0) return "";
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        return firstWord + lastWord;
    }
    
//calling the MessageHash to form the MessageHash
    
    public String MassageHash()
    {
 // using String manupulation to get the first two number of the messageID and combined them to from one MessageHash
        
        String FirstCharacter=messageID.substring(0,2);
        String hash=FirstCharacter+":"+CounterMessgeID+":"+FirstAndLastWords;
        System.out.println(hash);
        return hash;
    }
    
    public String SentMessages()
    {
       String SentMessagesInput=JOptionPane.showInputDialog(null,"choose the following Options"
                + "\n 1. Send Message"
                + "\n 2. Disregard message"
                 + "\n 3. Store message to send later");
        
   //displaying all messages
   
        String FullMessage="Recipient: "+PhoneNumber
                +"\n MessageID: "+messageID
                +"\n MessageHash: "+messagehash
                +"\n"
                + "\n MESSAGE:"
                + "\n"+message;
        
        JOptionPane.showMessageDialog(null,FullMessage);
        
        if(SentMessagesInput.equals("1"))
        {
            JOptionPane.showMessageDialog(null,"Message successfully sent");
        }
        else if(SentMessagesInput.equals("2"))
        {
             int b=JOptionPane.showConfirmDialog(null,"Press 0 to delete the message");
            
//deleting the message by substacting a number of counterMessageID
             
             if(b==0)
             {
                 JOptionPane.showMessageDialog(null,"Message successfully DELETED");
                 CounterMessgeID=CounterMessgeID-1;
             }
        }
        else if(SentMessagesInput.equals("3"))
        {
           StoreMessage(FullMessage);
           JOptionPane.showMessageDialog(null,"Message successfully Stored");
        }
        JOptionPane.showMessageDialog(null,"number of Messages sent: "+CounterMessgeID);
        
        return SentMessagesInput;
    }
    
    //Storing messege to the json file
    
    public void StoreMessage(String FULLmessage)
    {
        try {
            String filePath = "stored_messages.txt";
            File file = new File(filePath);
            
            StringBuilder allMessages = new StringBuilder();
            if (file.exists()) {
                Path path = Paths.get(filePath);
                allMessages.append(new String(Files.readAllBytes(path)));
            }
            
            if (allMessages.length() > 0) {
                allMessages.append("\n=====MESSAGE_SEPARATOR=====\n\n");
            }
            
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            
            allMessages.append("STORED ON: ").append(timestamp).append("\n");
            allMessages.append(FULLmessage).append("\n");
            allMessages.append("----------------------------------------\n");
            
            JOptionPane.showMessageDialog(null,"Message successfully Stored");
            
            Files.write(Paths.get(filePath), allMessages.toString().getBytes());
            
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error storing message: " + e.getMessage());
        }
    }
    
    public void viewStoredMessages()
    {
        try {
            String filePath = "stored_messages.txt";
            File file = new File(filePath);
            
            if (!file.exists()) {
                JOptionPane.showMessageDialog(null, "No stored messages found.");
                return;
            }
            
            Path path = Paths.get(filePath);
            String content = new String(Files.readAllBytes(path));
            
            JOptionPane.showMessageDialog(null, "STORED MESSAGES:\n================================\n\n" + content);
            
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error reading stored messages: " + e.getMessage());
        }
    }
}