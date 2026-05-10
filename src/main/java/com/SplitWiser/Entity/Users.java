package com.SplitWiser.Entity;

import jakarta.persistence.*;

@Entity
@SequenceGenerator(
    name = "mySequence",
    sequenceName = "User_sequence",
    initialValue = 20,
    allocationSize = 1
)
@Table(name = "USER4")
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "mySequence")
    @Column(name = "USERID")
    private Long id;

    @Column(name = "USERNAME")
    private String name;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "PASSWORD")
    private String password;

    @Column(name = "ROLE")
    private String role;

    public Users() {}

    // getters & setters - IMPORTANT: names must follow JavaBean convention
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

	
}
