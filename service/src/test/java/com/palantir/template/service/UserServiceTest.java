/*
 * Copyright (c) 2025 Palantir Technologies Inc. All rights reserved.
 */
package com.palantir.template.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.palantir.template.core.User;
import com.palantir.template.core.UserRepository;

@ExtendWith(MockitoExtension.class)
final class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    private UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserService(userRepository);
    }

    @Test
    void testCreateUser() {
        User user = new User("123", "John Doe", "john.doe@example.com");
        when(userRepository.save(user)).thenReturn(user);

        User result = userService.createUser(user);

        assertThat(result).isEqualTo(user);
        verify(userRepository).save(user);
    }

    @Test
    void testGetUser() {
        String userId = "123";
        User user = new User(userId, "John Doe", "john.doe@example.com");
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        Optional<User> result = userService.getUser(userId);

        assertThat(result).isPresent().contains(user);
        verify(userRepository).findById(userId);
    }

    @Test
    void testGetUserNotFound() {
        String userId = "123";
        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        Optional<User> result = userService.getUser(userId);

        assertThat(result).isEmpty();
        verify(userRepository).findById(userId);
    }

    @Test
    void testGetAllUsers() {
        List<User> users = Arrays.asList(
                new User("123", "John Doe", "john.doe@example.com"),
                new User("456", "Jane Doe", "jane.doe@example.com"));
        when(userRepository.findAll()).thenReturn(users);

        List<User> result = userService.getAllUsers();

        assertThat(result).hasSize(2).containsExactlyElementsOf(users);
        verify(userRepository).findAll();
    }

    @Test
    void testDeleteUser() {
        String userId = "123";

        userService.deleteUser(userId);

        verify(userRepository).deleteById(userId);
    }
}
