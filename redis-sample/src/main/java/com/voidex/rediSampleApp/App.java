package com.voidex.rediSampleApp;


public class App {
    public static void main(String[] args) {
        RedisService redis = new RedisService("localhost", 6379);

        String userName = "karthikclgid";
        String password = "abcd@1234";

        try{
            redis.store(userName, password);
            System.out.println("Password of " + userName + " is " + redis.retrieve(userName));
        } catch(Exception e){
            System.out.println("Unexpected Error: " + e);
        } finally{
            redis.close();
        }
    }
}
