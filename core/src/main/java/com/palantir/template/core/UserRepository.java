/*
 * Copyright (c) 2025 Palantir Technologies Inc. All rights reserved.
 */
package com.palantir.template.core;

import java.util.List;
import java.util.Optional;

/** Repository interface for managing users. */
public interface UserRepository {
    /**
     * Save a user to the repository.
     *
     * @param user the user to save
     * @return the saved user
     */
    User save(User user);

    /**
     * Find a user by their ID.
     *
     * @param id the user ID
     * @return an optional containing the user if found
     */
    Optional<User> findById(String id);

    /**
     * Find all users.
     *
     * @return list of all users
     */
    List<User> findAll();

    /**
     * Delete a user by their ID.
     *
     * @param id the user ID
     */
    void deleteById(String id);
}
