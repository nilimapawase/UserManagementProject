package mypackage.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mypackage.model.Users;
import mypackage.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	UserRepository urepo;
	
	public Users AddUser(Users u)
	{
		urepo.save(u);
		return u;
	}
	
//	public List<Users>GetUsers()
//	{
//		List<Users> lst=new ArrayList<>();
//		for(Users s:urepo.findAll())
//		{
//			Users st=new Users(s.getUser_id(),s.getUser_name(),s.getEmail_address(),s.getMobile_number(),s.getCity(),s.getPassword(),s.getRole());
//			lst.add(st);
//		}
//		return lst;
//	}

}
