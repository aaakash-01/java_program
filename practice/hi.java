package practice;

import java.util.Base64;

public class hi {
    public static void main(String[] args) {
        byte[] binaryData = "Hello, World!".getBytes(); // binary data
        String base64Encoded = Base64.getEncoder().encodeToString(binaryData);
        System.out.println("Base64 encoded: " + base64Encoded);
    }
}