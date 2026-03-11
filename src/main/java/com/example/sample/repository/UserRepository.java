package com.example.sample.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.sample.model.UserEntity;


public interface UserRepository extends JpaRepository<UserEntity,Long> {

}
