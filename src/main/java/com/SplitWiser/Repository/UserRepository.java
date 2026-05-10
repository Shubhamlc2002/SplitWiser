package com.SplitWiser.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SplitWiser.Entity.Users;


public interface UserRepository extends JpaRepository<Users, Long> {
	Users findByEmail(String email);

}
