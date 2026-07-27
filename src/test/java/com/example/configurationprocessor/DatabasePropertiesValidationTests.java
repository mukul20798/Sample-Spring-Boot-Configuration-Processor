package com.example.configurationprocessor;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.autoconfigure.context.ConfigurationPropertiesAutoConfiguration;
import org.springframework.boot.context.properties.ConfigurationPropertiesBindException;
import org.springframework.boot.context.properties.bind.validation.BindValidationException;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;

class DatabasePropertiesValidationTests {

    private final ApplicationContextRunner contextRunner = new ApplicationContextRunner()
            .withConfiguration(AutoConfigurations.of(ConfigurationPropertiesAutoConfiguration.class))
            .withUserConfiguration(DatabaseProperties.class);

    @Test
    void bindsValidConfiguration() {
        this.contextRunner
                .withPropertyValues("database.username=user", "database.password=secret",
                        "database.server.ip=10.0.0.1", "database.server.port=500")
                .run(context -> {
                    assertThat(context).hasNotFailed();
                    Server server = context.getBean(DatabaseProperties.class).getServer();
                    assertThat(server.getIp()).isEqualTo("10.0.0.1");
                    assertThat(server.getPort()).isEqualTo(500);
                });
    }

    @Test
    void failsFastWhenNestedPortIsOutOfRange() {
        this.contextRunner
                .withPropertyValues("database.server.ip=10.0.0.1", "database.server.port=9999")
                .run(context -> assertThat(context)
                        .getFailure()
                        .isInstanceOf(ConfigurationPropertiesBindException.class)
                        .hasRootCauseInstanceOf(BindValidationException.class)
                        .hasStackTraceContaining("on field 'port'"));
    }

    @Test
    void failsFastWhenNestedIpIsMissing() {
        this.contextRunner
                .withPropertyValues("database.server.port=500")
                .run(context -> assertThat(context)
                        .getFailure()
                        .isInstanceOf(ConfigurationPropertiesBindException.class)
                        .hasRootCauseInstanceOf(BindValidationException.class)
                        .hasStackTraceContaining("on field 'ip'"));
    }

    @Test
    void allowsNestedServerToBeAbsent() {
        this.contextRunner
                .withPropertyValues("database.username=user")
                .run(context -> {
                    assertThat(context).hasNotFailed();
                    assertThat(context.getBean(DatabaseProperties.class).getServer()).isNull();
                });
    }
}
