package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.AccountRegistrationPage;
import PageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass  {

	@Test(groups={"Regression","Master"})
	public void verify_account_registration()
	{
		
		logger.info("*********** starting TC001_AccountRegistrationTest************");
		
		try
		{
		HomePage hp=new HomePage (driver);
		hp.clickMyAccount();
		hp.clickRegister();
		
		AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
		
		logger.info("proving Customer details.....");
		
		regpage.setFirstName(randomeString().toUpperCase());
		regpage.setLastName(randomeString().toUpperCase());
		
		regpage.setEmail(randomeString()+"@gmail.com"); // randomly generated the
		
		//regpage.setTelephone(randomeNumber());
		
		
		
		String password=randomeAlphaNumberic();
		
		regpage.setPassword(password);
		//regpage.setConfirmPassword (password);
		
		
		
		regpage.setPrivacyPolicy();
		
		
		
		regpage.clickContinue();
		
		logger.info("validated Expected Message");
		
		String confmsg = regpage.getConfirmationMsg();
		logger.info("Actual confirmation message: " + confmsg);
		Assert.assertEquals(confmsg, "Your Account Has Been Created!", "Account creation confirmation message did not match.");


		}
		catch(Exception e)
		{
			    logger.error("Test failed due to: " + e.getMessage());
			    e.printStackTrace();
			    Assert.fail("Exception during registration test: " + e.getMessage());
			
		}
		
		logger.info("*********** Finished TC001_AccountRegistrationTest************");
	}
	
		
}
	

	
	
