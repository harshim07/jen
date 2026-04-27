package p1;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest {
	@Test
	public void testNullPass() {
		Assert.assertEquals(Login.validate("admin", null), "invalid input");
	}
	@Test
	public void testNullUsername() {
		Assert.assertEquals(Login.validate(null, "admin123"), "invalid input");
	}
	@Test
	public void testNullValue() {
		Assert.assertEquals(Login.validate(null, null), "invalid input");
	}
	@Test
	public void testWrongPass() {
		Assert.assertEquals(Login.validate("admin", "wrongpass"), "login fail");
	}
	@Test
	public void testSuccess() {
		Assert.assertEquals(Login.validate("admin", "admin123"), "login success");
	}
}
