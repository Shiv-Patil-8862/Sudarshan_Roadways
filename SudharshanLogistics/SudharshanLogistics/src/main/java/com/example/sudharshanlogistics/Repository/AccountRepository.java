package com.example.sudharshanlogistics.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.sudharshanlogistics.Entity.Account;

import java.util.List;
import java.util.UUID;

@Repository
public interface AccountRepository extends JpaRepository<Account, UUID> {

    List<Account> findByAccountNameContainingIgnoreCase(String accountName);

    boolean existsByParty(com.example.sudharshanlogistics.Entity.Party party);
}
