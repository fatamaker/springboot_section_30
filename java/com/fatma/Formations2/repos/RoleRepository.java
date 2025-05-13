package com.fatma.Formations2.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fatma.Formations2.entities.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
Role findByRole(String role);
}
