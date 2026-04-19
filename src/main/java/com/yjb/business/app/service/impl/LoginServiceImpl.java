package com.yjb.business.app.service.impl;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.yjb.business.app.dao.UserMapper;
import com.yjb.business.app.dao.UserRolesMapper;
import com.yjb.business.app.dto.RequestUserDto;
import com.yjb.business.app.dto.RequestUserRolesDto;
import com.yjb.business.app.entity.UserEntity;
import com.yjb.business.app.form.RequestLoginDto;
import com.yjb.business.app.form.RequestRegistDto;
import com.yjb.business.app.service.LoginService;

@Service// 
public class LoginServiceImpl extends BaseService<UserEntity> implements LoginService {

	@Autowired
	UserMapper userMapper;
	@Autowired
	UserRolesMapper userRolesMapper;
	
	public String getUserByPwd(RequestLoginDto loginRequest) {
		Gson gson = new Gson();
		RequestUserDto dto = new RequestUserDto();
		dto.setUsername(loginRequest.getUsername());
		dto.setPassword(loginRequest.getPassword());
    	List<UserEntity> bookObj = userMapper.selectUserById(dto);
    	if(bookObj.size() > 0) {
    		System.out.println(bookObj.get(0));
    		return gson.toJson(bookObj.get(0)).toString();
    	}
		String book = gson.toJson(new UserEntity()).toString();
        return book;
	}

	@Override
	public String insertUser(RequestRegistDto requestRegistDto) {
		RequestUserDto dto = new RequestUserDto();
		BeanUtils.copyProperties(requestRegistDto, dto);
		int cnt = userMapper.insertUser(dto);
		if(cnt ==0) {
			return null;
		}
		List<UserEntity> userList = userMapper.selectUserByPwd(dto);
		
		RequestUserRolesDto requestUserRolesDto= new RequestUserRolesDto();
		requestUserRolesDto.setUserId(userList.get(0).getId());
		requestUserRolesDto.setRoleId(requestRegistDto.getType());
		cnt = userRolesMapper.insertUserRoles(requestUserRolesDto);
		if(cnt ==0) {
			return null;
		}
		
		userList = userMapper.selectUserById(dto);
    	if(userList.size() > 0) {
    		System.out.println(userList.get(0));
    		Gson gson = new Gson();
    		return gson.toJson(userList.get(0)).toString();
    	}
    	return null;
	}
}
