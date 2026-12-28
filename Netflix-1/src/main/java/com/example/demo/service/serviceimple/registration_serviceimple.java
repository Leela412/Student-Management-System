package com.example.demo.service.serviceimple;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.models.registration;
import com.example.demo.repository.registration_repository;
import com.example.demo.service.registration_service;
@Service
public class registration_serviceimple implements registration_service {
	final registration_repository repo;

	registration_serviceimple(registration_repository repo) {
		this.repo = repo;
	}
	@Override
	public String registration(com.example.demo.models.registration r) {
		repo.save(r);
		return "Successfully inserted";
	}
	@Override
	public String registrations(List<com.example.demo.models.registration> re) {
		repo.saveAll(re);
		return "Successfully inserted";
	}
	@Override
	public String deletebyId(Integer id) {
	    repo.deleteById(id);
		return "Successfully deleted: "+id;
	}

	@Override
	public String deletebyEmail(String email) {
		repo.deleteByEmail(email);
		return "Successfully deleted: "+email;
	}

	@Override
	public String deletebyUsername(String username) {
		repo.deleteByUsername(username);
		return "Successfully deleted: "+username;
	}

	@Override
	public String deletebyMobilenumber(Long mobilenumber) {
		repo.deleteByMobilenumber(mobilenumber);
		return "Successfully deleted: "+mobilenumber;
	}

	@Override
	public Optional<com.example.demo.models.registration> registrationdatabyId(Integer id) {
	
		return repo.findById(id);
	}

	@Override
	public com.example.demo.models.registration registrationdatabyEmail(String email) {
		return repo.findByEmail(email);
	}

	@Override
	public com.example.demo.models.registration registrationdatabyUsername(String username) {
		return repo.findByUsername(username);
	}

	@Override
	public com.example.demo.models.registration registrationdatabyMobilenumber(Long mobilenumber) {
		return repo.findByMobilenumber(mobilenumber);
	}
	@Override
	public List<registration> getalldetails(){
		return repo.findAll();
	}

}
