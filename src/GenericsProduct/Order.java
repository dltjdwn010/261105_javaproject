package GenericsProduct;

public class Order<K,V extends Number> extends Product<K, V>{
	
	private int count;
	private int total;
	
	public Order() {}
	public Order(K menu, V price, int count) {
		super(menu, price);
		this.count = count;
		total();
	}
	
	public Order(Product<K, V>p, int count) {
		super(p.getMenu(),p.getPrice());
		this.count = count;
		total();
	}
	
	public void total() {
		this.total= super.getPrice().intValue()*this.count;
	}
	
	 // 출력 print()
	public int getCount() {
		return count;
	}
	public void setCount(int count) {
		this.count = count;
		total();
	}
	public int getTotal() {
		return total;
	}
	public void setTotal(int total) {
		this.total = total;
	}
	@Override
	public String toString() {
		return "Order [count=" + count + ", total=" + total + "]";
	}
		
}
