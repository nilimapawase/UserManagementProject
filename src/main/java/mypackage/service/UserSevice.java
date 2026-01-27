package mypackage.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import mypackage.model.Users;
import mypackage.repository.UserRepository;

public class UserSevice {
	
	@Autowired
	UserRepository urepo;
	
	public Users Adduser(Users u)
	{
		urepo.save(u);
		return u;
	}
	
	public List<Users>GetUsers()
	{
		List<Users> lst=new ArrayList<>();
		for(Users s:urepo.findAll())
		{
			Users st=new Users(s.getUser_id(),s.getUser_name(),s.getEmail_address(),s.getMobile_number(),s.getCity(),s.getPassword(),s.getRole());
			lst.add(st);
		}
		return lst;
	}

}
