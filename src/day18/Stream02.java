package day18;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Stream02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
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
		// 랜덤수 10개 저장하는 리스트 (1~20)
		List<Integer> list = new ArrayList<Integer>();
		for(int i =0;i<10;i++) {
			list.add((int)(Math.random()*20)+1);
		}
		System.out.println(list);
		
		list.stream().forEach(n-> System.out.print(n+" "));
		System.out.println();
		//중복제거
		list.stream().distinct().forEach(n-> System.out.print(n+" "));
		System.out.println();
		// 증복제거 + 정렬
		list.stream().distinct().sorted().forEach(n-> System.out.print(n+" "));
		
		//메서드 호출 방식
		// :: 클래스명 :: 메서드명 / 객체명 :: 메서드명
		// n -> n.toLowerCase() => String :: toLowerCase
		list.stream().forEach(System.out::println);
		
		// sum()
		// sum(), average()
		// Integer => int => map을 사용하여 기본형 스트림으로 변형
		// mapToInt, mapToDoulbe
		int sum =list.stream().mapToInt(n -> n.intValue()).sum();
		System.out.println(sum);
		
		int sum2= list.stream().mapToInt(Integer::intValue).sum();
		System.out.println(sum2);
		
		// 스트림 객체 생성 : 1회용
		Stream<Integer> stream01 = Stream.of(10, 20 ,30,40,506,708,90);
		int total = stream01.mapToInt(Integer::intValue).sum();
		int sum3 = stream01.mapToInt(Integer::intValue).sum();
		System.out.println(total);
		System.out.println(sum);
		
	}

}
