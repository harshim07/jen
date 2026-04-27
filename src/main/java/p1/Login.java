package p1;
public class Login {
public static String validate(String username, String password) {
	if(username == null || password == null)
		return "invalid input";
	else if(username.equals("admin") && password.equals("admin123"))
			return "login success";
	else
		return "login fail";
}
public static void main(String[] args) {
	System.out.println(validate("admin", "admin123"));
}
}
