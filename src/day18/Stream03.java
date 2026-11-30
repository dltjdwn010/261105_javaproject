package day18;

import java.util.Arrays;

public class Stream03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {5,7,4,8,9,6,5,2,1,4,5,6,3,8,7,9};
		// 기본출력
		
		Arrays.stream(arr).forEach(n->System.out.print(n+" "));
		System.out.println();
		
		// 스트림으로 구성하여 중복제거하고, 정렬하여, 홀수만 배열로 리턴
		
		int[] arr2=Arrays.stream(arr).sorted().distinct().filter(n->n%2==1).toArray();
		System.out.println(Arrays.toString(arr2));
		
		// 스트림으로 구성하여 중복제거하고, 정렬하여, 짝수만 출력
		Arrays.stream(arr).sorted().distinct().filter(n->n%2==0).forEach(n->System.out.print(n+" "));
																		/*혹은 System.out::print*/	
		

	}

}
