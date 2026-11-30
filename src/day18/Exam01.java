package day18;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Exam01 {

	public static void main(String[] args) {
		// 여행비용 구하기
		// Customer 클래스 생성
		// 이름, 나이, 비용
		/* 
		 * 여행비용은 15세 이상 100만원, 15세 미만은 80만원 !
		 * 5명 가족이 패키지 여행을 떠난다고 가정했을 경우(15세 미만 최소 1명 필수)!
		 * 1. 비용을 계산 => 총 여행 비용 => 출력 !
		 * 2. 고객 명단 (이름, 나이 , 비용) => 이름순 정렬 comparator
		 * 3. 20살 이상 성인 명단 출력 => 나이순 정렬 comparator
		 * 
		 * Ex)
		 * 이름 : 김철수, 나이 : 40세, 비용 : 100만원
		 * 이름 : 박하선, 나이 : 35세, 비용: 100만원
		 * 이름 : 십삼세, 나이 : 13세, 비용 : 80만원
		 * 이름 : 십칠세, 나이 : 17세, 비용 : 100만원
		 * 이름 : 공구세, 나이 : 9세, 비용 : 80만원
		 * 
		 * 총 여행 경비 : sum()
		 * */
		System.out.println("가족명단 : ");
		List<Customer> tour  =new ArrayList<>();
		tour.add(new Customer("김철수",40));
		tour.add(new Customer("박봉선",35));
		tour.add(new Customer("김십구",13));
		tour.add(new Customer("김십삼",17));
		tour.add(new Customer("김공구",9));
		
//
		for(int i=0;i<tour.size();i++) {
			tour.get(i).setPrice(tour.get(i).getAge()>=15 ? 100:80);
		}
		tour.stream().forEach(n-> System.out.println(n.getName()+" : "+n.getAge()+"세 "+n.getPrice()+"만원"));
			System.out.println("++++++++++++++++++++++++++++++++");
		// 1. 고객 명단 (이름, 나이 , 비용) => 이름순 정렬 comparator
		tour.stream().sorted(new Comparator<Customer>() {

			@Override
			public int compare(Customer o1, Customer o2) {
				// TODO Auto-generated method stub
				return o1.getName().compareTo(o2.getName());
			}
		}).forEach(n-> System.out.println(n.getName()+" : "+n.getAge()+"세 "+n.getPrice()+"만원"));
		int sum = tour.stream().mapToInt(n-> n.getPrice()).sum();
		
		// 2. 비용을 계산 => 총 여행 비용 => 출력 !
		System.out.println("총합 : "+sum+"만원");
		
//		3. 20살 이상 성인 명단 출력 => 나이순 정렬 comparator
		tour.stream().filter(n->n.getAge()>=20).sorted(new Comparator<Customer>() {

			@Override
			public int compare(Customer o1, Customer o2) {
				// TODO Auto-generated method stub
				return o1.getAge()- o2.getAge();
			}
		}).forEach(n-> System.out.println(n.getName()+" : "+n.getAge()+"세 "+n.getPrice()+"만원"));
		
	}

}

class Customer implements Comparable<Customer>{
	private String name;
	private int age;
	private int price;
	
	public Customer() {}
	public Customer(String name, int age) {
		this.name=name;
		this.age=age;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	@Override
	public String toString() {
		return "Customer [name=" + name + ", age=" + age + ", price=" + price + "]";
	}
	@Override
	public int compareTo(Customer o) {
		// this가 먼저 들어오면 출력
		return 0;
	}
	
}