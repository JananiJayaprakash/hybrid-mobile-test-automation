package UtilsClasses;

import org.testng.Assert;

public class HybridTestError {

	public static void print(String pageName, Object apiValue, Object appValue) {
		System.err.println("❌ " + pageName + " Failed");
		System.err.println("API Error / Value: " + apiValue);
		System.err.println("App Error / Value: " + appValue);
	}

	public static void fail(String pageName, Object apiValue, Object appValue) {
		print(pageName, apiValue, appValue);
		Assert.fail(pageName + " failed | API: " + apiValue + " | App: " + appValue);
	}
}