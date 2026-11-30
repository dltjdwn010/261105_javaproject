package day19;

import java.util.ArrayList;
import java.util.List;

public class EnumCoffeeMain {

	public static void main(String[] args) {
		// 커피 메뉴 (가격) 을 enum 클래스를 완성
		// 주문 클래스 커피에 대한 메뉴, 수량, 가격 => 출력 (Order Class)
		
		
		List<Order> ol = new ArrayList<>();
		
		ol.add(new Order(Coffee.AMERICANO, 4));
		ol.add(new Order(Coffee.CAPPUCCINO, 5));
		ol.add(new Order(Coffee.LATTE, 7));
		ol.add(new Order(Coffee.MOCHA, 10));
		ol.add(new Order(Coffee.AMERICANO, 2));
		ol.stream().forEach(n-> System.out.println(n.getCoffee()+"\n 가격 : "+n.coffee.getGetPrice()+ " 수량 : "+n.getCnt()+" 총합 "+n.sum()));
		
		// 메뉴 추가 =>
		// 총금액 출력
		int sum=
		ol.stream().mapToInt(n->n.sum()).sum();
		System.out.println(sum);
		
	}

}

class Order{
	
	public Coffee coffee;
	public int cnt;
	public int price;
	
	public Order() {}
	public Order(Coffee coffee, int cnt) {
		this.coffee=coffee;
		this.cnt = cnt;
	}
	public int  sum() {
		this.price = coffee.getGetPrice()*cnt;
		return price;
	}
	
	public int total() {
		int total =0;
		total+=price;
		return total;
	}
	public Coffee getCoffee() {
		return coffee;
	}
	public void setCoffee(Coffee coffee) {
		this.coffee = coffee;
	}
	public int getCnt() {
		return cnt;
	}
	public void setCnt(int cnt) {
		this.cnt = cnt;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	@Override
	public String toString() {
		return "Order [coffee=" + coffee + ", cnt=" + cnt + ", price=" + price + "]";
	}
	
}