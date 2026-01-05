package com.yunah.reservio.service.impl;

import com.yunah.reservio.auth.model.Role;
import com.yunah.reservio.dto.DtoLogin;
import com.yunah.reservio.dto.DtoUser;
import com.yunah.reservio.dto.DtoUserIU;
import com.yunah.reservio.entities.User;
import com.yunah.reservio.repository.UserRepository;
import com.yunah.reservio.service.IUserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements IUserService {

	@Autowired
	private UserRepository userRepository;

	private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

	@Override
	public DtoUser saveUser(DtoUserIU dtoUserIU) {
		if(userRepository.findByEmail(dtoUserIU.getEmail()).isPresent()){
			throw new RuntimeException("This email is already in use.");
		}

		DtoUser response = new DtoUser();
		User user = new User();
		BeanUtils.copyProperties(dtoUserIU, user);

		user.setPassword(passwordEncoder.encode(dtoUserIU.getPassword()));

		if (dtoUserIU.getRole() != null && dtoUserIU.getRole().equalsIgnoreCase("ADMIN")) {
			user.setRole(Role.ROLE_ADMIN);
		}else {
			user.setRole(Role.ROLE_USER);
		}

		User dbUser = userRepository.save(user);
		BeanUtils.copyProperties(dbUser, response);

		return response;
	}

	@Override
	public DtoUser login(DtoLogin dtoLogin) {
		User user = userRepository.findByEmail(dtoLogin.getEmail())
				.orElseThrow(() -> new RuntimeException("Invalid username or password."));

		if (!passwordEncoder.matches(dtoLogin.getPassword(), user.getPassword())) {
			throw new RuntimeException("Invalid username or password.");
		}

		DtoUser response = new DtoUser();
		BeanUtils.copyProperties(user, response);
		response.setId(user.getId());
		return response;
	}

	@Override
	public List<DtoUser> getUsers() {
		List<DtoUser> dtoUsers = new ArrayList<>();
		List<User> users = userRepository.findAll();
		for (User user : users) {
			DtoUser dtoUser = new DtoUser();
			BeanUtils.copyProperties(user, dtoUser);
			dtoUsers.add(dtoUser);
		}
		return dtoUsers;
	}

	@Override
	public DtoUser getOneUser(Integer id) {
		DtoUser response = new DtoUser();
		Optional<User> optional = userRepository.findById(id);
		if (optional.isPresent()) {
			User dbUser = optional.get();
			BeanUtils.copyProperties(dbUser, response);
			return response;
		} else {
			return null;
		}
	}

	@Override
	public void deleteUser(Integer id) {
		Optional<User> optional = userRepository.findById(id);
		if (optional.isPresent()) {
			userRepository.delete(optional.get());
		}
	}

	@Override
	public DtoUser updateUser(DtoUserIU dtoUserIU, Integer id) {
		Optional<User> optional = userRepository.findById(id);
		DtoUser dtoUser = new DtoUser();
		if (optional.isPresent()) {
			User dbUser = optional.get();
			dbUser.setEmail(dtoUserIU.getEmail());
			dbUser.setFirstName(dtoUserIU.getFirstName());
			dbUser.setLastName(dtoUserIU.getLastName());

			if(dtoUserIU.getPassword() != null && !dtoUserIU.getPassword().isEmpty()){
				dbUser.setPassword(passwordEncoder.encode(dtoUserIU.getPassword()));
			}

			if(dtoUserIU.getRole() != null) {
				dbUser.setRole(Role.valueOf(dtoUserIU.getRole()));
			}

			User updatedUser = userRepository.save(dbUser);
			BeanUtils.copyProperties(updatedUser, dtoUser);
			return dtoUser;
		} else {
			return null;
		}
	}
}