package UtilsClasses;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class Signature {

	private static final String BASE_PATH = "/api/v1";

	public static String getApiKey() {
		String apiKey = System.getenv("API_KEY");

		if (apiKey == null || apiKey.isBlank()) {
			throw new RuntimeException("API_KEY environment variable is not set");
		}

		return apiKey;
	}

	private static String getApiSecret() {
		String apiSecret = System.getenv("API_KEY_SECRET");

		if (apiSecret == null || apiSecret.isBlank()) {
			throw new RuntimeException("API_KEY_SECRET environment variable is not set");
		}

		return apiSecret;
	}

	public static String getTimestamp() {
		return String.valueOf(System.currentTimeMillis());
	}

	public static String generateSignature(String method, String endpointPath, String payload, String timestamp)
			throws Exception {

		String path;

		if (endpointPath.startsWith("/")) {
			path = BASE_PATH + endpointPath;
		} else {
			path = BASE_PATH + "/" + endpointPath;
		}

		if (payload == null) {
			payload = "";
		}

		String dataToSign = method + path + payload + timestamp;

		Mac mac = Mac.getInstance("HmacSHA256");

		SecretKeySpec secretKey = new SecretKeySpec(getApiSecret().getBytes(java.nio.charset.StandardCharsets.UTF_8),
				"HmacSHA256");

		mac.init(secretKey);

		byte[] hash = mac.doFinal(dataToSign.getBytes(java.nio.charset.StandardCharsets.UTF_8));

		StringBuilder hexString = new StringBuilder();

		for (byte b : hash) {
			hexString.append(String.format("%02x", b));
		}

		System.out.println("====================================");
		System.out.println("Method     : " + method);
		System.out.println("Path       : " + path);
		System.out.println("Payload    : " + payload);
		System.out.println("Timestamp  : " + timestamp);
		System.out.println("DataToSign : " + dataToSign);
		System.out.println("Signature  : " + hexString);
		System.out.println("====================================");

		return hexString.toString();
	}
}