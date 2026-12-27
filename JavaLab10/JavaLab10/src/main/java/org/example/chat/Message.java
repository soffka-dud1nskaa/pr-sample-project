package org.example.chat;

public class Message {

    private final String sender;
    private final String recipient;
    private final String text;

    public Message(String sender, String recipient, String text) {
        this.sender = sender;
        this.recipient = recipient;
        this.text = text;
    }

    public String getSender() {
        return sender;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getText() {
        return text;
    }

    public boolean isBroadcast() {
        return "ALL".equals(recipient);
    }

    @Override
    public String toString() {
        if (isBroadcast()) {
            return "[" + sender + " -> ALL]: " + text;
        }

        return "[" + sender + " -> " + recipient + "]: " + text;
    }
}