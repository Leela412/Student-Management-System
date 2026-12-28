package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.registration;
import com.example.demo.service.registration_service;

@Controller
@RestController
@CrossOrigin("http://localhost:4200")
@RequestMapping("/api/v1")
public class registration_controller {
	final registration_service service;
	public registration_controller(registration_service service) {
		this.service=service;
	}
	@PostMapping("/registration")
	public String registration(@RequestBody registration r) {
		return service.registration(r);
	}
	@PostMapping("/registrations")
	public String registrations(@RequestBody List<registration> re) {
		return service.registrations(re);
	}
	@PostMapping("/registration/{id}")
	public String deletebyId(@PathVariable Integer id) {
		return service.deletebyId(id);
	}
	@PostMapping("/registration/{email}")
	public String deletebyEmail(@PathVariable String email) {
		return service.deletebyEmail(email);
	}
	@PostMapping("/registration/{mobilenumber}")
	public String deletebyMobilenumber(@PathVariable String mobilenumber) {
		return service.deletebyEmail(mobilenumber);
	}
	@PostMapping("/registration/{username}")
	public String deletebyUsername(@PathVariable String username) {
		return service.deletebyEmail(username);
	}
	@GetMapping("/registration/{id}")
	public Optional<registration> registrationdatabyId(@PathVariable Integer id){
		return service.registrationdatabyId(id);
	}
	@GetMapping("/registration/{email}")
	public registration registrationdatabyEmail(@PathVariable String email){
		return service.registrationdatabyEmail(email);
	}
	@GetMapping("/registration/{username}")
	public registration registrationdatabyUsername(@PathVariable String username){
		return service.registrationdatabyUsername(username);
	}
	@GetMapping("/registration/{mobilenumber}")
	public registration registrationdatabyMobilenumber(@PathVariable Long mobilenumber){
		return service.registrationdatabyMobilenumber(mobilenumber);
	}
	@GetMapping("/all details")
	public List<registration> getalldetails(){
		return service.getalldetails();
	}
	
}
