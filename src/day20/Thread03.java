package day20;

public class Thread03 {

	public static void main(String[] args) throws InterruptedException {
		// 1~50, 51~100 합ㅇ르 구하는 두개의 스레드 생성
		// thread-0 -> 1~50 출력 후 합계 -> 1초
		// thread-1 -> 51~100 출력 후 합계 -> 1초
		// thread-0 -> 1~50 출력 후 합계 -> 1초
		System.out.println("main () ->"+System.currentTimeMillis());
		SumThread st = new SumThread(1, 50);
		st.start();
		st.join();
		System.out.println("Thread 1->"+st.getTotal());
		
		Thread.sleep(1000);
		SumThread st1 = new SumThread(51, 100);
		st1.start();
		st1.join();
		Thread.sleep(1000);
		System.out.println("Thread 2->"+st1.getTotal());
		System.out.println("Thread total->"+(st.getTotal()+st1.getTotal()));
		System.out.println("main end ->"+ System.currentTimeMillis());
	}

}
class SumThread extends Thread{
	private int start;
	private int end;
	private int total;
	
	public SumThread(int start, int end) {
		this.start=start;
		this.end=end;
	}
	@Override
	public String toString() {
		return "SumThread [start=" + start + ", end=" + end + ", total=" + total + "]";
	}
	public int getStart() {
		return start;
	}
	public void setStart(int start) {
		this.start = start;
	}
	public int getEnd() {
		return end;
	}
	public void setEnd(int end) {
		this.end = end;
	}
	public int getTotal() {
		return total;
	}
	public void setTotal(int total) {
		this.total = total;
	}
	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i=start;i<=end;i++) {
			System.out.println(i+". thread > "+getName());
			total+=i;
		}
	}
	
}
