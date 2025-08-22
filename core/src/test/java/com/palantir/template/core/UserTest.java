/*
 * Copyright (c) 2025 Palantir Technologies Inc. All rights reserved.
 */
package com.palantir.template.core;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

final class UserTest {

    @Test
    void testUserCreation() {
        User user = new User("123", "John Doe", "john.doe@example.com");

        assertThat(user.getId()).isEqualTo("123");
        assertThat(user.getName()).isEqualTo("John Doe");
        assertThat(user.getEmail()).isEqualTo("john.doe@example.com");
    }

    @Test
    void testUserCreationWithNullId() {
        assertThatThrownBy(() -> new User(null, "John Doe", "john.doe@example.com"))
                .isInstanceOf(NullPointerException.class)
                .hasMessage("id cannot be null");
    }

    @Test
    void testUserCreationWithNullName() {
        assertThatThrownBy(() -> new User("123", null, "john.doe@example.com"))
                .isInstanceOf(NullPointerException.class)
                .hasMessage("name cannot be null");
    }

    @Test
    void testUserCreationWithNullEmail() {
        assertThatThrownBy(() -> new User("123", "John Doe", null))
                .isInstanceOf(NullPointerException.class)
                .hasMessage("email cannot be null");
    }

    @Test
    void testUserEquality() {
        User user1 = new User("123", "John Doe", "john.doe@example.com");
        User user2 = new User("123", "John Doe", "john.doe@example.com");
        User user3 = new User("456", "Jane Doe", "jane.doe@example.com");

        assertThat(user1).isEqualTo(user2);
        assertThat(user1).isNotEqualTo(user3);
        assertThat(user1.hashCode()).isEqualTo(user2.hashCode());
    }

    @Test
    void testUserToString() {
        User user = new User("123", "John Doe", "john.doe@example.com");
        String userString = user.toString();

        assertThat(userString).contains("123");
        assertThat(userString).contains("John Doe");
        assertThat(userString).contains("john.doe@example.com");
    }
}
