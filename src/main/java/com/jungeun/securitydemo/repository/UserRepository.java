package com.jungeun.securitydemo.repository;

import com.jungeun.securitydemo.domain.Board;
import com.jungeun.securitydemo.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
  User findByUsername(String username);
}
