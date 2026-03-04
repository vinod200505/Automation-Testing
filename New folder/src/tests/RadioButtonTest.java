package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.RadioButtonPage;

public class RadioButtonTest extends BaseTest {

    @Test
    public void testYesRadioButton() {
        RadioButtonPage page = new RadioButtonPage(driver);
        page.openPage();
        page.clickYes();

        Assert.assertEquals(page.getResult(), "Yes");
    }

    @Test
    public void testImpressiveRadioButton() {
        RadioButtonPage page = new RadioButtonPage(driver);
        page.openPage();
        page.clickImpressive();

        Assert.assertEquals(page.getResult(), "Impressive");
    }

    @Test
    public void testNoRadioButtonDisabled() {
        RadioButtonPage page = new RadioButtonPage(driver);
        page.openPage();

        Assert.assertTrue(page.isNoDisabled());
    }
}