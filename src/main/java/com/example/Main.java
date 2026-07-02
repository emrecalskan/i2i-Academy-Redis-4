package com.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import redis.clients.jedis.Jedis;

public class Main {
    public static void main(String[] args) {
        String redisHost = "localhost";
        int redisPort = 6379;

        ObjectMapper objectMapper = new ObjectMapper();

        try (Jedis jedis = new Jedis(redisHost, redisPort)) {

            System.out.println("Connected to Redis successfully.");

            // Insert 10,000 Person objects into Redis
            for (int i = 1; i <= 10000; i++) {
                Person person = new Person(i, "Person_" + i, 18 + (i % 50));

                String key = "person:" + i;
                String jsonValue = objectMapper.writeValueAsString(person);

                jedis.set(key, jsonValue);
            }

            System.out.println("10,000 Person objects inserted into Redis.");

            // Retrieve 10,000 Person objects from Redis
            for (int i = 1; i <= 10000; i++) {
                String key = "person:" + i;
                String jsonValue = jedis.get(key);

                Person person = objectMapper.readValue(jsonValue, Person.class);

                // Print only a few records to verify
                if (i <= 5 || i > 9995) {
                    System.out.println(person);
                }
            }

            System.out.println("10,000 Person objects retrieved from Redis.");

        } catch (Exception e) {
            System.out.println("An error occurred:");
            e.printStackTrace();
        }
    }
}