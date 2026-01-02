package com.myapp;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Notification sms =  new SMSNotification(
                "MyApp",
                "Your OTP is 1234",
                "9876543210"
        );
        sms.send();
        System.out.println("sent status:"+sms.getStatus());


    }
}