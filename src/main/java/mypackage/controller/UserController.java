package mypackage.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import mypackage.model.Users;
import mypackage.service.UserSevice;

public class UserController {
	
	@Autowired
	UserSevice uservice;
	
	@GetMapping("/register")
	public String AddUsers(Model m)
	{
		List<Users> lst=uservice.GetUsers();
		m.addAttribute("userslist", lst);
		Users user=new Users();
		m.addAttribute("user", user);
		return "registration";
	}

}
