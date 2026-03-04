package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CheckBoxPage;

public class CheckBoxTest extends BaseTest {

    @Test
    public void testCheckboxSelection() {
        CheckBoxPage page = new CheckBoxPage(driver);
        page.openPage();
        page.expandAllNodes();
        page.selectHome();

        Assert.assertTrue(page.isResultDisplayed());
    }
}