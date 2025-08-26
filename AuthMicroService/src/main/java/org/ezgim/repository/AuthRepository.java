package org.ezgim.repository;

import org.ezgim.entity.Auth;

public interface AuthRepository extends GenericRepository<Auth, Long> {

    boolean existsByUsernameAndPassword(String username, String password);
}
