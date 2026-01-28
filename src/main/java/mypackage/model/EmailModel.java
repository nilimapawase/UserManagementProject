package mypackage.model;

public class EmailModel {
	
	private String user_name;
	private String email_address;
	private String subject;
	private String message;
	public EmailModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public EmailModel(String user_name, String email_address, String subject, String message) {
		super();
		this.user_name = user_name;
		this.email_address = email_address;
		this.subject = subject;
		this.message = message;
	}
	public String getUser_name() {
		return user_name;
	}
	public void setUser_name(String user_name) {
		this.user_name = user_name;
	}
	public String getEmail_address() {
		return email_address;
	}
	public void setEmail_address(String email_address) {
		this.email_address = email_address;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}

}
