package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.models.registration;

public interface registration_repository extends JpaRepository<registration, Integer>{

	void deleteByEmail(String email);

	void deleteByUsername(String username);

	void deleteByMobilenumber(Long mobilenumber);

	registration findByEmail(String email);

	registration findByUsername(String username);

	registration findByMobilenumber(Long mobilenumber);

}
