package com.voidex.rediSampleApp;

import redis.clients.jedis.Jedis;

public class RedisService {
    private final Jedis jedis;
    
    RedisService(String host, Integer port){
        this.jedis = new Jedis(host, port);
        System.out.println("Successfully Started Redis Connection...");
    }

    public void store(String keyString, String vaString){
        jedis.set(keyString, vaString);
    }

    public String retrieve(String keyString){
        return jedis.get(keyString);
    }

    public void remove(String keyString){
        jedis.del(keyString);
        System.out.println("Successfully deleted the entry: " + keyString);
    }

    public void close(){
        jedis.close();
        System.out.println("Successfully Closed Redis Connection...");

    }
}
