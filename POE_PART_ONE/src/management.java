public class management {
    private static int size=100;
    private static String[]messages=new String[size];
    private static String[]messageIds=new String[size];
    private static String[]recipients=new String[size];
    private static String[]hashes=new String[size];
    private static int messageCount=0;
    public static void addMessage(String id, String recipient, String message, String hash) {


        if (messageCount < size) {
            recipients[messageCount] = id;
            messageIds[messageCount] = recipient;
            messages[messageCount] = message;
            hashes[messageCount] = hash;
            messageCount++;
        }else {
            System.out.println("Message storage Full");

        }
    }
    //Display recipients
    public static void displayRecipients(){
        System.out.println("Recipients: ");
        for(int i=0; i < messageCount; i++){
            System.out.println("Recipient: "+ recipients[i]);
        }
    }
    //Display Longest Message
    public static void displayLongestMessage(){
        if(messageCount==0){
            System.out.println("No Message available");
            return;
        }
        System.out.println("Longest Message: ");
        System.out.println(messages);
    }
    //Search by message id
    public static void searchByMessageId(String id){
        for(int i = 0;i < messageCount;i++){
            if (messageIds[i].equals(id)){
                System.out.println("Recipient:"+recipients[i]);
                System.out.println("Message:"+messages[i]);
                return;
            }
        }
        System.out.println("Message id not found");
    }
    //Search by recipient
    public static void searchMessageByRecipient(String recipient){
        boolean found = false;
        for(int i=0;i<messageCount;i++){
            if(recipients[i].equals(recipient)){
                System.out.println("messages"+messages[i]);
                found = true;
            }
        }
        if(!found){
            System.out.println("No messages found for recipients"+recipient);
        }
    }
    //Delete message by hash
    public static void deleteMessageByhHash(String hash){
        for(int i=0;i < messageCount;i++){
            if(hashes[i].equals(hash)){
                System.out.println("Deleting Message");
                System.out.println(messages[i]);
                for (int i1; i < messageCount-1; i++){
                    messageIds[i]=messageIds[i+1];
                    recipients[i]=recipients[i+1];
                    messages[i]=messages[i+1];
                    hashes[i]=hashes[i+1];

                }
                messageCount--;
                return;
            }
        }
        System.out.println("hash not found");
    }
    //Full Report
    public static void displayFullReport(){
        if(messageCount==0) {
            System.out.println("no message available");
            return;
        }
        System.out.println("Full message Report");
            for (int i=0;i <messageCount;i++){
                System.out.println("Message ID:"+messageIds[i]);
                System.out.println("recipients:"+recipients[i]);
                System.out.println("Message:"+messages[i]);
                System.out.println("Hash:"+hashes[i]);
            }
        }
    }
