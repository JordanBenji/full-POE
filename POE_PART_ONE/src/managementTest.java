import org.junit.Test;

public class managementTest {
    @Test
public void testAddMessage(){
        management.addMessage("1001","0897659801","hello world","hash001");
        System.out.println("message added successfully");
    }
    @Test
    public void testDisplayRecipients(){
        management.addMessage("1002","0897659802","test message","hash002");
        management.displayRecipients();
        }
    @Test
    public void testDisplayLongestMessage(){
        management.addMessage("1003","0897659803","short","hash003");
        management.addMessage("1004","0897659804","this will be the longest message in the test class","hash004");
        management.displayLongestMessage();
    }
    @Test
    public void testSearchByMessageId(){
        management.addMessage("1005","0897659805","test class","hash005");

    }
    @Test
    public void testSearchBtRecipients(){
        management.addMessage("1006","0897659806","test recipient","hash006");
        management.searchMessageByRecipient("0897659806");
    }
    @Test
    public void testDeleteMessageByHashes(){
        management.addMessage("1007","0897659807","take me out","hash007");
        management.deleteMessageByhHash("hash007");
    }
    @Test
    public void testDisplayFullReport(){
        management.addMessage("1008","0897659808","Message Report","hash008");
        management.displayFullReport();
    }


}