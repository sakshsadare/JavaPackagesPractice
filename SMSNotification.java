package com.myapp;

public class SMSNotification extends Notification{
    private String phoneNumber;
    public SMSNotification(String sender, String message,String phoneNumber){
        super(sender, message);
        this.phoneNumber = phoneNumber;

    }
    public void send(){
        System.out.println("Sending SMS to: "+ phoneNumber);
        System.out.println("From: "+sender );
        System.out.println("Message: "+message);
        sent = true;
    }
}
