package com.example.HikariConnectionPool.Repository;

import com.example.HikariConnectionPool.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User,Long> {
}
