package day20;

class Bank{
	private int money = 500000;
	
	// 입금 (동기화)
	public synchronized void saveMoney(int money) {
		int m = this.money;

		System.out.println("입금 전 잔액 "+Thread04.myBank.getMoney());
		try {
			Thread.sleep(2000);
			this.money=m+money;
			System.out.println("입금 후 잔액 "+Thread04.myBank.getMoney());
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	// 출금 
	public synchronized void minusMoney(int money) {
		int m = this.money;

		System.out.println("출금 전 잔액 "+Thread04.myBank.getMoney());
		try {
			Thread.sleep(2000);
			this.money=m-money;
			System.out.println("출금 후 잔액 "+Thread04.myBank.getMoney());
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public int getMoney() {
		return money;
	}

	public void setMoney(int money) {
		this.money = money;
	}
}

class Hong extends Thread{
	// 계좌 사용자
	// 입금

	@Override
	public void run() {
		System.out.println("홍길동 > 10000원 입금중");
//		System.out.println("입금 전 잔액 "+Thread04.myBank.getMoney());
		Thread04.myBank.saveMoney(50000);
//		System.out.println("입금 후 잔액 "+Thread04.myBank.getMoney());
		System.out.println("입금 종료");
	}
	
}

class HongWife extends Thread{
	// 계좌 사용자
	// 출금
	@Override
	public void run() {
		System.out.println("길동아내 > 10000원 출금중");
//		
//		System.out.println("출금 전 잔액 "+Thread04.myBank.getMoney());
		Thread04.myBank.minusMoney(100000);
//		System.out.println("출금 후 잔액 "+Thread04.myBank.getMoney());
		System.out.println("입금 종료");
	}
}

public class Thread04 {
	// 계좌의 공유 객체
	public static Bank myBank = new Bank();
	
	
	
	
	
	
	public static void main(String[] args) {
		// 공유영역 (임계영역 : critical section)
		/* 두 개 이상의 스레드가 동시에 접근할 수 있는 구역
		 * 동시에 여러개의 스레드가 하나의 값을 가지려고 하면
		 * 충돌이 발생할 수 있음.
		 * 교착상태(deadlock)
		 * 한 순간에 하나의 스레드만 사용가능 : 세마포어(semaphore)
		 * 세마포어를 얻은 스레드만 접근 가능 / 나머지는 대기상태가 됨.
		 * 
		 * 동기화(순서처리) : synchronized 키워드 사용
		 * 동기화가 필요한 메서드 앞에 키워드로 선언
		 * */
		System.out.println("main -> ");
		System.out.println("잔액 "+Thread04.myBank.getMoney());
		
		Hong h = new Hong();
		HongWife hw = new HongWife();
		
		hw.start();
		h.start();
		
	}

}
