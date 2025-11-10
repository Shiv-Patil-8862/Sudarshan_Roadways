package com.example.sudharshanlogistics.Repository;

import com.example.sudharshanlogistics.Entity.Permissions;
import com.example.sudharshanlogistics.Entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Repository
public interface PermissionsRepository extends JpaRepository<Permissions, UUID> {
    Collection<Object> getPermissionsByRole(Role savedRole);

    List<Permissions> getPermissionsByRole_Id(UUID roleId);
}
