package steps;

import pages.LoginPage;
import pages.ProjectPage;

public class ProjectStep {

    LoginPage loginPage;
    ProjectPage projectPage;

    public ProjectStep() {
        loginPage = new LoginPage();
        projectPage = new ProjectPage();
    }

    public void checkPositiveCreateOfProject() {
        projectPage.waitTillOpen()
                .createProject("TestCreateProject")
                .openPage()
                .waitTillOpen();
    }

    public void checkOfDeletingTheProject() {
        projectPage.waitTillOpen()
                .createProject("TestCreateProject")
                .openPage()
                .waitTillOpen()
                .deleteProject("TestCreateProject")
                .checkOfDeleting("TestCreateProject");
    }
}
