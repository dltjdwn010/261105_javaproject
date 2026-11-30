package day19;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class File03 {

	public static void main(String[] args) {
		// 파일열기
		/* 보조 스트림 사용 BufferedReader (FileReader)
		 * 라인 단위로 읽기 가능
		 * 더이상 읽을 라인이 없으면(null) => 그만 읽기
		 * 보조 스트림은 읽고 쓰는 기능이 없이 기반 스트림을 매개변수로 포함해야 함.
		 * */
		
		try {
			BufferedReader br = new BufferedReader(new FileReader("test.txt"));
			
			while(true) {
				String line = br.readLine();
				if(line==null) {
					break;
				}
				System.out.println(line);
			}
			
			br.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
