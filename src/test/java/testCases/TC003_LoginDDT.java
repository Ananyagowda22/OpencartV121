
package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass{

    /*
     Data is valid -- login success -- test pass -- logout
     Data is invalid -- login failed -- test pass
    */
	

    @Test(dataProvider = "LoginData",  dataProviderClass = DataProviders.class, groups = "Datadriven")
    public void verify_loginDDT(String email, String pwd, String exp)
    {
    	
    	logger.info("******Starting of TC003 LoginDDt***");
        //HomePage
    	try {
        HomePage hp=new HomePage(driver);
        hp.clickMyAccount();
        hp.clickLogin();

        //Login
        LoginPage lp=new LoginPage(driver);
        lp.setEmail(email);
        lp.setPassword(pwd);
        lp.clickLogin();

        //MyAccount
        MyAccountPage macc=new MyAccountPage(driver);
        boolean targetPage=macc.isMyAccountPageExists();
        

        if(exp.equalsIgnoreCase("Valid"))
        {
            if(targetPage==true)
            {
                macc.ClickLogout();
                Assert.assertTrue(true);
            }
            else
            {
                Assert.assertTrue(false);
            }
        }

        if(exp.equalsIgnoreCase("Invalid"))
        {
            if(targetPage==true)
            {
                macc.ClickLogout();
                Assert.assertTrue(false);
            }
            else
            {
                Assert.assertTrue(true);
            }
        }
    } catch(Exception e) {
    	Assert.fail();
    }
        
        logger.info("******ending of TC003 LoginDDt^********");


    }

}

