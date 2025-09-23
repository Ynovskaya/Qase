package tests;

import org.testng.annotations.Test;

public class LoginTest extends BaseTest{

    @Test
    public void checkLoginPositive() {
        loginPage.openPage()
                .login("yanovskayalizok@gmail.com", "QaseIO313131");
    }
    @Test
    public void checkLoginWithEmptyPasswordNegative() {
        loginStep.checkNegativeLoginWithEmptyPassword();
    }
    @Test
    public void checkLoginWithEmptyEmailNegative() {
        loginStep.checkNegativeLoginWithEmptyEmail();
    }
    @Test
    public void checkWithTestCred() {
        loginStep.checkNegativeLoginWithTestCred();
    }
}
