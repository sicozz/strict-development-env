/*
 * Copyright (c) 2025 Palantir Technologies Inc. All rights reserved.
 */
package com.palantir.template.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.palantir.template.core.User;
import com.palantir.template.core.UserRepository;

/** Service class for user operations. */
public final class UserService {
    private static final Logger LOG = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Create a new user.
     *
     * @param user the user to create
     * @return the created user
     */
    public User createUser(User user) {
        LOG.info("Creating user: {}", user.getId());
        return userRepository.save(user);
    }

    /**
     * Get a user by ID.
     *
     * @param id the user ID
     * @return optional containing the user if found
     */
    public Optional<User> getUser(String id) {
        LOG.debug("Getting user: {}", id);
        return userRepository.findById(id);
    }

    /**
     * Get all users.
     *
     * @return list of all users
     */
    public List<User> getAllUsers() {
        LOG.debug("Getting all users");
        return userRepository.findAll();
    }

    /**
     * Delete a user by ID.
     *
     * @param id the user ID
     */
    public void deleteUser(String id) {
        LOG.info("Deleting user: {}", id);
        userRepository.deleteById(id);
    }
}
