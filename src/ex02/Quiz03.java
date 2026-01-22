package ex02;

import java.util.Scanner;

class Cal{
	// 1번 문제
	public int[] inputNum1() {
		Scanner input = new Scanner(System.in);
		int num1,num2;
		System.out.print("첫번째 값 입력 : ");
		num1 = input.nextInt();
		System.out.print("두번째 값 입력 : ");
		num2 = input.nextInt();
		
		return new int[] {num1, num2};
	}
	public int bigNum(int num1, int num2) {
		int result;
		if(num1 > num2) {
			result = num1;
		}else {
			result = num2;
		}
		return result;
	}
	public void print(int num1, int num2, int result) {
		System.out.println(num1+"과"+num2+"중 큰수 : "+result);
	}
	
	//2번 문제
	public int inputNum2() {
		Scanner input = new Scanner(System.in);
		int num1;
		System.out.print("수 입력 : ");
		num1 = input.nextInt();
		return num1;
	}
	public int test(int num1) {
		int result = num1 % 2;
		return result;
	}
	public void print2(int result, int num1) {
		if(result == 0)  System.out.println(num1+"은 '짝' 수 입니다 : ");
		else  System.out.println(num1+"은 '홀' 수 입니다 : ");
	}
	
}
public class Quiz03 {
	public static void main(String[] args) {
		Cal cal = new Cal();
		//1번 문제( 두 수 중 큰 수 )
		System.out.println("=== 1번문제 ===");
		int[] num = cal.inputNum1();
		int max = cal.bigNum(num[0],num[1]);
		cal.print(num[0], num[1], max);
		
		//2번 문제( 홀 짝 )
		System.out.println("=== 2번문제 ===");
		int num1 = cal.inputNum2();
		int s = cal.test(num1);
		//cal.print2(result, num1);
		
		int result;
		result = num1 % 2;

		if(result == 0)  System.out.println(num1+"은 '짝' 수 입니다 : ");
		else  System.out.println(num1+"은 '홀' 수 입니다 : ");
	}
}
