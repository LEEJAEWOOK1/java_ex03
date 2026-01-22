package ex01;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
/*
 set은 데이터 중복을 허용하지 않는다. 순서 유지 안함
 index가 없음 -> 데이터를 하나씩 꺼내려면 iterator 사용
*/
public class TestClass01 {
	public static void main(String[] args) {
		HashSet<String> set = new HashSet<String>();
		set.add("안녕");
		set.add("라면");
		set.add("김밥");
		set.add("안녕");
		System.out.println(set);
		
		ArrayList<String> arr = new ArrayList<String>();
		arr.add("안녕");
		arr.add("라면");
		arr.add("김밥");
		arr.add("안녕");
		System.out.println(arr);
		
		set.remove("안녕");
		System.out.println(set);
		
		Iterator<String> it = arr.iterator(); //bof(첫 데이터 앞 위치(가상)) 데이터들..... eof(마지막 데이터 뒤 위치(가상))
		while (it.hasNext()) {
			System.out.println(it.next());
		}
		/*
		System.out.println(it.hasNext()); // it가 bof를 가리키고 있는데 그 다음 위치에 데이터가 있냐
		System.out.println(it.next()); //it을 다음 위치로 이동 후 그 위치에 값 출력
		System.out.println(it.hasNext());
		
		System.out.println(it.next());
		System.out.println(it.hasNext());
		
		System.out.println(it.next());
		System.out.println(it.hasNext());
		
		System.out.println(it.next());
		System.out.println(it.hasNext());
		//System.out.println(it.next());
		*/
		
		Iterator<String> setIt = set.iterator();
		for( ; setIt.hasNext() ; ) {
			String s = setIt.next();
			System.out.println(s);
		}
	}
}
