package temp;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class PasswordUtil {
	
	//유저DB
	static Map<String, User> userMemory = new HashMap<>();
	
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
	
	public static String mySHA256(String pw) {
		//TODO: sha256을 구현하기
		return "hashedPassword";
	}
	
	public static String passwordGenerator(String pw, String salt) {
		String hashedPW = mySHA256(pw + salt); //password + salt를 hash 통과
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
		String unsaltPW =user.getPw().substring(32);
		String inputPW = mySHA256(pw); //입력된 비밀번호 
		
		if(!unsaltPW.equals(inputPW)) throw new IllegalStateException("비밀번호가 일치하지 않습니다.");		
		return user;
	}
	
	public static void main(String [] args) {
		
		for(int i = 0 ; i < 10 ; i ++ ) {
			String salt = saltGenerator();
			System.out.println("salt = " + salt);
		}
		
	}

}
