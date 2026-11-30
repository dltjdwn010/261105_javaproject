package word;

import java.util.Scanner;

public class WordMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		WordController wd = new WordController();
		
	

		while(true) {
			try {
			System.out.println("| 1. 단어 등록 \t 2. 단어 검색 \t 3. 단어 수정   |");
			System.out.println("| 4. 전체단어 출력 \t 5. 단어삭제 \t 6. 파일로 내보내기 \t7. 종료 |");
			int choice=sc.nextInt();
				
			
			switch(choice) {
			case 1 : wd.insertWord(sc); break;
			case 2 : wd.searchWord(sc); break;
			case 3 : wd.modifyWord(sc); break;
			case 4 : wd.wordPrint(); break; 
			case 5 : wd.wordRemove(sc); break;
			case 6 : wd.wordExit();break;
			case 7 : 
				System.out.println("종료");
				break;
				default : System.out.println("잘못 입력하셨습니다. 다시 입력해주세요");
			}
			if(choice==7) {
				break;
			}
			
			} catch (Exception e) {
				// TODO: handle exception
//			e.printStackTrace();
				System.out.println("ERROR! 숫자로 입력해주세요");
				sc.nextLine();
			}	
				}
			
		sc.close();
	}

}
