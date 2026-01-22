package ex02;

public class MainClass01 {
	public static void main(String[] args) {
		System.out.println("main 실행");
		int num;
		TestClass01 t01 = new TestClass01(); //class로 만든 변수(틀을 만든다)는 new로 공간 만듬(객체화)
		t01.name="aaa"; //.을 이용해서 그 클래스에 저장된 기능을 가져올 수 있다.(그 공간에 접근)
		t01.age=20;
		System.out.println(t01.name);
	}
}
