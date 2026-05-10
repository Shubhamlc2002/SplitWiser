//package com.SplitWiser.Entity;
//
//import java.util.List;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.SequenceGenerator;
//import jakarta.persistence.Table;
//
//@Entity
//@SequenceGenerator(
//	    name = "mySequence",
//	    sequenceName = "User_sequence",
//	    initialValue = 10,
//	    allocationSize = 1
//	)
//@Table(name="Group")
//public class Group {
//	@Id
//	 @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "mySequence")
//    @Column(name = "GRPID")
//	private long grpid;
//	@Column(name="Name")
//	private String name;
//	@Column(name="USERLIST")
//	private List<Users> userList;
//	public Group(String name, List<Users> user) {
//		
//		this.name = name;
//		this.userList = user;
//	}
//	
//	public Group() {
//	
//	}
//
//	public String getName() {
//		return name;
//	}
//	public void setName(String name) {
//		this.name = name;
//	}
//	public List<Users> getUser() {
//		return userList;
//	}
//	public void setUser(List<Users> user) {
//		this.userList = user;
//	}
//	@Override
//	public String toString() {
//		return "Group [id=" + grpid + ", name=" + name + ", user=" + userList + "]";
//	}
//	
//	
//
//}
