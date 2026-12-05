package dto;

public class NoticeDto {

	int no, hit;
	String title, content, reg_id, reg_date;

	// 작성자 이름 (회원 테이블과 조인해서 담는 값)
	String reg_name;



	public NoticeDto(int no, int hit, String title, String content, String reg_id, String reg_date) {
		this.no = no;
		this.hit = hit;
		this.title = title;
		this.content = content;
		this.reg_id = reg_id;
		this.reg_date = reg_date;
	}




	public NoticeDto(int no, String title, String content, String reg_id, String reg_date) {
		super();
		this.no = no;
		this.title = title;
		this.content = content;
		this.reg_id = reg_id;
		this.reg_date = reg_date;
	}








	public int getNo() {
		return no;
	}



	public int getHit() {
		return hit;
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



	public String getReg_date() {
		return reg_date;
	}



	public String getReg_name() {
		return reg_name;
	}




	public void setHit(int hit) {
		this.hit = hit;
	}



	public void setReg_name(String reg_name) {
		this.reg_name = reg_name;
	}








}