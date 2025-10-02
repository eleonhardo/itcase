package com.example.itcase;

import org.springframework.boot.test.util.TestPropertyValues;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.utility.DockerImageName;

import lombok.extern.log4j.Log4j2;

@Log4j2
public class DbInitializer implements ApplicationContextInitializer<ConfigurableApplicationContext> {

    private static MongoDBContainer dbContainer;

    @Override
    public void initialize(ConfigurableApplicationContext applicationContext) {
        initDb();

        String host = dbContainer.getHost();
        String port = dbContainer.getFirstMappedPort().toString();

        LOG.info("Init MongoDB: {}:{} ", host, port);

        TestPropertyValues.of(
                "spring.data.mongodb.host=" + host,
                "spring.data.mongodb.port=" + port
        ).applyTo(applicationContext.getEnvironment());
    }

    static void initDb() {
        if (dbContainer == null) {
            LOG.info("Creating MongoDB container...");
            dbContainer = new MongoDBContainer(DockerImageName.parse("mongo:6.0"));
        }
        if (!dbContainer.isRunning()) {
            LOG.info("Starting MongoDB container...");
            dbContainer.start();
        }
    }
}

