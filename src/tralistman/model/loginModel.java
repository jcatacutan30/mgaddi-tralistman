package tralistman.model;

public class loginModel {
	private String username, password,	usertype;
	private int userid;
	
	public loginModel()
	{}
	
	public loginModel(String username, String password, String usertype, int userid)
	{
		this.username = username;
		this.password = password;
		this.usertype = usertype;
		this.userid= userid;
	}
	
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getUsertype() {
		return usertype;
	}
	public void setUsertype(String usertype) {
		this.usertype = usertype;
	}
	public int getUserid() {
		return userid;
	}
	public void setUserid(int userid2) {
		this.userid = userid2;
	}
	

}