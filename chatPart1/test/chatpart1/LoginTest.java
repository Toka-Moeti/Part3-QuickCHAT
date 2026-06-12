package chatpart1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    private Login login;

    @BeforeEach
    public void setUp() {
        login = new Login();
    }

    @Test
    @DisplayName("Test valid username")
    public void testValidUsername() {
        assertTrue(login.checkUserName("john_d"));
        assertTrue(login.checkUserName("a_b"));
        assertTrue(login.checkUserName("usr_"));
    }

    @Test
    @DisplayName("Test invalid username")
    public void testInvalidUsername() {
        assertFalse(login.checkUserName("johndoe"));
        assertFalse(login.checkUserName("john_doe_is_long"));
        assertFalse(login.checkUserName(""));
        assertFalse(login.checkUserName(null));
    }

    @Test
    @DisplayName("Test valid password")
    public void testValidPassword() {
        assertTrue(login.checkPasswordComplexity("Password1!"));
        assertTrue(login.checkPasswordComplexity("MyPass123#"));
        assertTrue(login.checkPasswordComplexity("Test@1234"));
    }

    @Test
    @DisplayName("Test invalid password")
    public void testInvalidPassword() {
        assertFalse(login.checkPasswordComplexity("pass"));
        assertFalse(login.checkPasswordComplexity("password"));
        assertFalse(login.checkPasswordComplexity("Password"));
        assertFalse(login.checkPasswordComplexity("password1"));
        assertFalse(login.checkPasswordComplexity(null));
    }

    @Test
    @DisplayName("Test valid cellphone number")
    public void testValidCellphone() {
        assertTrue(login.checkCellPhoneNumber("+27712345678"));
        assertTrue(login.checkCellPhoneNumber("+27834557896"));
    }

    @Test
    @DisplayName("Test invalid cellphone number")
    public void testInvalidCellphone() {
        assertFalse(login.checkCellPhoneNumber("0838884567"));
        assertFalse(login.checkCellPhoneNumber("+271234567"));
        assertFalse(login.checkCellPhoneNumber(null));
    }

    @Test
    @DisplayName("Test successful registration")
    public void testSuccessfulRegistration() {
        String result = login.registerUser("John", "Doe", "john_d", "Password1!", "+27712345678");
        assertEquals("User successfully registered", result);
    }

    @Test
    @DisplayName("Test registration with invalid username")
    public void testRegistrationInvalidUsername() {
        String result = login.registerUser("John", "Doe", "johndoe", "Password1!", "+27712345678");
        assertTrue(result.contains("Username is not correctly formatted"));
    }

    @Test
    @DisplayName("Test successful login")
    public void testSuccessfulLogin() {
        login.registerUser("John", "Doe", "john_d", "Password1!", "+27712345678");
        assertTrue(login.loginUser("john_d", "Password1!"));
    }

    @Test
    @DisplayName("Test failed login")
    public void testFailedLogin() {
        login.registerUser("John", "Doe", "john_d", "Password1!", "+27712345678");
        assertFalse(login.loginUser("wrong", "Password1!"));
    }
}