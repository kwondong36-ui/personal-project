package dto;

public class WordDto {

	int no;
	String word, meaning, reading, example,jlpt_level;
	
	
	public WordDto(int no, String word, String meaning, String reading, String example, String jlpt_level) {
		super();
		this.no = no;
		this.word = word;
		this.meaning = meaning;
		this.reading = reading;
		this.example = example;
		this.jlpt_level = jlpt_level;
	}


	public int getNo() {
		return no;
	}


	public String getWord() {
		return word;
	}


	public String getMeaning() {
		return meaning;
	}


	public String getReading() {
		return reading;
	}


	public String getExample() {
		return example;
	}


	public String getJlpt_level() {
		return jlpt_level;
	}
	
	
	
}
