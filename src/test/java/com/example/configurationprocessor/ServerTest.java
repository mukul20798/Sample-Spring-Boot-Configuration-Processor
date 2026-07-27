package com.example.configurationprocessor;

import java.util.Set;

import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;
import javax.validation.ConstraintViolation;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

class ServerTest {

    private static ValidatorFactory validatorFactory;

    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        validatorFactory = Validation.buildDefaultValidatorFactory();
        validator = validatorFactory.getValidator();
    }

    @AfterAll
    static void tearDownValidator() {
        validatorFactory.close();
    }

    @Test
    void portDefaultsTo443() {
        assertThat(new Server().getPort()).isEqualTo(443);
    }

    @Test
    void ipIsNullByDefault() {
        assertThat(new Server().getIp()).isNull();
    }

    @Test
    void settersUpdateValues() {
        Server server = new Server();
        server.setIp("10.0.0.1");
        server.setPort(500);

        assertThat(server.getIp()).isEqualTo("10.0.0.1");
        assertThat(server.getPort()).isEqualTo(500);
    }

    @ParameterizedTest
    @ValueSource(ints = {400, 443, 600, 800})
    void portWithinAllowedRangeIsValid(int port) {
        Server server = new Server();
        server.setPort(port);

        assertThat(validator.validate(server)).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 399, 801, 4000})
    void portOutsideAllowedRangeIsInvalid(int port) {
        Server server = new Server();
        server.setPort(port);

        Set<ConstraintViolation<Server>> violations = validator.validate(server);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getPropertyPath()).hasToString("port");
    }
}
