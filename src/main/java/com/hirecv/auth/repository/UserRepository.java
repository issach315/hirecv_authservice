package com.hirecv.auth.repository;

import com.hirecv.auth.entity.User;
import com.hirecv.auth.enums.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUserEmail(String userEmail);
    boolean existsByUserEmail(String userEmail);
    List<User> findByTenantClient_ClientIdAndUserRole(Long clientId, UserRole userRole);
    List<User> findByTenantClient_ClientId(Long clientId);
}