package temp;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class SHA256Util {

	//항상 256비트의  hash값이 반환된다.
	public static String toHashValue(String message) {
		StringBuilder hashValue = new StringBuilder();
		
		try {
			
			//step1. SHA-256해시값으로
			MessageDigest md = MessageDigest.getInstance("SHA-256");
			md.update(message.getBytes(StandardCharsets.UTF_8));
			byte [] encodedHash = md.digest();
			
			for(int i = 0 ; i < encodedHash.length ; i ++ ) {
				String hex = Integer.toHexString(0xff & encodedHash[i]);
				if(hex.length() == 1) {
					hashValue.append('0');
				}
				hashValue.append(hex);
			}
			
		} catch (NoSuchAlgorithmException e) {
			System.out.println("SHA-256 암호화 오류");
		}
		
		return hashValue.toString();
	
	}
	

}
