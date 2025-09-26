package com.example.demo.services;

import com.example.demo.model.UserDTO;
import java.util.*;

public interface UserService {
	
	UserDTO getUserById(Long id);
    List<UserDTO> getAllUsers();
    UserDTO createUser(UserDTO userDTO);

}
