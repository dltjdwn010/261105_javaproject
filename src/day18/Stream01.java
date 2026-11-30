package day18;

import java.util.ArrayList;
import java.util.Arrays;

import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Stream01 {

	public static void main(String[] args) {
		// Stream : 자료를 복사하여 생성
		/* 1회용, 쓰고나면 소모됨. (재사용 불가)
		 * - 스트림용 연산을 수행
		 * - 연산을 수행하고 나면 스트림을 소모함.
		 * - 스트림은 복사본이기 때문에 기존 자료를 변경하는 구문은 불가능
		 * - 메서드 체이닝 방식 사용
		 * - 스트림만의 연산을 가지고 있음
		 * 
		 * 중간연산/최종연산
		 * - 최종연산 (마지막에 한번만)
		 * - forEach() : 리스트를 순화하여 요소의 값을 얻어내는 역할
		 * - sum(), average(), max(), min(), count()
		 *   : 합계, 평균, 최대, 최소, 갯수를 리턴
		 *  
		 * - collect() : 스트림 내부에 남은 요소를 수집하여 원하는 collection 형태로 변환
		 * - toList() : 리스트로 리턴
		 * - toArray() : 배열로 리턴
		 * - findFirst() : 조건에 일치하는 요소중 첫번째 요소를 리턴
		 * - findAny() : 조건에 일치하는 요소중에 가장 먼저 탐색되는 요소를 리턴
		 * - anyMatch() : 조건에 일치하는 요소가 하나라도 있다면 true 리턴
		 * - allMatch() : 모든 요소가 조건에 일치하면 true 리턴
		 * - noneMatch() : 조건에 일치하는 요소가 없다면 true 리턴
		 * ... 
		 * 
		 * - 중간연산 (여러번 중복 사용가능)
		 * - filter() : 조건에 맞는 결과를 필터링
		 * - distinct() : 중복되는 값을 제거
		 * - map() : 요소를 원하는 값으로 변환 => 형변환
		 * - sorted() : 정렬 
		 * - peek() : 작업 실행
		 * - skip() : 스트림의 일부를 건너뜀
		 * - limit() : 스트림의 일부를 잘라냄
		 * ...
		 * 
		 * */
		int arr[] = {1,2,3,4,5,6,77,8,9};
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum+=arr[i];
		}
		System.out.println(sum);
		
		System.out.println("==스트림 구성 방식==");
		// 배열을 스트림으로 구성
		int s= Arrays.stream(arr).sum();
		System.out.println(s);
		
		// 한번 구성된 스트림은 소모되기 때문에 굳이 변수로 저장안함.
		IntStream in = Arrays.stream(arr);
		
		long count = in.count(); // 소모됨
		System.out.println(count);
//		int s1= in.sum(); // 사용불가
//		System.out.println(s1);
		
		OptionalDouble od= Arrays.stream(arr).average();
		System.out.println(od.getAsDouble());
		
		//filter 5 이상인 값만 합계
		int s2=Arrays.stream(arr).filter(n -> n>=5).sum();
		System.out.println(s2);
		List<Integer> list = new ArrayList<Integer>();
		list=Arrays.stream(arr).filter(n-> n>5).boxed().collect(Collectors.toList()) ;
		System.out.println(list);
		
		// intStream 5 이상인 값만 배열로 리턴
		int[] arr2=Arrays.stream(arr).filter(n->n>=5).distinct().toArray();
		 System.out.println(Arrays.toString(arr2));
	
		 // anuMatch()
		 boolean an = Arrays.stream(arr).anyMatch(n-> n==7);
		 System.out.println(an);
		 
		 // findFirst()
		 OptionalInt op= Arrays.stream(arr).filter(n-> n>=5).findFirst();
		 System.out.println(op.getAsInt());
		 
	}
	

}
