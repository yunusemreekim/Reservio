package com.yunah.reservio.controller.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.yunah.reservio.controller.IUserController;
import com.yunah.reservio.dto.DtoUser;
import com.yunah.reservio.dto.DtoUserIU;
import com.yunah.reservio.service.impl.UserServiceImpl;
import com.yunah.reservio.dto.DtoLogin;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/rest/api/user")
public class UserControllerImpl implements IUserController {

	@Autowired
	private UserServiceImpl userService;
	
	@PostMapping(path="/save")
	@Override
	public DtoUser saveUser(@RequestBody @Valid DtoUserIU dtoUserIU) {
		return userService.saveUser(dtoUserIU);
	}

	@GetMapping(path="/get")
	@Override
	public List<DtoUser> getUsers() {
		return userService.getUsers();
	}

	
	@GetMapping(path="/get/{id}")
	@Override
	public DtoUser getOneUser(@PathVariable(name="id") Integer id) {
		return userService.getOneUser(id);
	}

	@DeleteMapping(path="/delete/{id}")
	@Override
	public void deleteUser(@PathVariable(name="id") Integer id) {
		userService.deleteUser(id);
	}

	@PutMapping(path="/update/{id}")
	@Override
	public DtoUser updateUser(@RequestBody @Valid DtoUserIU dtoUserIU,@PathVariable(name="id") Integer id) {
		return userService.updateUser(dtoUserIU, id);
	}

	@PostMapping(path = "/login")
	@Override
	public DtoUser login(@RequestBody @Valid DtoLogin dtoLogin) {
		return userService.login(dtoLogin);
	}
}

