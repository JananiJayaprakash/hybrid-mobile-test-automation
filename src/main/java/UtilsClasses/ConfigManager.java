package UtilsClasses;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class ConfigManager {
   
    private static final String FILE_PATH =
            System.getProperty("user.dir") + "\\configManager.properties";

    public static void saveCategoryId(int categoryId) {
        Properties props = loadProperties();
        props.setProperty("categoryId", String.valueOf(categoryId));
        saveProperties(props);
        System.out.println("💾 Category ID saved to file: " + FILE_PATH);
    }

    public static int loadCategoryId() {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(FILE_PATH)) {
            props.load(fis);
            int id = Integer.parseInt(props.getProperty("categoryId", "1")); 
            System.out.println("📂 Loaded Category ID from file: " + id);
            return id;
        } catch (IOException e) {
            System.out.println("⚠️ Config file not found, using default Category ID = 1");
            return 1; 
        }
    }

    public static void saveAccessToken(String accessToken) {
        Properties props = loadProperties();
        props.setProperty("accessToken", accessToken);
        saveProperties(props);
    }

    public static String loadAccessToken() {
        Properties props = loadProperties();
        return props.getProperty("accessToken");
    }

    public static void saveUserId(int userId) {
        Properties props = loadProperties();
        props.setProperty("userId", String.valueOf(userId));
        saveProperties(props);
    }

    public static int loadUserId() {
        Properties props = loadProperties();
        try {
            return Integer.parseInt(props.getProperty("userId", "0"));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public static void clearAccessToken() {
        Properties props = loadProperties();
        props.remove("accessToken");
        props.remove("userId");
        props.remove("username");
        props.remove("credentialFingerprint");
        saveProperties(props);
    }

    public static void saveUsername(String username) {
        Properties props = loadProperties();
        props.setProperty("username", username);
        saveProperties(props);
    }

    public static String loadUsername() {
        Properties props = loadProperties();
        return props.getProperty("username");
    }

    public static void saveCredentialFingerprint(String username, String password) {
        Properties props = loadProperties();
        props.setProperty("credentialFingerprint", createFingerprint(username, password));
        saveProperties(props);
    }

    public static String loadCredentialFingerprint() {
        Properties props = loadProperties();
        return props.getProperty("credentialFingerprint");
    }

    public static String createFingerprint(String username, String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest((username + "|" + password).getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder();
            for (byte value : hash) {
                hex.append(String.format("%02x", value));
            }
            return hex.toString();
        } catch (Exception e) {
            throw new RuntimeException("Unable to create credential fingerprint", e);
        }
    }

    private static Properties loadProperties() {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(FILE_PATH)) {
            props.load(fis);
        } catch (IOException e) {
            
        }
        return props;
    }

    private static void saveProperties(Properties props) {
        try {
            File file = new File(FILE_PATH);
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            try (FileOutputStream fos = new FileOutputStream(file)) {
                props.store(fos, null);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}