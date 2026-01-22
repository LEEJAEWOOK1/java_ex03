package ex02;

import java.util.ArrayList;

public class MainClass04 {
	public static void main(String[] args) {
		TestClass04 t01 = new TestClass04();
		
		int num = 10;
		int result = t01.sumFunc1(num);
		t01.sumFunc(num); //메서드와 자료형 맞춰야 함
		
		System.out.println("1~10 합 : " + result);
		
		ArrayList<String> arr = new ArrayList<String>();
		boolean bool = arr.add("문자열");
		System.out.println(bool + "참이면 저장 성공");
		
		String[] n = t01.test();
		System.out.println("n : "+n);
		String n1 = t01.test01();
		System.out.println("n1 : "+n1);
		double n2 = t01.test02();
		System.out.println("n2 : "+n2);
		int[] n3 = t01.test03();
		System.out.println("n3 : "+n3);
		ArrayList n4 = t01.test04();
		System.out.println("n4 : "+n4);
	} 
}
