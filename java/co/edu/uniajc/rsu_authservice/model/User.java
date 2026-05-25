package co.edu.uniajc.rsu_authservice.model;

public class User {

private Long idUser;
private String username;
private String password;
private String name;
private String role;
private boolean active;

public Long getIdUser() {
	return idUser;
}

public void setIdUser(Long idUser) {
	this.idUser = idUser;
}

public String getUsername() {
	return username;
}

public void setUsername(String username) {
	this.username = username;
}

public String getPassword() {
	return password;
}

public void setPassword(String password) {
	this.password = password;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public String getRole() {
	return role;
}

public void setRole(String role) {
	this.role = role;
}

public boolean isActive() {
	return active;
}

public void setActive(boolean active) {
	this.active = active;
}

public User(Long idUser, String username, String password, String name, String role, boolean active) {
	super();
	this.idUser = idUser;
	this.username = username;
	this.password = password;
	this.name = name;
	this.role = role;
	this.active = active;
}

public User() {
	super();
}



}