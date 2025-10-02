package com.example.itcase;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.ContextConfiguration;

import lombok.extern.log4j.Log4j2;

@Log4j2
@SpringBootTest(classes = ItcaseApplication.class)
@ActiveProfiles({ "itcase", "with_db" })
@ContextConfiguration(initializers = { DbInitializer.class })
@TestInstance(Lifecycle.PER_CLASS)
public abstract class AbstractIntegrationTest {

	@Autowired
	private MongoTemplate mongoTemplate;

	@Autowired
	ApplicationContext context;

	@BeforeAll
	void printContextHash() {
		logContextHash(getClass().getSimpleName(), context);
	}

	protected void logContextHash(String label, ApplicationContext ctx) {
		LOG.info(">>> [{}] Context hash: {}", label, ctx.hashCode());
	}

	@BeforeEach
	void cleanDatabase() {
		// alle Collections droppen, damit Tests unabhängig bleiben
		mongoTemplate.getDb().drop();
	}

}
