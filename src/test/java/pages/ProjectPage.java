package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class ProjectPage {

    protected SelenideElement logo = $x("//span[text()='Create new project']");

    public ProjectPage openPage() {
        open("/projects");
        return this;
    }

    public ProjectPage waitTillOpen() {
        logo.shouldBe(visible).shouldHave(
                text("Create new project")
        );
        return this;
    }

    public ProjectPage createProject(String project) {
        $(byText("Create new project")).click();
        $("#project-name").setValue(project);
        $(byText("Create project")).click();
        return this;
    }

    public ProjectPage deleteProject(String project) {
        $(byText(project))
                .ancestor("tr")
                .find("button[aria-label='Open action menu']")
                .click();
        $("[data-testid=remove]").click();
        $x("//span[text()='Delete project']").click();
        return this;
    }

    public ProjectPage checkOfDeleting(String project) {
        $(project).shouldNotBe(visible);
        return this;
    }
}
