package chatpart1;

import java.util.ArrayList;

public class Message {

    private static int totalMessages = 0;
    private static ArrayList<Message> sentMessages = new ArrayList<>();

    private int messageId;
    private String recipient;
    private String content;
    private String messageHash; 
    public Message(int messageId, String recipient, String content) {
        this.messageId = messageId;
        this.recipient = recipient;
        this.content = content;
       
        this.messageHash = String.valueOf(content.hashCode()); 
    }

    public String sendMessage() {
        if (!checkRecipientCell()) {
            return "Cell number incorrectly formatted.";
        }
        if (content.length() > 250) {
            return "Message exceeds 250 characters.";
        }

        sentMessages.add(this);
        totalMessages++;
        return "Message ready to send."; 
    }

    public boolean checkRecipientCell() {
        return recipient.matches("^\\+27\\d{9}$");
    }

    public static int returnTotalMessages() { return totalMessages; }
    public static ArrayList<Message> getSentMessages() { return sentMessages; }
    public int getMessageId() { return messageId; }
    public String getRecipient() { return recipient; }
    public String getContent() { return content; }
    public String getMessageHash() { return messageHash; }
}