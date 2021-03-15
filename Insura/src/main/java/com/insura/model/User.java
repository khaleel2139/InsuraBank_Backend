package com.insura.model;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.Table;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import javax.persistence.*;


@Entity(name = "User")
@Table(name = "user_authentication_tbl")
public class User {

	public User() {
	}

	@Id
	@GeneratedValue
	private Long id;

	@NotEmpty(message = "First name should not be empty")
	@Size(min = 5, max = 20, message = "First name must be between 5 to 20 characters")
	@Column(name = "fld_firstname")
	private String firstname;
	
	@NotEmpty(message = "Last name should not be empty")
	@Size(min = 5, max = 20, message = "Last name must be between 5 to 20 characters")
	@Column(name = "fld_lastname")
	private String lastname;
	
	@Size(min = 6, max = 50,message = "Email must be between 6 to 50 characters only")
	@Column(name = "fld_email", unique = true)
	private String email;
	
	@Size(min = 8, message = "Password must be between 8 and 20 characters")
	@Column(name = "fld_password")
	private String password;
	
	@Column(name = "fld_uuid")
	private String uuid;
	
	public User(
			@NotEmpty(message = "First name should not be empty") @Size(min = 5, max = 20, message = "First name must be between 5 to 20 characters") String firstname,
			@NotEmpty(message = "Last name should not be empty") @Size(min = 5, max = 20, message = "Last name must be between 5 to 20 characters") String lastname,
			@Email(message = "Please provide a valid email") @Size(min = 6, max = 50, message = "Email must be between 6 to 50 characters only") String email,
			@Size(min = 8, message = "Password must be between 8 and 20 characters") String password, String uuid, Set<Role> roles) {
		this.firstname = firstname;
		this.lastname = lastname;
		this.email = email;
		this.password = password;
		this.uuid = uuid;
		this.roles = roles;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}


	@Column(name = "fld_token")
	private String token;
	
	@ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id"))
    private Set<Role> roles = new HashSet<>();
	

	public long getId() {
		return id;
	}

	public Set<Role> getRoles() {
		return roles;
	}

	public void setRoles(Set<Role> roles) {
		this.roles = roles;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFirstname() {
		return firstname;
	}

	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}

	public String getLastname() {
		return lastname;
	}

	public void setLastname(String lastname) {
		this.lastname = lastname;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "User [id=" + id + ", firstname=" + firstname + ", lastname=" + lastname + ", email=" + email
				+ ", password=" + password + ", uuid=" + uuid + ", token=" + token + ", roles=" + roles + "]";
	}


}
