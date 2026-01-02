package com.myapp;

public abstract class Notification {
    protected String sender;
    protected String message;
    protected boolean sent;

    public Notification(String sender,String message){
        this.sender = sender;
        this.message = message;
        this.sent = false;
    }
    public abstract void send();
    public boolean getStatus(){
        return sent;
    }

}
