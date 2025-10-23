package com.tekpyramid.BookMyDoctor.Repository;

import com.tekpyramid.BookMyDoctor.Entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role,Integer> {
    Role findByRoleName(String roleName);
}
