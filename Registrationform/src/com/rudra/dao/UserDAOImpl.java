package com.rudra.dao;

import com.rudra.Registrationformmodel.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


@Repository
public class UserDAOImpl implements UserDAO {
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	@Override
	public void saveUser(User user) {
		String sql="INSERT INTO users (name,email,phone_no,address,password) VALUES(?,?,?,?,?)";
		jdbcTemplate.update(sql,user.getName(),user.getEmail(),user.getPhone_no(),user.getAddress(),user.getPassword());
		
		System.out.println("User saved:" + user.getName());
	
	}
	

}
