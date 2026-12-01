package bank;
//0 " "	  "="  " "  "좌"+2 " " "고" +2  "원"
import java.io.IOException;
import java.util.Scanner;

public class BankMain {

	public static void main(String[] args) throws IOException {
		Scanner sc = new Scanner(System.in);
		AccountController ac= new AccountController();
		ac.addList();
		// 계좌 생성, 입금, 출금, 송금, 계좌확인
			
			while(true) {
				try {
				int choice=0;
				System.out.println("1.계좌 생성 | 2. 입금 | 3. 출금 | 4. 송금 | 5. 계좌확인 | 6. 종료");
				choice =sc.nextInt();
				switch(choice) {
				case 1 : ac.insertAccount(sc);
				break;
				case 2 : ac.inputMoney(sc);
				break;
				case 3 : ac.outputMoney(sc);
				break;
				case 4 : ac.transfermoney(sc);
				break;
				case 5 : ac.accountInfo(sc);
				break;
				case 6 : break;
				default : System.out.println("잘못 선택하셨습니다.");
				break;
				}
				if(choice==6) {
					break;
				}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			System.out.println("what?!");
			sc.nextLine();
		}
			}
		
		
		
		
		sc.close();
	}

}
