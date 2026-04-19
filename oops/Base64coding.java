package CWA_oops_java;

import java.util.Base64;
public class Base64coding {
    public static void main(String[] args) {
        byte[] binaryData = "hello apsara".getBytes();
        String base64Encoding  =  Base64.getEncoder().encodeToString(binaryData);
        System.out.println("Base64 Encoding = "+ base64Encoding);

        String base64decoding = "aGVsbG8gYXBzYXJh";
        byte[] binarydata = Base64.getDecoder().decode(base64decoding);
        System.out.println(" Base64 Decoding  = "+ new String(binarydata));
    }
}
