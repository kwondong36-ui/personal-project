package dto;

public class CommunityDto {

	int num;
	String category, title, content, reg_id, reg_name, reg_date;
	int hit;
	
	
	public CommunityDto(int num, String category, String title, String content, String reg_id, String reg_name,
			String reg_date, int hit) {
		super();
		this.num = num;
		this.category = category;
		this.title = title;
		this.content = content;
		this.reg_id = reg_id;
		this.reg_name = reg_name;
		this.reg_date = reg_date;
		this.hit = hit;
	}


	public int getNum() {
		return num;
	}


	public String getCategory() {
		return category;
	}


	public String getTitle() {
		return title;
	}


	public String getContent() {
		return content;
	}


	public String getReg_id() {
		return reg_id;
	}


	public String getReg_name() {
		return reg_name;
	}


	public String getReg_date() {
		return reg_date;
	}


	public int getHit() {
		return hit;
	}
	
	
	
	
}
