package steps;

import pages.LoginPage;
import pages.ProjectPage;

public class LoginStep {

    LoginPage loginPage;
    ProjectPage projectPage;

    public LoginStep() {
        loginPage = new LoginPage();
        projectPage = new ProjectPage();
    }

    public void auth() {
        loginPage.openPage()
                .login("yanovskayalizok@gmail.com", "QaseIO313131");
    }

    public void checkNegativeLoginWithEmptyPassword() {
        loginPage.openPage()
                .login("yanovskayalizok@gmail.com", "");
        loginPage.checkErrorMessage("This field is required");
    }

    public void checkNegativeLoginWithEmptyEmail() {
        loginPage.openPage()
                .login("", "QaseIO313131");
        loginPage.checkErrorMessage("This field is required");
    }
    public void checkNegativeLoginWithTestCred() {
        loginPage.openPage()
                .login("Test", "Test");
        loginPage.checkPopUpErrorMessage();

    }
}
