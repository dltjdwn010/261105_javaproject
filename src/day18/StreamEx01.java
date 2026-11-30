package day18;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


public class StreamEx01  {

	public static void main(String[] args) {
		// class 생성 Student(이름, 점수)
		
		// List<Student> list
		// 10명의 학생을 추가
		List<Student> s = new ArrayList<>();
		
		s.add(new Student("김봉남",(int)(Math.random()*101)));
		s.add(new Student("백일",(int)(Math.random()*101)));
		s.add(new Student("홍길동",(int)(Math.random()*101)));
		s.add(new Student("공하나",(int)(Math.random()*101)));
		s.add(new Student("김영이",(int)(Math.random()*101)));
		s.add(new Student("이현우",(int)(Math.random()*101)));
		s.add(new Student("최일영",(int)(Math.random()*101)));
		s.add(new Student("박한수",(int)(Math.random()*101)));
		s.add(new Student("구공일",(int)(Math.random()*101)));
		s.add(new Student("차웅",(int)(Math.random()*101)));

		
		// stream 구성해서 출력 => forEach()
		System.out.println("stream 구성해서 출력");
		s.stream().forEach(n-> System.out.println(n.getName()+" : "+n.getScore()+"점"));
		// 모든 학생의 점수의 합계 sum()
		int sum = s.stream().mapToInt(n->n.getScore()).sum();
		System.out.println("모든 학생의 점수의 합계 : "+sum);
		// 모든 학생의 인원수 count()
		int cnt= (int)(s.stream().count());
		System.out.println("===================");
		System.out.println("모든 학생의 인원수"+cnt);
		System.out.println("===================");
		// 점수가 80점 이상인 학생의 인원수 filter(n>=80).count()
		int c = (int)(s.stream().filter(n->n.getScore()>=80).count());
		System.out.println("점수가 80점 이상인 학생의 인원수 : "+c);
		System.out.println("===================");
		s.stream().filter(n->n.getScore()>=80).forEach(n-> System.out.println(n.getName()+" : "+n.getScore()+"점"));
		System.out.println("==============");
		// 이름순으로 정렬하여 출력 comprator
		System.out.println("이름순으로 정렬하여 출력");
		s.stream().sorted(new Comparator<Student>() {

			@Override
			public int compare(Student o1, Student o2) {
				// TODO Auto-generated method stub
				return o1.getName().compareTo(o2.getName());
			}
		}).forEach(n-> System.out.println(n.getName()+" : "+n.getScore()+"점"));
		
		// 클래스에서 직접 구현 implement => Comparable()
		s.stream().sorted().forEach(n-> System.out.println(n.getName()+" : "+n.getScore()+"점"));
	}

}


class Student{
	private String name;
	private int score;
	
	public Student(String name, int score) {
		this.name=name;
		this.score=score;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getScore() {
		return score;
	}
	public void setScore(int score) {
		this.score = score;
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", score=" + score + "]";
	}
	
}