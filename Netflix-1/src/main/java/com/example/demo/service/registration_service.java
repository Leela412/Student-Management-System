package com.example.demo.service;
import java.util.List;
import java.util.Optional;

import com.example.demo.models.registration;

public interface registration_service {
	public String registration(registration r);//to send single data
	//multiple data
	public String registrations(List<registration> re);
	//to delete user details
	public String deletebyId(Integer id);
	public String deletebyEmail(String email);
	public String deletebyUsername(String username);
	public String deletebyMobilenumber(Long mobilenumber);
	//to fetch data
	public Optional<registration> registrationdatabyId(Integer id);
	public registration registrationdatabyEmail(String email);
	public registration registrationdatabyUsername(String username);
	public registration registrationdatabyMobilenumber(Long mobilenumber);
	public List<registration> getalldetails();

}
