package com.yunah.reservio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.yunah.reservio.entities.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer>{

}
