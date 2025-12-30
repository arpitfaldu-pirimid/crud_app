package com.example.demo.Repository;

import com.example.demo.Entity.Loan;
import com.example.demo.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User,Long> {



}