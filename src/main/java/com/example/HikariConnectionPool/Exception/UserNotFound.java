package com.example.HikariConnectionPool.Exception;

public class UserNotFound extends RuntimeException{
    public  UserNotFound(String message){
        super(message);
    }
}
