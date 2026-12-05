package dto;

public class KanjiDto {

	int no;
	String kanji, meaning, onyomi, kunyomi, example, jlpt_level;

	public KanjiDto(int no, String kanji, String meaning, String onyomi, String kunyomi, String example,
			String jlpt_level) {
		super();
		this.no = no;
		this.kanji = kanji;
		this.meaning = meaning;
		this.onyomi = onyomi;
		this.kunyomi = kunyomi;
		this.example = example;
		this.jlpt_level = jlpt_level;
	}



	public String getExample() {
		return example;
	}



	public int getNo() {
		return no;
	}



	public String getKanji() {
		return kanji;
	}

	public String getMeaning() {
		return meaning;
	}

	public String getOnyomi() {
		return onyomi;
	}

	public String getKunyomi() {
		return kunyomi;
	}



	public String getJlpt_level() {
		return jlpt_level;
	}
	
	
	
}