package bank;

//import java.io.BufferedWriter;
//import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AccountController {
	List<Customer> list = new ArrayList<Customer>();
	int wcnt = 3;
	int scnt = 3;

	public void addList() {
		list.add(new Customer("우리은행", "홍길동", 1001, 100000));
		list.add(new Customer("우리은행", "김미선", 1002, 200000));
		list.add(new Customer("우리은행", "이순신", 1003, 300000));
		list.add(new Customer("신한은행", "홍길동", 2001, 50000));
		list.add(new Customer("신한은행", "김미선", 2002, 100000));
		list.add(new Customer("신한은행", "짱구", 2003, 6000));
	}

	public void insertAccount(Scanner sc) throws IOException {

		// 계좌생성 은행, 이름, 계좌, 잔고
		Bank b = new Bank();
		b.bank(sc);
		int a = 0;
		System.out.println("성함");
		String name = sc.next();
		if (b.getBank().equals("우리은행")) {
			wcnt++;
			a = 1000;
			list.add(new Customer(b.getBank(), name, a + wcnt));
		}
		if (b.getBank().equals("신한은행")) {
			scnt++;
			a = 2000;
			list.add(new Customer(b.getBank(), name, a + scnt));
		}
//		System.out.println("성함");
//		String name= sc.next();
//		list.add(new Customer(b.getBank(),name,a+wcnt));
//		BufferedWriter bw = new BufferedWriter(new FileWriter(name+".txt"));
//		bw.write(null);
	}

	public void inputMoney(Scanner sc) {
		// 입금
		System.out.println("입금할 계좌입력");
		int a = sc.nextInt();
		System.out.println("금액");
		int m = sc.nextInt();
		for (Customer tmp : list) {
			if (a == tmp.getAccount()) {
				System.out.println(tmp.getMoney());
				tmp.setMoney(tmp.getMoney() + m);
				System.out.println(tmp.getMoney());
			}
		}
	}

	public void outputMoney(Scanner sc) {
		// 출금
		System.out.println("출금할 계좌입력");
		int a = sc.nextInt();
		System.out.println("금액");
		int m = sc.nextInt();
		for (Customer tmp : list) {
			if (a == tmp.getAccount()) {
				if (m > tmp.getMoney()) {
					System.out.println("출금할 금액이 잔액보다 많습니다.");
					return;
				}
				System.out.println(tmp.getMoney());
				tmp.setMoney(tmp.getMoney() - m);
				System.out.println(tmp.getMoney());
			}
		}
	}

	public void transfermoney(Scanner sc) {
		// 송금
		System.out.println("보낼 계좌 입력");
		int a = sc.nextInt();
		for (Customer tmp : list) {
			if (a == tmp.getAccount()) {
				System.out.println("받을 계좌 입력");
				int b = sc.nextInt();
				for (Customer t : list) {
					if (b == t.getAccount()) {
						System.out.println("보낼 금액 입력");
						int m = sc.nextInt();
						if (m > tmp.getMoney()) {
							System.out.println("출금할 금액이 잔액보다 많습니다.");
							return;
						}
						tmp.setMoney(tmp.getMoney() - m);
						t.setMoney(t.getMoney() + m);
					}
				}
			}
		}
	}

	public void accountInfo(Scanner sc) {
		// 계좌확인
		System.out.println("이름");
		String name = sc.next();
		for (Customer tmp : list) {
			if (tmp.getName().equals(name)) {
				System.out.println(tmp);
			}

		}
	}

}
