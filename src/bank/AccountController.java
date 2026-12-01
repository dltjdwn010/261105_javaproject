package bank;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AccountController {
	private List<Customer> list = new ArrayList<Customer>();

	private int wcnt = 3;
	private int scnt = 3;
	 

	public void addList() throws IOException {
		list.add(new Customer("우리은행", "홍길동", 1001, 100000));
		list.add(new Customer("우리은행", "김미선", 1002, 200000));
		list.add(new Customer("우리은행", "이순신", 1003, 300000));
		list.add(new Customer("신한은행", "홍길동", 2001, 50000));
		list.add(new Customer("신한은행", "김미선", 2002, 100000));
		list.add(new Customer("신한은행", "짱구", 2003, 6000));
		BufferedWriter bw = new BufferedWriter(new FileWriter("Account.txt"));
		
		
		for(int i=0; i<list.size();i++) {
			bw.write(list.get(i)+"\n");
			
		}
		bw.close();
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
			wordExport2(b.getBank()," "+name, "계좌 : "+(a + wcnt), "잔고 : "+a+"원");
		}
		if (b.getBank().equals("신한은행")) {
			scnt++;
			a = 2000;
			list.add(new Customer(b.getBank(), name, a + scnt));
			wordExport2(b.getBank()," "+name, "계좌 : "+(a + scnt), "잔고 : "+a+"원");
		}
//		System.out.println("성함");
//		String name= sc.next();
//		list.add(new Customer(b.getBank(),name,a+wcnt));

	}

	public void inputMoney(Scanner sc) throws IOException {
		// 입금
		String b="";
		String c= "";
		System.out.println("입금할 계좌입력");
		int a = sc.nextInt();
		System.out.println("금액");
		int m = sc.nextInt();
		for (Customer tmp : list) {
			if (a == tmp.getAccount()) {
				System.out.print(tmp.getMoney());
				tmp.setMoney(tmp.getMoney() + m);
				System.out.println("+"+m+"="+tmp.getMoney());
				b= a+" 입금 "+m+"원";
				c="잔액 "+tmp.getMoney();
				wordExport2(tmp.getBank()+" ",tmp.getName(), b, c);
				wordExport(tmp.getBank()+" ",tmp.getName(), b, c);
			}
		}
	}

	public void outputMoney(Scanner sc) throws IOException {
		// 출금
		String b="";
		String c= "";
		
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
				System.out.print(tmp.getMoney());
				
				tmp.setMoney(tmp.getMoney() - m);
				System.out.println("-"+m+"="+tmp.getMoney());
				b= a+" 출금 "+m+"원";
				c="잔액 "+tmp.getMoney();
				wordExport2(tmp.getBank()+" ",tmp.getName(), b, c);
				wordExport(tmp.getBank()+" ",tmp.getName(), b, c);
				
			}
		}
		
	}

	public void transfermoney(Scanner sc) throws IOException {
		// 송금 
		/* 이름 입력, 계좌 입력, 송금할 계좌 입력, 금액 입력
		 * 리스트에 이름, 계좌가 일치하는지 확인 후 송금
		 * */
		String d="";
		String c= "";
		String e="";
		String f="";
		System.out.println("이름 입력");
		String name= sc.next();
		System.out.println("계좌 입력");
		int a = sc.nextInt();
		for (Customer tmp : list) {
			if (tmp.getName().equals(name) &&a == tmp.getAccount()) {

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
						d= a+" "+t.getName()+" 송금 "+m+"원";
						e= b+" "+tmp.getName()+" 입금 "+m+"원";
						
						c="잔액 "+tmp.getMoney();
						f="잔액 "+t.getMoney();
						
						wordExport2(tmp.getBank()+" ",tmp.getName(), d, c);
						wordExport(tmp.getBank()+" ",tmp.getName(), d, c);
						wordExport(t.getBank()+" ", t.getName(), e, f);

					}
				}
			}
		}
	}

	public void accountInfo(Scanner sc) throws IOException {
		// 계좌확인
//		wordImport();
		System.out.println("이름");
		String name = sc.next();
		
		for (Customer tmp : list) {
			if (tmp.getName().equals(name)) {
				System.out.println(tmp);

				wordExport2(tmp.getBank()," "+tmp.getName(), "계좌 : "+tmp.getAccount(), "잔고 : "+tmp.getMoney()+"원");
			}

		}
	}

	public void wordImport() throws IOException {
		BufferedReader br = new BufferedReader(new FileReader("Account.txt"));
		List<String[]>list2=new ArrayList<>();
		while(true) {
			String line = br.readLine();

			if(line==null||line.length()==1) {
				break;
			}
			String bank = line.substring(0,line.indexOf(" ")).trim();

			String name = line.substring(line.indexOf("=")+2, line.indexOf("계")).trim();

			String account = line.substring(line.indexOf("좌 =")+4, line.indexOf("잔")).trim();

			String money = line.substring(line.lastIndexOf("=")+2).trim();

			list2.add(new String[] {bank,name,account,money});
		}

		br.close();
	}
	
	public void wordExport(String bank, String name,String d, String c) throws IOException {
		// 이름으로 개별 저장이 좋을까? 한 파일에 전부 다 적는게 좋을까?
		// 파일에 저장 할 내용
		// 이름순 정렬 스트림? 은행별 정렬 스트림?
		/* 이름, 계좌
		 * 거래내역
		 * */
		BufferedWriter bw = new BufferedWriter(new FileWriter("D:\\AIWeb_261102_lsj\\java_workspace\\java_project"+name+"Account.txt",true));
		bw.write(bank);
		bw.write(name+"\n");
		bw.write(d+" ");
		bw.write(c+"\n");
		bw.close();
		
//		for(int i=0; i<list.size();i++) {
//			bw.write(list.get(i)+"\n");
//			
//		}
		
		bw.close();
	}
	public void wordExport2(String bank, String name,String d, String c) throws IOException {
		BufferedWriter bw = new BufferedWriter(new FileWriter("Account.txt",true));
		bw.write(bank);
		bw.write(name+"\n");
		bw.write(d+" ");
		bw.write(c+"\n");
		bw.close();
	}
// fille.exists(); 파일 존재 여부 T/F
}
