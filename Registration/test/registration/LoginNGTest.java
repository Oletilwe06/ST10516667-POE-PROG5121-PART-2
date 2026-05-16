
package registration;

import static org.testng.Assert.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Field;

/**
 * Unit tests for the Login class
 */
public class LoginNGTest {
    
    private Login login;
    private final InputStream originalSystemIn = System.in;
    
    @BeforeMethod
    public void setUp() {
        // Create a valid Login object with test data
        login = new Login("John", "Doe", "john_doe", "Pass@1234", "+27721234567");
    }
    
    @AfterMethod
    public void tearDown() {
        // Restore original System.in
        System.setIn(originalSystemIn);
        // Reset the login object
        login = null;
    }
    
    // Helper method to simulate user input
    private void provideInput(String data) {
        ByteArrayInputStream testIn = new ByteArrayInputStream(data.getBytes());
        System.setIn(testIn);
    }
    
    @Test
    public void testConstructorAndFields() {
        assertNotNull(login);
        
        // Use reflection to access private fields for testing
        try {
            Field nameField = Login.class.getDeclaredField("name");
            nameField.setAccessible(true);
            assertEquals(nameField.get(login), "John");
            
            Field lastNameField = Login.class.getDeclaredField("LastName");
            lastNameField.setAccessible(true);
            assertEquals(lastNameField.get(login), "Doe");
            
            Field usernameField = Login.class.getDeclaredField("unsername");
            usernameField.setAccessible(true);
            assertEquals(usernameField.get(login), "john_doe");
            
            Field passwordField = Login.class.getDeclaredField("password");
            passwordField.setAccessible(true);
            assertEquals(passwordField.get(login), "Pass@1234");
            
            Field phoneField = Login.class.getDeclaredField("SAnumber");
            phoneField.setAccessible(true);
            assertEquals(phoneField.get(login), "+27721234567");
            
        } catch (NoSuchFieldException | IllegalAccessException e) {
            fail("Reflection error: " + e.getMessage());
        }
    }
    
    @Test
    public void testLoginInput() {
        // This method only prints output, so we verify it doesn't throw exceptions
        try {
            login.LoginInput();
            assertTrue(true);
        } catch (Exception e) {
            fail("LoginInput threw an exception: " + e.getMessage());
        }
    }
    
    @Test
    public void testCheckUserNameWithValidUsername() {
        // Simulate entering correct username
        provideInput("john_doe\n");
        
        boolean result = login.checkUserName();
        assertTrue(result);
    }
    
    @Test
    public void testCheckUserNameWithInvalidThenValidUsername() {
        // Simulate entering wrong username first, then correct
        provideInput("wrong_user\njohn_doe\n");
        
        boolean result = login.checkUserName();
        assertTrue(result);
    }
    
    @Test
    public void testCellphoneNumberWithValidNumber() {
        // Simulate entering correct phone number
        provideInput("+27721234567\n");
        
        boolean result = login.CellphoneNumber();
        assertTrue(result);
    }
    
    @Test
    public void testCellphoneNumberWithInvalidThenValidNumber() {
        // Simulate entering wrong number first, then correct
        provideInput("+27729876543\n+27721234567\n");
        
        boolean result = login.CellphoneNumber();
        assertTrue(result);
    }
    
    @Test
    public void testCheckPasswordComplexityWithValidPassword() {
        // Simulate entering correct password
        provideInput("Pass@1234\n");
        
        boolean result = login.checkPasswordComplexity();
        assertTrue(result);
    }
    
    @Test
    public void testCheckPasswordComplexityWithInvalidThenValidPassword() {
        // Simulate entering wrong password first, then correct
        provideInput("wrongpass\nPass@1234\n");
        
        boolean result = login.checkPasswordComplexity();
        assertTrue(result);
    }
    
    @Test
    public void testUserWithAllValidCredentials() {
        // Simulate entering all correct credentials
        String input = "john_doe\n+27721234567\nPass@1234\n";
        provideInput(input);
        
        String result = login.User();
        assertEquals(result, "Successfully Logged in");
    }
    
    @Test
    public void testUserWithInvalidUsername() {
        // Create a new login for this test to ensure fresh state
        Login testLogin = new Login("Test", "User", "test_user", "Test@123", "+27721112222");
        
        // Simulate entering wrong username
        provideInput("wrong_user\n");
        
        // Note: The User() method will call checkUserName() which loops until correct
        // So we need to provide correct input after wrong attempts
        // Reset input to provide correct after wrong
        provideInput("wrong_user\ntest_user\n+27721112222\nTest@123\n");
        
        String result = testLogin.User();
        assertEquals(result, "Successfully Logged in");
    }
    
    @Test
    public void testDisplay() {
        // Test that display method doesn't throw exceptions
        try {
            // Setup mock input
            provideInput("john_doe\n+27721234567\nPass@1234\n");
            login.Display();
            assertTrue(true);
        } catch (Exception e) {
            fail("Display threw an exception: " + e.getMessage());
        }
    }
    
    @Test
    public void testCheckUserNameWithMultipleInvalidAttempts() {
        // Simulate multiple wrong attempts then correct
        provideInput("wrong1\nwrong2\nwrong3\njohn_doe\n");
        
        boolean result = login.checkUserName();
        assertTrue(result);
    }
    
    @Test
    public void testCellphoneNumberWithMultipleInvalidAttempts() {
        // Simulate multiple wrong attempts then correct
        provideInput("+27720000000\n+27721111111\n+27721234567\n");
        
        boolean result = login.CellphoneNumber();
        assertTrue(result);
    }
    
    @Test
    public void testCheckPasswordComplexityWithMultipleInvalidAttempts() {
        // Simulate multiple wrong attempts then correct
        provideInput("wrong1\nwrong2\nwrong3\nPass@1234\n");
        
        boolean result = login.checkPasswordComplexity();
        assertTrue(result);
    }
}