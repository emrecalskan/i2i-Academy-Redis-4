# i2i-Academy-Redis-4
Redis Caching with Java, Docker, and RedisInsight

This project demonstrates the fundamentals of using Redis as an in-memory data store for high-performance caching. The application is developed in Java and uses the Jedis client library to communicate with a Redis server running inside a Docker container. RedisInsight is used as the graphical interface for monitoring and managing the stored data.

The project begins with setting up a local Redis environment using Docker. The official Redis image is deployed and exposed on port 6379, allowing the Java application to establish a connection. In addition, the RedisInsight container is used to visualize the Redis database, inspect stored keys, and verify that data is successfully written and retrieved.

A simple Person class is implemented with three attributes: id, name, and age. The Java application generates 10,000 dummy Person objects inside a loop. Each object is serialized into JSON format and stored in Redis using a unique key (person:1, person:2, ..., person:10000). This simulates a high-volume caching scenario commonly encountered in modern applications.

After completing the insertion process, the application performs another loop to retrieve all stored objects from Redis. The retrieved JSON data is deserialized back into Person objects, and several sample records are printed to the console to verify that the caching operations were completed successfully.

This project highlights the advantages of Redis compared to traditional relational databases for caching purposes. Since Redis stores data primarily in memory, read and write operations are significantly faster than disk-based database systems. Unlike a standard Java HashMap, Redis stores data independently of the application process, making it accessible across multiple applications and preserving cached data while the Redis server remains active.

Overall, this project provides a practical introduction to Redis, Docker containerization, RedisInsight, and Java-based client development. It demonstrates how Redis can efficiently handle large volumes of cached data while maintaining excellent performance and simplicity.
