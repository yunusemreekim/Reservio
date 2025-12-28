package com.yunah.reservio.service;

import java.util.List;

import com.yunah.reservio.dto.DtoUser;
import com.yunah.reservio.dto.DtoUserIU;
import com.yunah.reservio.dto.DtoLogin;

public interface IUserService {
	
	public DtoUser saveUser(DtoUserIU dtoUserIU);

	public DtoUser login(DtoLogin dtoLogin);
	
	public List<DtoUser> getUsers();
	
	public DtoUser getOneUser(Integer id);
	
	public void deleteUser(Integer id);
	
	public DtoUser updateUser(DtoUserIU dtoUserIU,Integer id);
	
}

