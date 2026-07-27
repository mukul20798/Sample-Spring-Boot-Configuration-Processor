package com.example.configurationprocessor;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(classes = ConfigurationProcessorApplication.class)
class ConfigurationProcessorApplicationTests {

	@Autowired
	private ApplicationContext context;

	@Test
	void contextLoads() {
		assertThat(context.getBean(DatabaseProperties.class)).isNotNull();
	}

	@Test
	void mainStartsApplication() {
		ConfigurationProcessorApplication.main(new String[0]);
	}

}
