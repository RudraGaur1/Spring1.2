package com.rudra.controller;


import com.rudra.dao.UserDAO;
import com.rudra.Registrationformmodel.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;


@Controller
public class RegistrationController {
	
	@Autowired
	private UserDAO userDAO;
	
	@GetMapping("/register")
	public ModelAndView showForm() {
		return new ModelAndView("register","user", new User());
	}
	
	@PostMapping("/register")
	public ModelAndView submitForm(@ModelAttribute("user") User user) {
		userDAO.saveUser(user);
		ModelAndView mv = new ModelAndView("register");
		mv.addObject("message","Registration Successful!");
		return mv;
	}

}
