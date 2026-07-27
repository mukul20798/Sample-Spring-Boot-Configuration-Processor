package com.example.configurationprocessor;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class DatabasePropertiesTest {

    @Test
    void fieldsAreNullByDefault() {
        DatabaseProperties properties = new DatabaseProperties();

        assertThat(properties.getUsername()).isNull();
        assertThat(properties.getPassword()).isNull();
        assertThat(properties.getServer()).isNull();
    }

    @Test
    void settersUpdateValues() {
        Server server = new Server();
        server.setIp("127.0.0.1");

        DatabaseProperties properties = new DatabaseProperties();
        properties.setUsername("admin");
        properties.setPassword("secret");
        properties.setServer(server);

        assertThat(properties.getUsername()).isEqualTo("admin");
        assertThat(properties.getPassword()).isEqualTo("secret");
        assertThat(properties.getServer()).isSameAs(server);
    }
}
