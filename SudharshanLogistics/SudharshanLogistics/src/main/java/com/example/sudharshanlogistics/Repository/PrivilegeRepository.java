package com.example.sudharshanlogistics.Repository;

import com.example.sudharshanlogistics.Entity.Privilege;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrivilegeRepository extends JpaRepository<Privilege, UUID> {
}
