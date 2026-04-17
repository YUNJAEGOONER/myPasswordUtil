package temp;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class PasswordUtil {
	
	//유저DB
	static Map<String, User> userMemory = new HashMap<>();
	static SHA256Util sha256Util = new SHA256Util();
	
	public static class User{
		
		public String userId;
		
		public String pw;
		
		public User(String userId, String pw) {
			this.userId = userId;
			this.pw = pw;
		}
		
		public String getUserId() {
			return userId;
		}
		
		public String getPw() {
			return pw;
		}
	}
	
	public static String saltGenerator() {
		char [] saltArr = new char[32];
		Random random = new Random();
		
		for(int i = 0 ; i < saltArr.length ; i ++) {
			int ascii = random.nextInt(94) + 33;
			saltArr[i] = (char) ascii;
		}
		
		return new String(saltArr);
	}
	
	public static String passwordGenerator(String pw, String salt) {
		String hashedPW = sha256Util.toHashValue(pw + salt); //password + salt를 hash 통과
		return new String(salt + hashedPW);
	}
	
	public static User join(String userId, String pw) {
		
		if(userMemory.containsKey(userId)) throw new IllegalStateException("이미 사용중인 ID 입니다.");
		
		String salt = saltGenerator(); 
		String encryptedPW = passwordGenerator(pw, salt);
		User user = new User(userId, encryptedPW);
		userMemory.put(userId, user);
		return user;
	}

	public static User Login(String userId, String pw) {
		
		//0. User정보를 가져오기
		if(!userMemory.containsKey(userId)) throw new IllegalStateException("존재하지 않는 ID 입니다.");
		User user = userMemory.get(userId);
		
		//1.비밀번호에서 salt를 제거하고
		String userPW = user.getPw();
		
		String salt = userPW.substring(0, 32);
		String unsaltPW = userPW.substring(32);
	
		String inputPW = sha256Util.toHashValue(pw + salt); //입력된 비밀번호 
		
		if(!unsaltPW.equals(inputPW)) throw new IllegalStateException("비밀번호가 일치하지 않습니다.");		
		return user;
	}
	
	public static void main(String [] args) {
		
		
		String id = "yunjae";
		String password = "12345678";
		User user1 = join(id, password);
		
		try{
			User user = Login("yunjae", "12345678");
			System.out.println("로그인 성공!!!");
		}
		catch (Exception e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
		
		try{
			User user = Login("yunjae", "1111");
		}
		catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		try{
			User user = Login("sungju", "12345678");
		}
		catch (Exception e) {
			System.out.println(e.getMessage());
		}
	
	
		
	}

}
