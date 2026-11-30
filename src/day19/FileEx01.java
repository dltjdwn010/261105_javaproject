package day19;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FileEx01 {

	public static void main(String[] args) {
		// writer.txt 를 읽어들여 map 저장
		// 명단 출력 / 합계/ 평균 출력
		// 점수가 80점 이상인 학생 명단 출력 => 인원수 몇명인지 출력
		
		try {
			BufferedReader br = new BufferedReader(new FileReader("writer.txt"));
			Map<String, Integer> m = new HashMap<String, Integer>();
			
			while(true) {
				String line = br.readLine();
				
				if(line==null) {
					break;
				}
				System.out.println(line);
				String[] arr=line.split(",");
				int v = Integer.parseInt(arr[1].trim());
				String k = arr[0];

				
				m.put(k,v);
				
				
				
			}
			int sum=0;
			double avg=0;
			for(String tmp : m.keySet()) {
				System.out.println("이름 : "+tmp+"  | 점수 : "+m.get(tmp));
				sum +=m.get(tmp);
			}
			System.out.println("총합 점수 : "+sum);
			avg=(double)sum/m.size();
			System.out.println("평균 : "+avg);
			System.out.println();
			System.out.println("점수가 80점 이상인 사람");
			int cnt=0;
			FileWriter fw = new FileWriter("80Up.txt");
			for(String tmp : m.keySet()) {
				if(m.get(tmp)>=80) {
					System.out.println(tmp+" 점수 : "+m.get(tmp));		
					fw.write("이름 : "+tmp+"  | 점수 : "+m.get(tmp)+"\n");
					cnt++;
				}

			}
//			entryset
			System.out.println("80점 이상인 인원 : "+cnt);
			Map<String, Integer> map = 
			m.entrySet().stream().filter(n->n.getValue()>=80).collect(Collectors.toMap(k -> k.getKey(), v->v.getValue()));
			System.out.println(map);
			fw.close();
			br.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
