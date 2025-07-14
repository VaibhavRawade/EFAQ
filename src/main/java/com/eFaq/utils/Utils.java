package com.eFaq.utils;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class Utils {

	public static  String returnRegNo(Long maxKey1,String formatForYear)
	{
		String key= maxKey1+"";
		key = key.trim();
		if (key.length()==1) {
			key="000000"+key;
		}
		if (key.length()==2) {
			key="00000"+key;
		}
		if (key.length()==3) {
			key="0000"+key;
		}
		if (key.length()==4) {
			key="000"+key;
		}
		if (key.length()==5) {
			key="00"+key;
		}
		if (key.length()==6) {
			key="0"+key;
		}
		return formatForYear+'B'+key;
	}
	public static  String returDeathnRegNo(Long maxKey1,String formatForYear)
	{
		String key= maxKey1+"";
		key = key.trim();
		if (key.length()==1) {
			key="000000"+key;
		}
		if (key.length()==2) {
			key="00000"+key;
		}
		if (key.length()==3) {
			key="0000"+key;
		}
		if (key.length()==4) {
			key="000"+key;
		}
		if (key.length()==5) {
			key="00"+key;
		}
		if (key.length()==6) {
			key="0"+key;
		}
		return formatForYear+'D'+key;
	}	
	
	public static String encryptPassword(String password) {
        try {
            // Use SHA-256 to hash the password
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] encodedHash = digest.digest(password.getBytes(StandardCharsets.UTF_8));

            // Encode the hashed password using Base64
            return Base64.getEncoder().encodeToString(encodedHash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error occurred while encrypting the password", e);
        }
    }
}
