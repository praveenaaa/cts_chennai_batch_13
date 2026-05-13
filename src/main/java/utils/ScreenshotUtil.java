package utils;



import org.openqa.selenium.*;
import com.google.common.io.Files;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    public static String capture(WebDriver driver, String testName) {

        String time = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss").format(new Date());
        String path = "Screenshots/" + testName + "_" + time + ".png";

        try {
            File src = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);
            File dest = new File(path);
            dest.getParentFile().mkdirs();
            Files.copy(src, dest);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return path;
    }
}
