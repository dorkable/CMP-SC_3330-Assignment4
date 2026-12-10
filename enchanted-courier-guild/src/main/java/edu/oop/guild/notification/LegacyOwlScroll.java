package edu.oop.guild.notification;

public class LegacyOwlScroll {
    public String dispatchScroll(String recipient, String inscription) {
        if(recipient == null || recipient.isBlank()){
            throw new IllegalArgumentException("Can not be null");
        }
        if(inscription == null || inscription.isBlank()){
            throw new IllegalArgumentException("Can not be null");
        }

        return "Owl scroll sent to " + recipient + ": " + inscription;
    }
}
