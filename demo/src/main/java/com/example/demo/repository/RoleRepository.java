package com.example.demo.repository;

import com.example.demo.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    // Rol ismine göre (örn: ROLE_ADMIN) rolü bulmak için:
    Optional<Role> findByRoleName(String roleName);
}