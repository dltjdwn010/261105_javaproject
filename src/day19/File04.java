package day19;

import java.io.File;

public class File04 {

	public static void main(String[] args) {
		// File 객체 : 경로+파일명+확장자+내용
		// D:\\AIWeb_261102_lsj\\java_workspace\\java_project
		// 파일 구분자 : 운영체제마다 /, \, \\ (윈도우, 맥, 리눅스 unix 다 다름)
		// File.separator : 파일 구분자 자동 생성 메서드
		File file = new File("D:\\AIWeb_261102_lsj\\java_workspace\\java_project");
		
		File file2 = new File(file, File.separator+"\\java_project\\filetest.txt");
		
		System.out.println(file2.getName()); // 파일명.확장자
		System.out.println(file2.getPath()); // 경로 + 파일명.확장자
		System.out.println(file2.getParent()); // 경로

	}

}
