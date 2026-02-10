package org.example.models;

public class User {
    private final String userId;
    private final Account account;

    public User(String userId,Account account){
        this.userId=userId;
        this.account=account;
    }

    public String getUserId() {
        return userId;
    }

    public Account getAccount() {
        return account;
    }
}
