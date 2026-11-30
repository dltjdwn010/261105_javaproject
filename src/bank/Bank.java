package bank;

import java.util.Scanner;

public class Bank {
	
 private String bank;
 
 public String getBank() {
	return bank;
}

 public void setBank(String bank) {
	this.bank = bank;
 }

 public void bank(Scanner sc) {
	 System.out.println("계좌를 만들 은행 입력 1. 우리은행, 2. 신한은행");
	 int a= sc.nextInt();
	 switch(a){
	 case 1 : this.bank="우리은행"; break;
	 case 2 : this.bank="신한은행"; break;
	 default : 
		 System.out.println("없는 은행입니다.");
		 break;
	 }
 }
}
