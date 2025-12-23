package com.hirecv.auth.repository;

import com.hirecv.auth.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
    Optional<Client> findByClientCode(String clientCode);
    Optional<Client> findByClientEmail(String clientEmail);
    boolean existsByClientCode(String clientCode);
    boolean existsByClientEmail(String clientEmail);
}