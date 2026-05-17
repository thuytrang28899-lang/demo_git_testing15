package Base;

import Report.ExtentReportManager;
import drivers.ChromeDriverManager;
import drivers.DriverFactory;
import drivers.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;


public class BaseTest {
//    Khai báo logger sử dụng cái class kế thừa từ BaseTest
    protected final Logger LOG = LogManager.getLogger(getClass());

    @BeforeSuite
    public void BeforeSuite(){
        LOG.info("Starting before suite -initialize extent report");
        ExtentReportManager.initializeExtentReports();
    }

    @BeforeClass
    public void BeforeClass() {
        LOG.info("Starting before class - initialize webdriver");
        DriverManager driverManager = new ChromeDriverManager();
        driverManager.createWebDriver();

        WebDriver driver = driverManager.getDriver();
        DriverFactory.setDriverThreadLocal(driver);
    }

    @BeforeMethod
    public void BeforeMethod(Method method){
        LOG.info("Starting before method -create test extent report");
        //Khởi tạo TC trong extent Report
        //getName () trả về tên method đang được gọi
        //lưu ý: phải khởi tạo report trong BeforeSuite trước khi gọi createTest
        ExtentReportManager.createTest(method.getName());

    }

    @AfterMethod
    public void AfterMethod(ITestResult testResult){
        LOG.info("Starting after method - check test result and capture screenshot if failed"+ testResult.getMethod().getMethodName());
        //kiểm tra TC có TC fail thì thực hiện capture screenshot và ghi lỗi
        if (testResult.getStatus() == ITestResult.FAILURE){
            //capture screenshot khi TC fail
            ExtentReportManager.captureScreenshot(DriverFactory.getDriver(),testResult.getMethod().getMethodName());
            //Ghi lỗi vào Extent Report
            ExtentReportManager.fail(testResult.getThrowable().toString());
        }

    }

    @AfterClass
    public void AfterClass() {
        LOG.info("Starting after class - quit webdriver");
        WebDriver driver = DriverFactory.getDriver();
        if(driver != null){
            driver.quit();
        }
        DriverFactory.removeDriver();
    }

    @AfterSuite
    public void AfterSuite(){
        LOG.info("Starting after suite - flush extent report");
        //kết thúc và ghi dữ liệu vào file report sau khi chạy tất cả các Case
        ExtentReportManager.flushReports();
        LOG.info("-----Suite finished-----");
    }


}
