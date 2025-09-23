package tests;

import org.testng.annotations.Test;

public class ProjectTest extends BaseTest {

    @Test
    public void checkCreateProject() {
        loginStep.auth();
        projectStep.checkPositiveCreateOfProject();
    }

    @Test
    public void checkDeletingProject() {
        loginStep.auth();
        projectStep.checkOfDeletingTheProject();
    }
}
