package dto;

public class MemberDto {
	
	String id, password, name, email, purpose, reg_date, exit_date;
	

	
	

	public MemberDto(String id, String name, String email) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
	}

	public MemberDto(String id, String password, String name, String email, String purpose, String reg_date,
			String exit_date) {
		super();
		this.id = id;
		this.password = password;
		this.name = name;
		this.email = email;
		this.purpose = purpose;
		this.reg_date = reg_date;
		this.exit_date = exit_date;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPurpose() {
		return purpose;
	}

	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}

	public String getReg_date() {
		return reg_date;
	}

	public void setReg_date(String reg_date) {
		this.reg_date = reg_date;
	}

	public String getExit_date() {
		return exit_date;
	}

	public void setExit_date(String exit_date) {
		this.exit_date = exit_date;
	}
	
	
	

}
