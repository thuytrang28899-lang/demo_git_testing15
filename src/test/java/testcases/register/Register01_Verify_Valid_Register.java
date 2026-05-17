package testcases.register;

import Base.BaseTest;
import Report.ExtentReportManager;
import drivers.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CommonDialog;
import pages.HomePage;
import pages.LoginPage;
import pages.RegisterPage;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.UUID;

public class Register01_Verify_Valid_Register extends BaseTest {

    @Test
    public void test_valid_register() {
        WebDriver driver = DriverFactory.getDriver();
        driver.manage().window().maximize();
        ExtentReportManager.info("Bước 1: mở trình duyệt và truy cập vào trang Demo1");
        LOG.info("Bước 1: mở trình duyệt và truy cập vào trang Demo1");
        driver.get("https://demo1.cybersoft.edu.vn"); // home page
        //khai bao WebDriverWait
//        WebDriverWait wait = new WebDriverWait(chromeDriver, Duration.ofSeconds(30));

        //khai bao FluentWait
        FluentWait<WebDriver> wait = new FluentWait<>(driver);
        wait.withTimeout(Duration.ofSeconds(30)); // set time out chờ
        wait.pollingEvery(Duration.ofSeconds(1)); // sau bao lâu kiểm tra lại
        wait.ignoring(NoSuchElementException.class); // khai báo exception bỏ qua

        //Khai bao page object
        HomePage homePage = new HomePage(driver);
        RegisterPage registerPage = new RegisterPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        //Pre-condition: User is on Register page
        //Click on 'Đăng Ký' link on the top right
        ExtentReportManager.info("Bước 2: Click vào link 'Đăng ký' trên thanh điều hướng");
        LOG.info("Bước 2: Click vào link 'Đăng ký' trên thanh điều hướng");
        homePage.getTopBarNavigation().navigateToRegisterPage();

        ExtentReportManager.info("Bước 3: Nhập thông tin hợp lệ vào form 'Đăng ký");
        LOG.info("Bước 3: Nhập thông tin hợp lệ vào form 'Đăng ký");
        //Step 1: Enter account on 'Tài Khoản' textbox
        String accountName = UUID.randomUUID().toString(); // 32 ky tu
        String email = accountName + "@example.com";
        System.out.println("Account: " + accountName);
        System.out.println("Email: " + email);

        ExtentReportManager.info("Bước 4:Nhập thông tin hợp lệ vào ô 'Tài khoản");
        LOG.info("Bước 4:Nhập thông tin hợp lệ vào ô 'Tài khoản");
        //khai bao locator kieu By (chưa tìm element)
        registerPage.enterAccount(accountName);

        ExtentReportManager.info("Bước 5: Nhập thông tin hợp lệ vào ô 'Mật khẩu");
        LOG.info("Bước 5: Nhập thông tin hợp lệ vào ô 'Mật khẩu");

        //Step 2: Enter password
        String password = "123456";
        registerPage.enterPassword(password);

        ExtentReportManager.info("Bước 6: Nhập thông tin hợp lệ vào ô 'Nhập lại Mật khẩu");
        LOG.info("Bước 6: Nhập thông tin hợp lệ vào ô 'Nhập lại Mật khẩu");

        //Step 3: Re-enter password
        registerPage.reEnterPassword(password);

        ExtentReportManager.info("Bước 7: Nhập thông tin hợp lệ vào ô 'Họ tên");
        LOG.info("Bước 7: Nhập thông tin hợp lệ vào ô 'Họ tên");

        //Step 4: Enter fullname
        registerPage.enterFullName("John Johnson");

        ExtentReportManager.info("Bước 8:Nhập thông tin hợp lệ vào ô 'Email");
        LOG.info("Bước 8:Nhập thông tin hợp lệ vào ô 'Email");
        //Step 5: Enter email
        registerPage.enterEmail(email);

        ExtentReportManager.info("Bước 9:Click vào nút 'Đăng ký'");
        LOG.info("Bước 9:Click vào nút 'Đăng ký'");
        //Step 6: Click register
        registerPage.clickRegister();

        //Step 7: Verify valid register successfully
        //VP1 (Verify Point 1): 'Đăng Ký thành công' message displays
        ExtentReportManager.info("Bước 10: Kiểm tra trạng thái đăng ký");
        LOG.info(" Bước 10: Kiểm tra trạng thái đăng ký");
        CommonDialog commonDialog = new CommonDialog(driver);
        String recordedRegisterMsg = commonDialog.getMsg();
        Assert.assertEquals(recordedRegisterMsg, "Đăng ký thành công", "Register text message failed !");

        //Wait message dialog disappear
//        commonDialog.waitForDialogDisappear();
        //Click 'Đồng ý' button on message dialog
        ExtentReportManager.info("Bước 11: Nhấn vào nút 'Đóng' trên msg dialog");
        LOG.info("Bước 11: Nhấn vào nút 'Đóng' trên msg dialog");
        commonDialog.clickBtnAgree();

        //VP2: Login successfully with registered account
        //Click 'Dang Nhap' link
        ExtentReportManager.info("Bước 12: Click vào link 'Đăng nhập' trên thanh điều hướng");
        LOG.info("Bước 12: Click vào link 'Đăng nhập' trên thanh điều hướng");
        registerPage.getTopBarNavigation().navigateToLoginPage();

        //Enter account to login
        ExtentReportManager.info("Bước 13: Nhập thông tin hợp lệ vào ô 'Tài khoản'");
        LOG.info("Bước 13: Nhập thông tin hợp lệ vào ô 'Tài khoản'");
        loginPage.enterAccount(accountName);

        //Enter password to login
        ExtentReportManager.info("Bước 14: Nhập thông tin hợp lệ vào ô 'Mật khẩu'");
        LOG.info("Bước 14: Nhập thông tin hợp lệ vào ô 'Mật khẩu'");
        loginPage.enterPassword(password);

        //Click 'Dang Nhap' button
        ExtentReportManager.info("Bước 15: Nhấn vào nút 'Đăng Nhập");
        LOG.info("Bước 15: Nhấn vào nút 'Đăng Nhập");
        loginPage.clickLogin();

        //VP: 'Đăng nhập thành công' message displays
        ExtentReportManager.info("Bước 16: Kiểm tra message 'Đăng nhập thành công' hiển thị");
        LOG.info("Bước 16: Kiểm tra message 'Đăng nhập thành công' hiển thị");
        String recordedLoginMsg = commonDialog.getMsg();
        Assert.assertEquals(recordedLoginMsg, "Đăng nhập thành công", "Login text message failed !");

//        driver.quit(); // Close browser & Quit chromedriver process
    }

}
