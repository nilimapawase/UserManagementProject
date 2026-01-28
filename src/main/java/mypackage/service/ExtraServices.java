package mypackage.service;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailSender;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import mypackage.model.EmailModel;

@Service
public class ExtraServices {
	@Autowired   //automatic memory provide
	JavaMailSender mailSender;
	
	@Value("${spring.mail.username}")
	public String user_name;
	
	public void sendMail(EmailModel e)
	{
		String msg="";
		try
		{
			MimeMessage message=mailSender.createMimeMessage();
			message.setFrom(new InternetAddress(user_name));
			message.setRecipients(MimeMessage.RecipientType.TO, e.getEmail_address());
			message.setSubject(e.getSubject());
			message.setContent(e.getMessage(),"text/html;charset=utf-8");  //set content of html
			
			mailSender.send(message);
			
			msg="Mail Sent Successfully";
			
		}
		catch(Exception ex)
		{
			System.out.println("Exception="+e.getMessage());
		}	
	}
	
	public String generatePassword(int size)
	{
		String password="";
		String data="abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!@#$";
		Random r=new Random();
		for(int i=1;i<size;i++)
		{
			int p=r.nextInt(0,data.length()-1);
			password+=data.charAt(p);
		}
		return password;
	}

	public String generateOTP(int size)
	{
		String otp="";
		String data="0123456789";
		Random r=new Random();
		for(int i=1;i<size;i++)
		{
			int p=r.nextInt(0,data.length()-1);
			otp+=data.charAt(p);
		}
		return otp;
	}

}
