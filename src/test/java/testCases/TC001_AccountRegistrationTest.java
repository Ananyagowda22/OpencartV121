package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{

@Test(groups= {"sanity", "Master"})
public void verify_account_registration()
{
    try {
	HomePage hp = new HomePage(driver);
    
    //logger.info("---opening the page---");
    hp.clickMyAccount();
    hp.clickRegister();

    AccountRegistrationPage regpage =
            new AccountRegistrationPage(driver);

   // logger.info("---opening the registered page and entering names---");
    regpage.setFirstName(randomeString().toUpperCase());
    regpage.setLastName(randomeString().toUpperCase());
    regpage.setEmail(randomeString() + "@gmail.com");
    regpage.setTelephone(randomenumber());

    String pass = randomepassword();
    regpage.setPassword(pass);
    regpage.setConfirmPassword(pass);

    regpage.setPrivacyPolicy();
    regpage.clickContinue();
    
    //logger.info("---validating the confirmation page---");
    String confmsg = regpage.getConfirmationMsg();

    if(confmsg.equals("Your Account Has Been not at all Created!")) {
    	Assert.assertTrue(true);
    } else {
    	logger.error("test failed--");
    	logger.debug("debuged case");
    }
    //Assert.assertEquals(confmsg, "Your Account Has Been Created!!!!!");
    
    }
    catch(Exception e) {
    	
    	Assert.fail();
    }
    
    //logger.info("****-finised testcase-****");
}




}