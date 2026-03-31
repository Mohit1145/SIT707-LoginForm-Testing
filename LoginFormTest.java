package sit707_week4;

import org.junit.Assert;
import org.junit.Test;

/**
 * Tests functions in LoginForm.
 * Updated by Mohit (s224796976)
 */
public class LoginFormTest 
{

	@Test
	public void testStudentIdentity() {
		String studentId = "s224796976";
		System.out.println("Checking Student ID...");
		Assert.assertNotNull("Student ID is null", studentId);
		Assert.assertEquals("s224796976", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "Mohit";
		System.out.println("Checking Student Name...");
		Assert.assertNotNull("Student name is null", studentName);
		Assert.assertEquals("Mohit", studentName);
	}
	
	@Test
    public void testFailEmptyUsernameAndEmptyPasswordAndDontCareValCode()
    {
		System.out.println("Test Case: Empty Username + Empty Password");
		LoginStatus status = LoginForm.login(null, null);
		System.out.println("Result: " + status.getErrorMsg());
		Assert.assertFalse(status.isLoginSuccess());
		Assert.assertEquals("Empty Username", status.getErrorMsg());
    }
	
	@Test
    public void testFailEmptyUsernameAndWrongPasswordAndDontCareValCode()
    {
		System.out.println("Test Case: Empty Username + Wrong Password");
		LoginStatus status = LoginForm.login(null, "xyz");
		System.out.println("Result: " + status.getErrorMsg());
		Assert.assertFalse(status.isLoginSuccess());
		Assert.assertEquals("Empty Username", status.getErrorMsg());
    }
	
	@Test
    public void testFailEmptyUsernameAndCorrectPasswordAndDontCareValCode()
    {
		System.out.println("Test Case: Empty Username + Correct Password");
		LoginStatus status = LoginForm.login(null, "ahsan_pass");
		System.out.println("Result: " + status.getErrorMsg());
		Assert.assertFalse(status.isLoginSuccess());
		Assert.assertEquals("Empty Username", status.getErrorMsg());
    }
	
	@Test
    public void testFailWrongUsernameAndEmptyPasswordAndDontCareValCode()
    {
		System.out.println("Test Case: Wrong Username + Empty Password");
		LoginStatus status = LoginForm.login("abc", null);
		System.out.println("Result: " + status.getErrorMsg());
		Assert.assertFalse(status.isLoginSuccess());
		Assert.assertEquals("Empty Password", status.getErrorMsg());
    }
	
	@Test
    public void testFailWrongUsernameAndWrongPasswordAndDontCareValCode()
    {
		System.out.println("Test Case: Wrong Username + Wrong Password");
		LoginStatus status = LoginForm.login("abc", "xyz");
		System.out.println("Result: " + status.getErrorMsg());
		Assert.assertFalse(status.isLoginSuccess());
		Assert.assertEquals("Credential mismatch", status.getErrorMsg());
    }
	
	@Test
    public void testFailWrongUsernameAndCorrectPasswordAndDontCareValCode()
    {
		System.out.println("Test Case: Wrong Username + Correct Password");
		LoginStatus status = LoginForm.login("abc", "ahsan_pass");
		System.out.println("Result: " + status.getErrorMsg());
		Assert.assertFalse(status.isLoginSuccess());
		Assert.assertEquals("Credential mismatch", status.getErrorMsg());
    }
	
	@Test
    public void testFailCorrectUsernameAndEmptyPasswordAndDontCareValCode()
    {
		System.out.println("Test Case: Correct Username + Empty Password");
		LoginStatus status = LoginForm.login("ahsan", null);
		System.out.println("Result: " + status.getErrorMsg());
		Assert.assertFalse(status.isLoginSuccess());
		Assert.assertEquals("Empty Password", status.getErrorMsg());
    }
	
	@Test
    public void testFailCorrectUsernameAndWrongPasswordAndDontCareValCode()
    {
		System.out.println("Test Case: Correct Username + Wrong Password");
		LoginStatus status = LoginForm.login("ahsan", "xyz");
		System.out.println("Result: " + status.getErrorMsg());
		Assert.assertFalse(status.isLoginSuccess());
		Assert.assertEquals("Credential mismatch", status.getErrorMsg());
    }
	
	@Test
    public void testPassCorrectUsernameAndCorrectPasswordAndEmptyValidationCode()
    {
		System.out.println("Test Case: Correct Username + Correct Password + Empty Code");
		LoginStatus status = LoginForm.login("ahsan", "ahsan_pass");
		System.out.println("Login Result: " + status.getErrorMsg());
		Assert.assertTrue(status.isLoginSuccess());
		Assert.assertEquals("123456", status.getErrorMsg());

		System.out.println("Validation Code Result (null): " + LoginForm.validateCode(null));
		Assert.assertFalse(LoginForm.validateCode(null));
    }
	
	@Test
    public void testPassCorrectUsernameAndCorrectPasswordAndWrongValidationCode()
    {
		System.out.println("Test Case: Correct Username + Correct Password + Wrong Code");
		LoginStatus status = LoginForm.login("ahsan", "ahsan_pass");
		System.out.println("Login Result: " + status.getErrorMsg());
		Assert.assertTrue(status.isLoginSuccess());
		Assert.assertEquals("123456", status.getErrorMsg());

		System.out.println("Validation Code Result (abcd): " + LoginForm.validateCode("abcd"));
		Assert.assertFalse(LoginForm.validateCode("abcd"));
    }
	
	@Test
    public void testPassCorrectUsernameAndCorrectPasswordAndCorrectValidationCode()
    {
		System.out.println("Test Case: Correct Username + Correct Password + Correct Code");
		LoginStatus status = LoginForm.login("ahsan", "ahsan_pass");
		System.out.println("Login Result: " + status.getErrorMsg());
		Assert.assertTrue(status.isLoginSuccess());
		Assert.assertEquals("123456", status.getErrorMsg());

		System.out.println("Validation Code Result (123456): " + LoginForm.validateCode("123456"));
		Assert.assertTrue(LoginForm.validateCode("123456"));
    }
}