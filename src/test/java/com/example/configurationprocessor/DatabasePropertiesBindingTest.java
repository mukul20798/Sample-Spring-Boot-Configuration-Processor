package com.example.configurationprocessor;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(classes = ConfigurationProcessorApplication.class, properties = {
        "database.username=root",
        "database.password=root-password",
        "database.server.ip=192.168.0.10",
        "database.server.port=600"
})
class DatabasePropertiesBindingTest {

    @Autowired
    private DatabaseProperties databaseProperties;

    @Test
    void flatPropertiesAreBound() {
        assertThat(databaseProperties.getUsername()).isEqualTo("root");
        assertThat(databaseProperties.getPassword()).isEqualTo("root-password");
    }

    @Test
    void nestedServerPropertiesAreBound() {
        assertThat(databaseProperties.getServer()).isNotNull();
        assertThat(databaseProperties.getServer().getIp()).isEqualTo("192.168.0.10");
        assertThat(databaseProperties.getServer().getPort()).isEqualTo(600);
    }
}
