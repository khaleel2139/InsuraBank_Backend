package com.insura.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insura.model.Role;
import com.insura.model.RoleName;

public interface RoleRepository extends JpaRepository<Role, Long> {
	Role findByName(RoleName roleName);
}
