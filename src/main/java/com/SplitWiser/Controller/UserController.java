package com.SplitWiser.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.SplitWiser.Entity.Users;
import com.SplitWiser.Service.UserService;



@RestController
@RequestMapping("/api")
public class UserController {
	   @Autowired
	    BCryptPasswordEncoder encoder;
	@Autowired
	UserService service;
	@GetMapping("/Users")
	public List<Users>getAllUser(){
		return service.getAllUser();
		
	}
	@PostMapping("/User")
	public void AddUser(@RequestBody Users user) {
		user.setPassword(encoder.encode(user.getPassword()));
		service.AddUser(user);
		
	}
	@GetMapping("/User/{id}")
	public Optional<Users>getUserById(@PathVariable long id){
		return service.findUserById(id);
		
	}
	@PutMapping("/User/{id}")
	public void UpdateUser(@RequestBody Users user,@PathVariable long id) {
		service.updateUser(user,id);
		
	}
	@DeleteMapping("/User/{id}")
	public void deleteUser(@PathVariable long id) {
		service.deleteUser(id);
		
	}
  
}
