package Utils;

import org.testng.annotations.DataProvider;

public class DataProviderUtil {

    @DataProvider(name = "loginData")
    public static Object[][] getLoginData() {
        return new Object[][]{
                {"admin", "admin123"},
                {"user", "wrongpass"}
        };
    }
}