package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

/*  Data Is Valid - Login Success - test Pass -logout
 * Data  is Valid --Login Failed  -  Test Fail
 * 
 * Data is InValid - Login Success - test Fail - logout
 * Data is Invalid  -Login Failed - test Pass
 * 
 */


public class TC003_LoginDDT extends BaseClass {
	
	@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class,groups="Datadriven")
	public void verify_loginDDT(String email, String pwd, String exp) {
	    logger.info("*********** Starting TC003_LoginDDT ********** ");
	    
	    try {
	        // HomePage
	        HomePage hp = new HomePage(driver);
	        hp.clickMyAccount();
	        hp.clickLogin();
	        
	        // Login Page
	        LoginPage lp = new LoginPage(driver);
	        lp.setEmail(email);
	        lp.setPassword(pwd);
	        lp.clickLogin();
	        
	        // My Account Page
	        MyAccountPage macc = new MyAccountPage(driver);
	        boolean targetPage = false;
	        
	        try {
	            targetPage = macc.isMyAccountPageExists();  // returns true if login successful
	        } catch (Exception e) {
	            targetPage = false;
	        }

	        if (exp.equalsIgnoreCase("Valid")) {
	            if (targetPage) {
	                macc.clickLogout();
	                Assert.assertTrue(true);
	            } else {
	                Assert.fail("Expected valid login, but login failed.");
	            }
	        } else if (exp.equalsIgnoreCase("Invalid")) {
	            if (targetPage) {
	                macc.clickLogout(); // unexpected success
	                Assert.fail("Expected login failure, but login succeeded.");
	            } else {
	                Assert.assertTrue(true);  // expected failure
	            }
	        }

	    } catch (Exception e) {
	        logger.error("Test execution failed due to exception: " + e.getMessage());
	        Assert.fail();
	    }

	    logger.info("*********** Finished TC003_LoginDDT ********** ");
	}

	

	
}
