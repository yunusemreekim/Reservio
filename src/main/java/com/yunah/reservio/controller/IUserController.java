package com.yunah.reservio.controller;

import java.util.List;

import com.yunah.reservio.dto.DtoLogin;
import com.yunah.reservio.dto.DtoUser;
import com.yunah.reservio.dto.DtoUserIU;

public interface IUserController {
	public DtoUser saveUser(DtoUserIU dtoUserIU);
	
	public List<DtoUser> getUsers();
	
	public DtoUser getOneUser(Integer id);
	
	public void deleteUser(Integer id);
	
	public DtoUser updateUser(DtoUserIU dtoUserIU,Integer id);

	public DtoUser login(DtoLogin dtoLogin);
	
}