import org.junit.Test;
import static org.junit.Assert.*;

public class FullAppTest{
    //Registration: Username Tests
    @Test
    public void testValidUsername(){
        Registration rg=new Registration();
        assertTrue(rg.checkUsername("abc_"));//valid:<=Chars and contains"_"
    }
    @Test
    public void testInvalidUsernameTooLong(){
        Registration rg=new Registration();
        assertFalse(rg.checkUsername("abcdef_"));//Too long
    }
    @Test
    public void testInvalidUsernameNoUnderscore() {
        Registration rg = new Registration();
        assertFalse(rg.checkUsername("abcd"));//missing"_"
    }
    //Registration: Password tests
    @Test
    public void testValidPassword() {
        Registration rg = new Registration();
        assertTrue(rg.checkPassword("Password*0"));//Has digit uppercase special
    }
    @Test
    public void testInvalidValidPasswordTooShort() {
        Registration rg = new Registration();
        assertFalse(rg.checkPassword("Ps2*"));//To short
    }
    @Test
    public void testInvalidPasswordNoUppercase() {
        Registration rg = new Registration();
        assertFalse(rg.checkPassword("password*1"));//Has no uppercase
    }
    @Test
    public void testInvalidPasswordNoSpecialChar() {
        Registration rg = new Registration();
        assertTrue(rg.checkPassword("PassWord1"));//Has no special
    }
    @Test
    public void testInvalidPasswordNoDigit() {
        Registration rg = new Registration();
        assertFalse(rg.checkPassword("PassWord"));//Has digit
    }
    //Registration: Phone number test
    @Test
    public void testValidPhoneNumberLocal(){
        Registration rg = new Registration();
        assertTrue(rg.checkphonenumber("0123456789"));// starts with 0 + 9 digits
    }
    @Test
    public void testValidPhoneNumberInternational(){
        Registration rg = new Registration();
        assertTrue(rg.checkphonenumber("+27987654321"));// starts with +27 + 9 digits
    }
    @Test
    public void testInvalidPhoneNumberTooShort(){
        Registration rg = new Registration();
        assertFalse(rg.checkphonenumber("01237"));//too short
    }
    @Test
    public void testValidPhoneNumberWrongPrefix(){
        Registration rg = new Registration();
        assertFalse(rg.checkphonenumber("99123456789"));//wrong Prefix
    }
    //Login: Successful login
    @Test
    public void testSuccessfulLogin(){
        login login=new login("user234","pass234","Ricky","Spanish");
        String result = login.loginUser("user234","pass234");
        assertTrue(result.startsWith("Welcome Ricky Spanish"));
    }
    @Test
    public void testFailedLogin(){
        login login=new login("user234","pass234","Ricky","Spanish");
        String result = login.loginUser("wrongUser","wrongPass");
        assertEquals("Username or Password incorrect.Please Try Again",result);
    }
}
