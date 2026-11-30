package day19;

enum Category{
	// 상품 카테고리 (부가세)
	// 상수 + 부가 정보
	FOOD(0.1),		// 식품 : 10%
	ClOTHING(0.08), // 의류 : 8%
	ELECTRONICS(0.15); // 가전 : 15%

	private final double vatRate;
	
	Category(double vatRate){
		this.vatRate= vatRate;
	}

	public double getVatRate() {
		return vatRate;
	}
	
}

// 상품 클래스 : name, Category, price(원가) + 부가세 = > 가격책정 
class Product{
	private String name;
	private Category category;
	private int price;
	
	public Product(String name, Category category, int price) {
		this.name = name;
		this.category = category;
		this.price = price;
	}
	
	// 부가세 포함 가격 계산 메서드
	public int getPriceWhitVAT() {
		double vat = category.getVatRate()*price;
		return (int)(price +vat);
	}

	@Override
	public String toString() {
		return "Product [name=" + name + ", category=" + category + ", price=" + price + "]";
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}
	
}


public class Enum02 {

	public static void main(String[] args) {
		// 물건 객체를 생성하고, 물건의 정보를 출력
		Product p = new Product("초밥", Category.FOOD, 17000);
		System.out.println(p.getCategory());
		
		System.out.println(p.getPriceWhitVAT());
		
		Product p1 = new Product("패딩", Category.ClOTHING, 89000);
		System.out.println(p1);
		System.out.println(p1.getPriceWhitVAT());
		
		Product p2 = new Product("노트북", Category.ELECTRONICS, 1890000);
		System.out.println(p2);
		System.out.println(p2.getPriceWhitVAT());
	}

}
