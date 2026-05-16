
package registration;

class MessageData {
    private String recipient;
    private String messageID;
    private String messageHash;
    private String content;
    private String timestamp;
    
    public MessageData() {}
    
    public MessageData(String recipient, String messageID, String messageHash, String content, String timestamp) {
        this.recipient = recipient;
        this.messageID = messageID;
        this.messageHash = messageHash;
        this.content = content;
        this.timestamp = timestamp;
    }
    
    // Getters and Setters
    public String getRecipient() { return recipient; }
    public void setRecipient(String recipient) { this.recipient = recipient; }
    public String getMessageID() { return messageID; }
    public void setMessageID(String messageID) { this.messageID = messageID; }
    public String getMessageHash() { return messageHash; }
    public void setMessageHash(String messageHash) { this.messageHash = messageHash; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
}