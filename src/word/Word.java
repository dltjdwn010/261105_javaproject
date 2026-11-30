package word;

import java.util.ArrayList;
//import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Word {
	// 하나의 단어에 뜻이 여러개 저장될 수 있도록 설계
	// 뜻에 띄어쓰기를 포함할수 있게 설계 nextLine();
	private String name;
	private List<String> mean = new ArrayList<String>();
	
	public Word(String name, String me) {
		this.name=name;
		mean.add(me);
	}
	public Word(String name) {
		this.name=name;
	}
	public void addMean(String me) {
		this.mean.add(me);
	}
	
	public Word() {}
	
	//-----------------------
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	
	public List<String> getMean() {
		return mean;
	}
	public void setMean(List<String> mean) {
		this.mean = mean;
	}
	@Override
	public int hashCode() {
		return Objects.hash(name);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Word other = (Word) obj;
		return Objects.equals(name, other.name);
	}
}
