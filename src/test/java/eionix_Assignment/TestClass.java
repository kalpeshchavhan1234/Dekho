package eionix_Assignment;

import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(Listener_S.class)
public class TestClass extends BaseC {

	@Test(dataProvider = "getData")
//	public void runTest(String user, String pass, String user1, String pass2, String firstN, String MiddleN,
//			String lastN, String empID, String UserNa, String passs, String Cpass) {
	public void runTest(HashMap<String, String> data) {
		WebDriver driver = getDriver();

		LoginFunction lf = new LoginFunction(driver);
		lf.isLoginFieldDisplay();
		Assert.assertTrue(lf.isErrorDisplayForInvalidLogin(data.get("user"), data.get("pass")));
		Assert.assertTrue(lf.isLoginSuccess(data.get("user1"), data.get("pass2")));
		PIM_Page pp = new PIM_Page(driver);

		pp.clickPIM();
		pp.addEmployee(data.get("firstN"), data.get("MiddleN"), data.get("lastN"), data.get("empID"));
		pp.createLogindetails(data.get("UserNa"), data.get("passs"), data.get("Cpass"));
		Assert.assertEquals(pp.isUserAdded(), "Successfully Saved");

	}

	@DataProvider(parallel = true)
	public Object[][] getData() {

//		return new Object[][] {
//				{ "kalpesh", "12345", "Admin", "admin123", "kalpesh", "Kal", "pesh", "104", "kapil896", "Soul@1234",
//						"Soul@1234" },
//				{ "kalpesh1", "422", "Admin", "admin123", "aaryan", "aarr", "yaan", "677", "aaryan162624", "Soul@1234",
//						"Soul@1234" },
//				{ "kalpeshhshd", "1234", "Admin", "admin123", "shahrukh", "shah", "rukh", "207", "ninad17309",
//						"Soul@1234", "Soul@1234" } };
//
//	}

		HashMap<String, String> map = new HashMap<String, String>();

		map.put("user", "kalpesh");
		map.put("pass", "12345");
		map.put("user1", "Admin");
		map.put("pass2", "admin123");
		map.put("firstN", "haramkhor");
		map.put("MiddleN", "hara");
		map.put("lastN", "khor");
		map.put("empID", "1234");
		map.put("UserNa", "haram12");
		map.put("passs", "Soul@1234");
		map.put("Cpass", "Soul@1234");

		HashMap<String, String> map2 = new HashMap<String, String>();
		map2.put("user", "kalpesh");
		map2.put("pass", "12345");
		map2.put("user1", "Admin");
		map2.put("pass2", "admin123");
		map2.put("firstN", "saapsukha");
		map2.put("MiddleN", "saap");
		map2.put("lastN", "sukha");
		map2.put("empID", "2322");
		map2.put("UserNa", "sap123");
		map2.put("passs", "Soul@1234");
		map2.put("Cpass", "Soul@1234");

		return new Object[][] { { map }, { map2 } };

	}
}
