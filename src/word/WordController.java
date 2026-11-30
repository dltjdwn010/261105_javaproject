package word;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;


public class WordController {

	private List<Word> w = new ArrayList<Word>();
	private int cnt = 0;
	// 기본단어 추가
	// 단어 : 뜻 => hello : 안녕
	// 1. 단어 등록 put | 2. 단어 검색 contains | 3. 단어 수정 replace | 4.전체단어 출력 for |5. 단어삭제
	// remove | 6. 종료

	public WordController() {

	}

	public void insertWord(Scanner sc) {
		String name="";
		while(true) {
			
			System.out.println("이름 입력");
			name = sc.next();
			Word w2 = new Word(name);
			if(w.contains(w2)) {
				System.out.println("중복된 이름이 있습니다.");
				name=sc.nextLine();
			}else {
				break;
			}
		}
		sc.nextLine();
		System.out.println("뜻 입력");
		String mean = sc.nextLine();
		
		w.add(new Word(name, mean));
		while (true) {
			System.out.println("뜻 추가? y/n");
			char bc = sc.nextLine().charAt(0);
			if (bc == 'y') {
				System.out.println("뜻 입력");
				mean = sc.nextLine();
				if(w.get(cnt).getMean().contains(mean)) {
					System.out.println("중복된 값입니다.");
					continue;
				}
				w.get(cnt).addMean(mean);
			} else {
				cnt++;
				return;
			}
		}

	}

	public void searchWord(Scanner sc) {
		if(w.size()<=0) {
			System.out.println("등록된 단어가 없습니다.");
			return;
		}
		System.out.println("단어입력");
		String name = sc.next();
		int c=0;
		for (int i = 0; i < w.size(); i++) {
			if (w.get(i).getName().equals(name)) {
				System.out.println("단어 : "+w.get(i).getName() );
				System.out.print("뜻 : ");
				for(int j=0;j<w.get(i).getMean().size();j++) {
					
					System.out.print("["+(j+1)+". "+w.get(i).getMean().get(j)+"] ");
				}
				c++;
			}
		}
		System.out.println();
		if(c==0) {
			System.out.println("검색한 단어가 없습니다.");
		}
		
	}

	public void modifyWord(Scanner sc) {
		if (w.size() <= 0) {
			System.out.println("등록된 단어가 없습니다.");
			return;
		}	
		System.out.println("단어입력");
		String name = sc.next();
		sc.nextLine();
		String mean = "";
		int c=0;
		int index=0;
		for (int i = 0; i < w.size(); i++) {

			if (w.get(i).getName().equals(name)) {
				System.out.println("단어 : "+w.get(i).getName() );
				System.out.print("뜻 : ");
				for(int j=0;j<w.get(i).getMean().size();j++) {
					
					System.out.print("["+(j+1)+". "+w.get(i).getMean().get(j)+"] ");
				}
				System.out.println();
				System.out.println("뜻 추가 y 변경 n 삭제 d");
				char bc = sc.nextLine().charAt(0);
				switch (bc) {
				case 'y':
					System.out.println("뜻 입력");
					mean=sc.nextLine();
					w.get(i).addMean(mean);
					c++;
					break;
				case 'n':
					c++;
					if(w.get(i).getMean().size()<=0) {
						System.out.println("등록된 뜻이 없습니다.");
						
						break;
					}
					System.out.println("변경할 번호 입력");
					index = sc.nextInt();
					sc.nextLine();
					System.out.println("뜻 입력");
					mean=sc.nextLine();
					w.get(i).getMean().set(index - 1, mean);
					break;
				case 'd' : 
					c++;
					if(w.get(i).getMean().size()<=0) {
						System.out.println("등록된 뜻이 없습니다.");
						
						break;
					}
					System.out.println("삭제할 번호 입력");
					index = sc.nextInt();
					w.get(i).getMean().remove(index-1);
					break;
				}

			}
			if(c==0) {
				System.out.println("검색한 단어가 없습니다.");
			}
		}
	}

	public void wordPrint() {
		w.sort(new Comparator<Word>() {

			@Override
			public int compare(Word o1, Word o2) {
				// TODO Auto-generated method stub
				return o1.getName().compareTo(o2.getName());
			}
			
		});
		if (w.size() > 0) {
			for (int i = 0; i < w.size(); i++) {
				System.out.println();
				System.out.println("단어 : " + w.get(i).getName());
				System.out.println("뜻 : ");
				for(int j=0;j<w.get(i).getMean().size();j++) {
					
					System.out.print("["+(j+1)+". "+w.get(i).getMean().get(j)+"] ");
				}
				
			}
		} else {
			System.out.println("등록된 단어가 없습니다.");
		}
		System.out.println();

	}

	public void wordRemove(Scanner sc) {
		if(w.size()<=0) {
			System.out.println("등록된 단어가 없습니다.");
			return;
		}
		System.out.println("단어입력");
		String remove = sc.next();
		int c=0;
		for (int i = 0; i < w.size(); i++) {
			if (w.get(i).getName().equals(remove)) {
				w.remove(i);
				System.out.println("삭제하였습니다.");
				cnt--;
				c++;
			}
		}
		if(c==0) {
			System.out.println("검색한 단어가 없습니다.");
		}
	}

	public void wordExit() throws IOException {
		// 파일 내보내기
		BufferedWriter bw = new BufferedWriter(new FileWriter("Word.txt"));
		bw.write("---단어장--- \n");
		for(int i=0;i<w.size();i++) {
			bw.write("단어 : " + w.get(i).getName()+" \n");
			for(int j=0;j<w.get(i).getMean().size();j++) {
				bw.write("["+(j+1)+". "+w.get(i).getMean().get(j)+"] \n");
			}
			bw.write("\n");
		}
		bw.close();
	}

}
