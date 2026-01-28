package mypackage.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpSession;
import mypackage.model.EmailModel;
import mypackage.model.OTPModel;
import mypackage.model.Users;
import mypackage.service.ExtraServices;
import mypackage.service.UserService;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class UserApiController {
	
	@Autowired
	UserService uservice;
	
	@Autowired
	ExtraServices es;
	
	@GetMapping("/register")
	public String getAllUsers(Model m)
	{
//		List<Users> lst=uservice.GetUsers();
//		m.addAttribute("userslist", lst);
		Users u=new Users();
		m.addAttribute("User", u);
		
		return "registration";
	}
	
	@PostMapping("/register")
	public String AddUser(@ModelAttribute("User") Users u, Model m,HttpSession session)
	{
		session.setAttribute("user", u);
		
		String otp=es.generateOTP(4);
		session.setAttribute("otp", otp);
		String subject="OTP for Email Verification";
		String message="<h2>Dear "+u.getUser_name()+",</h2><p>Your email verification otp is <h3>"+otp+"</h3></p><br/><h4>Regards,<br/> CIIT Training Instistute</h4>";
		EmailModel em=new EmailModel(u.getUser_name(), u.getEmail_address(), subject, message);
		es.sendMail(em);
		
		return "redirect:ConfirmOTP"; 
	}
	
	@GetMapping("/ConfirmOTP")
	public String ConfirmOTP(Model model) {
		
		OTPModel m=new OTPModel();
		model.addAttribute("otpform", m);
		
		return "ConfirmOTP";
	}
	
	
	@PostMapping("/ConfirmOTP")
	public String ConfirmOTP(@ModelAttribute("otp") OTPModel p, Model model, HttpSession session) {
		
		String sessionotp=session.getAttribute("otp").toString();
		
		if(sessionotp.equals(p.getUser_otp()))
		{
			Users ur=(Users)session.getAttribute("user");
			String password=es.generatePassword(10);
			uservice.AddUser(ur);
			
			String subject="Registration Confirmation";
			String message="<h2>Dear "+ur.getUser_name()+",</h2><p>Your Account has been created successfully. You can login using below credentials:<p>User Name: <b>"+ur.getEmail_address()+"</b><br/>"+"Password: <b>"+ur.getPassword()+"</b></p></p>";
			EmailModel em=new EmailModel(ur.getUser_name(),ur.getEmail_address(),subject,message);
			es.sendMail(em);
			
			model.addAttribute("successmsg", "User added successfully");
		}
		else
		{
			model.addAttribute("errormsg", "otp not matched");
		}
		
		OTPModel m=new OTPModel();
		model.addAttribute("otpform", m);
		
		return "ConfirmOTP";
	}
	

}
