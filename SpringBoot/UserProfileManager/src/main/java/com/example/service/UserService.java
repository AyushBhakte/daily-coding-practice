package com.example.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.dto.UserRequestDTO;
import com.example.dto.UserResponseDTO;
import com.example.entity.User;
import com.example.entity.UserProfile;
import com.example.exception.ResourceNotFoundException;
import com.example.repository.UserRepository;


@Service
public class UserService {
  
	private final UserRepository userRepository;

	public UserService(UserRepository userRepository) {
	
		this.userRepository = userRepository;
	}
	
	 public UserResponseDTO createUser(UserRequestDTO dto) {
	        User user = new User();
	        
	        user.setUsername(dto.getUsername());

	        user.setEmail(dto.getEmail());
	        user.setPassword(dto.getPassword());

	        UserProfile profile = new UserProfile();
	        profile.setBio(dto.getBio());
	        profile.setPhone(dto.getPhone());
	        profile.setAddress(dto.getAddress());

	        profile.setUser(user);   // set the owning side
	        user.setProfile(profile);

	        return toResponse(userRepository.save(user));
	    }


	 		
	 		public UserResponseDTO getUser(Long id) {

	 		User user = userRepository.findById(id)
	 				.orElseThrow(() ->
            new ResourceNotFoundException(
               "User not found with ID: " + id
                ));

	 		return toResponse(user);
	 		}

	    

	    private UserResponseDTO toResponse(User user) {
	        UserResponseDTO res = new UserResponseDTO();
	        res.setId(user.getId());
	        res.setUsername(user.getUsername());
	        res.setEmail(user.getEmail());
	        res.setBio(user.getProfile().getBio());
	        res.setPhone(user.getProfile().getPhone());
	        res.setAddress(user.getProfile().getAddress());
	        return res;
	    }
	   	
	    public List<UserResponseDTO> getAllUsers() {
	        return userRepository.findAll()
	                .stream()
	                .map(this::toResponse)
	                .toList();
	    }

	    public UserResponseDTO updateUser(Long id, UserRequestDTO dto) {
	        User user = findUser(id);

	        user.setUsername(dto.getUsername());
	        user.setEmail(dto.getEmail());
	        user.setPassword(dto.getPassword());

	        UserProfile profile = user.getProfile();
	        if (profile == null) {
	            profile = new UserProfile();
	            profile.setUser(user);
	            user.setProfile(profile);
	        }
	        profile.setBio(dto.getBio());
	        profile.setPhone(dto.getPhone());
	        profile.setAddress(dto.getAddress());

	        return toResponse(userRepository.save(user));
	    }

	    public void deleteUser(Long id) {
	        User user = findUser(id);       // throws 404 if not found
	        userRepository.delete(user);    // cascade removes the profile too
	    }

	    private User findUser(Long id) {
	        return userRepository.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id));
	    }
	
}