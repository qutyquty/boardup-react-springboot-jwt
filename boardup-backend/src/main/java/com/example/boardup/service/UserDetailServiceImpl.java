package com.example.boardup.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.boardup.dto.CustomUser;
import com.example.boardup.dto.Users;
import com.example.boardup.mapper.UserMapper;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class UserDetailServiceImpl implements UserDetailsService {
	@Autowired
	private UserMapper userMapper;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		log.info(":::::::::: UserDetailServiceImpl ::::::::::");
		log.info("- username : " + username);

		Users user = null;
		try {
			user = userMapper.select(username);
			log.info("user info : " + user);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (user == null) {
			throw new UsernameNotFoundException("Cannot find user: " + username);
		}

		CustomUser customUser = new CustomUser(user);
		return customUser;
	}
}
