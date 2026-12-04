package com.fincore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fincore.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {

}
