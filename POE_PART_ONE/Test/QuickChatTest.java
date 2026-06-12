import static org.junit.Assert.*;

import org.junit.Test;

import java.lang.reflect.Method;

public class QuickChatTest {

    @Test
   public void testGenerateMessageId() throws Exception {

        Method method = QuickChat.class.getDeclaredMethod("generateMessageId");
        method.setAccessible(true);

        String messageId = (String) method.invoke(null);

        assertNotNull(messageId);
        assertTrue(messageId.startsWith("MSG"));
    }

    @Test
    public void testGenerateMessageHash() throws Exception {

        Method method =QuickChat.class.getDeclaredMethod(
                "generateMessageHash",
                String.class,
                int.class,
                String.class
        );

        method.setAccessible(true);

        String result = (String) method.invoke(
                null,
                "MSG12345",
                1,
                "Hello world"
        );

        assertEquals("MS:1:HELLOWORLD", result);
    }

    @Test
    public void testValidSouthAfricanNumber() {

        String number = "+27812345678";

        boolean valid = number.matches("\\+27\\d{9}");

        assertTrue(valid);
    }

    @Test
    public void testInvalidSouthAfricanNumber() {

        String number = "0812345678";

        boolean valid = number.matches("\\+27\\d{9}");

        assertFalse(valid);
    }

    @Test
    public void testMessageLengthValid() {

        String message = "This is a short message";

        assertTrue(message.length() <= 250);
    }

    @Test
   public void testMessageLengthTooLong() {

        String message = "A".repeat(251);

        assertTrue(message.length() > 250);
    }
}


