package com.yunah.reservio.service.impl;

import com.yunah.reservio.auth.model.Role;
import com.yunah.reservio.dto.DtoUser;
import com.yunah.reservio.dto.DtoUserIU;
import com.yunah.reservio.entities.User;
import com.yunah.reservio.repository.UserRepository;
import com.yunah.reservio.service.IUserService;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

public class UserServiceImpl implements IUserService{

	@Autowired
	private UserRepository userRepository;
	
	@Override
	public DtoUser saveUser(DtoUserIU dtoUserIU) {
		DtoUser response=new DtoUser();
		User user=new User();
		BeanUtils.copyProperties(dtoUserIU, user);
		
		if(dtoUserIU.getRole()!=null) {
			user.setRole(Role.valueOf(dtoUserIU.getRole()));
		}else {
			user.setRole(Role.ROLE_USER);
		}
		
		User dbUser=userRepository.save(user);
		BeanUtils.copyProperties(dbUser, response);
		
		return response;
	}

	@Override
	public List<DtoUser> getUsers() {
		List<DtoUser> dtoUsers=new ArrayList<>();
		List<User> users=userRepository.findAll();
		for (User user : users) {
			DtoUser dtoUser=new DtoUser();
			BeanUtils.copyProperties(user, dtoUser);
			dtoUsers.add(dtoUser);
		}
		return dtoUsers;
	}

	@Override
	public DtoUser getOneUser(Integer id) {
		DtoUser response=new DtoUser();
		Optional<User> optional=userRepository.findById(id);
		if (!optional.isEmpty()) {
			User dbUser=optional.get();
			BeanUtils.copyProperties(dbUser, response);
			return response;
		}else {
			return null;
		}
	}

	@Override
	public void deleteUser(Integer id) {
		Optional<User> optional=userRepository.findById(id);
		if(!optional.isEmpty()) {
			userRepository.delete(optional.get());
		}
	}

	@Override
	public DtoUser updateUser(DtoUserIU dtoUserIU, Integer id) {
		Optional<User> optional=userRepository.findById(id);
		DtoUser dtoUser=new DtoUser();
		if(!optional.isEmpty()) {
			User dbUser=optional.get();
			dbUser.setEmail(dtoUserIU.getEmail());
			dbUser.setFirstName(dtoUserIU.getFirstName());
			dbUser.setLastName(dtoUserIU.getLastName());
			dbUser.setRole(Role.valueOf(dtoUserIU.getRole()));
			
			BeanUtils.copyProperties(dbUser, dtoUser);
			userRepository.save(dbUser);
			return dtoUser;
		}else {
			return null;
		}
	}

}
