package com.SplitWiser.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.SplitWiser.Entity.Users;
import com.SplitWiser.Repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class UserService {
	@Autowired BCryptPasswordEncoder encoder;
	@Autowired
	UserRepository repo;

	public List<Users> getAllUser() {
		
		return repo.findAll();
	}
     @Transactional
	public void AddUser(Users user) {
    	 repo.save(user);
	
		
	}
	public Optional<Users> findUserById(long id) {
	
		return repo.findById(id);
	}
	@Transactional
	public void updateUser(Users user, long id) {
	Users u = repo.findById(id).get();
	u.setName(user.getName());
	u.setPassword(encoder.encode(user.getPassword()));
	u.setEmail(user.getEmail());
	u.setRole(user.getRole());
	repo.save(u);
		
	}
	@Transactional
	public void deleteUser(long id) {
		Users u= repo.findById(id).get();
		repo.delete(u);
		
		
	}

}
