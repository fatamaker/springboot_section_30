package com.fatma.Formations2.service;

import java.util.List;

import com.fatma.Formations2.entities.Role;
import com.fatma.Formations2.entities.User;

public interface UserService {
	void deleteAllusers();

	void deleteAllRoles();

	User saveUser(User user);

	User findUserByUsername(String username);

	Role addRole(Role role);

	User addRoleToUser(String username, String rolename);

	List<User> findAllUsers();
}
