package ex01;

public class TestClass03 {
	public static void main(String[] args) {
		String str1;
		String str2 = new String();
		String str3 = "test Abb";
		String str4 = new String("test");
		System.out.println(str3.toLowerCase()); //모든 문자를 소문자로
		System.out.println(str3.toUpperCase()); //모든 문자를 대문자로
		
		str3 = "Java";
		if(str3.toLowerCase().equals("java")) {
			System.out.println("JAVA 선택");
		}
		
		str3 = "	test	";
		System.out.println(str3);
		System.out.println(str3.equals("test"));
		System.out.println(str3.trim()); //공백 지우기
		System.out.println(str3.trim().equals("test"));
		
		String addr = "051234 서울시 노원구 동일로";
		String[] s = addr.split(" "); // 공백(다른 구분문자도 가능)을 기준으로 해당하는 문자열을 잘라줘라(배열형식으로 만듬)
		for(String ss : s) {
			System.out.println(ss);
		}
		addr = addr.replace(" ", "/"); //현재 구분문자를 다른 구분문자로 바꿔줘라
		System.out.println(addr);
	}
}
