package dao;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;

import common.DBConnection;
import dto.MemberDto;

public class MemberDao {
	private MemberDao() {}
	private static MemberDao dao = new MemberDao();
	public static MemberDao getDao() {
	return dao;
	}

	Connection con = null;
	LogPreparedStatement ps = null;
	ResultSet rs = null;
	
	
	//비밀번호 암호화, throw가 있으면 NoSuchAlgorithmException 예외 생기니 예외처리 하시요
	 public String encryptSHA256(String value) throws NoSuchAlgorithmException{
			String encryptData ="";
			
			MessageDigest sha = MessageDigest.getInstance("SHA-256");
			sha.update(value.getBytes());
			
			byte[] digest = sha.digest();
			for (int i=0; i<digest.length; i++) {
			   encryptData += Integer.toHexString(digest[i] &0xFF).toUpperCase();
			}
			return encryptData;
	 }


	
	
	
	 public int memberSave(MemberDto dto) {
			int result = 0;
			String sql = "insert into my_권동훈_kotoba_member\r\n"
					+ "(id, password, name, email, purpose, reg_date)\r\n"
					+ "values(\r\n"
					+ "?,?,?,?,?,TO_DATE(?, 'yyyy-MM-dd hh24:mi:ss')\r\n"
					+ ")";

			try {

				con = DBConnection.getConnection();
				LogPreparedStatement ps = new LogPreparedStatement(con, sql);

				ps.setString(1, dto.getId());
				ps.setString(2, dto.getPassword());
				ps.setString(3, dto.getName());
				ps.setString(4, dto.getEmail());
				ps.setString(5, dto.getPurpose());
				ps.setString(6, dto.getReg_date());


				result = ps.executeUpdate();


			} catch(Exception e) {
				e.printStackTrace();

			} finally {

				DBConnection.closeDB(con, ps, rs);

			}

			return result;
		}





	 public MemberDto memberLogin(String id, String password) {

			MemberDto dto = null;

			String sql = "select id, name, password, email, purpose, reg_date, exit_date "
					   + "from my_권동훈_kotoba_member "
					   + "where id = ? "
					   + "and password = ? "
					   + "and exit_date is null";

			try {

				con = DBConnection.getConnection();

				LogPreparedStatement ps = new LogPreparedStatement(con, sql);

				ps.setString(1, id);
				ps.setString(2, password);

				rs = ps.executeQuery();

				while(rs.next()) {

					String t_id = rs.getString("id");
					String t_password = rs.getString("password");
					String t_name = rs.getString("name");
					String t_email = rs.getString("email");
					String t_purpose = rs.getString("purpose");
					String t_reg_date = rs.getString("reg_date");
					String t_exit_date = rs.getString("exit_date");

					dto = new MemberDto(
							t_id,
							t_password,
							t_name,
							t_email,
							t_purpose,
							t_reg_date,
							t_exit_date
					);

				}

			} catch(Exception e) {

				e.printStackTrace();

			} finally {

				DBConnection.closeDB(con, ps, rs);

			}

			return dto;
		}





	 public MemberDto memberView(String id) {
		    MemberDto dto = null;

		    String sql = "select id, password, name, email, purpose, reg_date, exit_date "
		               + "from my_권동훈_kotoba_member "
		               + "where id = ?";

		    try {
		        con = DBConnection.getConnection();

		        LogPreparedStatement ps = new LogPreparedStatement(con, sql);
		        ps.setString(1, id);

		        rs = ps.executeQuery();

		        if (rs.next()) {
		        	   String Id = rs.getString("id");
		               String Password = rs.getString("password");
		               String Name = rs.getString("name");
		               String Email = rs.getString("email");
		               String Purpose = rs.getString("purpose");
		               String Reg_date = rs.getString("reg_date");
		               String Exit_date = rs.getString("exit_date");
		               
		               dto =  new MemberDto(Id, Password, Name, Email, Purpose, Reg_date, Exit_date);
		           
		        }
		        
		      

		    } catch (Exception e) {
		        e.printStackTrace();

		    } finally {
		        DBConnection.closeDB(con, ps, rs);
		    }

		    return dto;
		}





	public int memberUpdate(MemberDto dto) {
		int result = 0;

		String sql = "update my_권동훈_kotoba_member "
				   + "set password = ?, "
				   + "name = ?, "
				   + "email = ?, "
				   + "purpose = ? "
				   + "where id = ?";


		try {

			con = DBConnection.getConnection();

			LogPreparedStatement ps = new LogPreparedStatement(con, sql);


			ps.setString(1, dto.getPassword());
			ps.setString(2, dto.getName());
			ps.setString(3, dto.getEmail());
			ps.setString(4, dto.getPurpose());
			ps.setString(5, dto.getId());


			result = ps.executeUpdate();


		} catch(Exception e) {

			e.printStackTrace();

		} finally {

			DBConnection.closeDB(con, ps, rs);

		}


		return result;

	}





	public int memberExit(String id, String exit_date){

		int result = 0;

		String sql = "update my_권동훈_kotoba_member "
				   + "set exit_date = TO_DATE(?, 'yyyy-MM-dd hh24:mi:ss') "
				   + "where id = ?";


		try {

			con = DBConnection.getConnection();

			LogPreparedStatement ps = new LogPreparedStatement(con, sql);


			ps.setString(1, exit_date);
			ps.setString(2, id);


			result = ps.executeUpdate();


		}catch(Exception e){

			e.printStackTrace();

		}finally{

			DBConnection.closeDB(con, ps, rs);

		}


		return result;

	}





	public MemberDto memberCheck(String id, String name, String email){

		MemberDto dto = null;

		String sql = "select * "
				   + "from my_권동훈_kotoba_member "
				   + "where id = ? "
				   + "and name = ? "
				   + "and email = ?";


		try {

			con = DBConnection.getConnection();

			LogPreparedStatement ps = new LogPreparedStatement(con, sql);


			ps.setString(1, id);
			ps.setString(2, name);
			ps.setString(3, email);


			rs = ps.executeQuery();


			if(rs.next()){
				
				String Id = rs.getString("id");
				String Name = rs.getString("name");
				String Email = rs.getString("email");
				
				dto = new MemberDto(id, "", name, email, "", "", "");

				dto.setId(Id);
				dto.setName(Name);
				dto.setEmail(Email);
				

			}


		}catch(Exception e){

			e.printStackTrace();

		}finally{

			DBConnection.closeDB(con, ps, rs);

		}


		return dto;

	}





	public int passwordUpdate(String id, String password){

		int result = 0;

		String sql = "update my_권동훈_kotoba_member "
				   + "set password = ? "
				   + "where id = ?";


		try {

			con = DBConnection.getConnection();

			LogPreparedStatement ps = new LogPreparedStatement(con, sql);


			ps.setString(1, password);
			ps.setString(2, id);


			result = ps.executeUpdate();


		}catch(Exception e){

			e.printStackTrace();

		}finally{

			DBConnection.closeDB(con, ps, rs);

		}


		return result;

	}





	public boolean isDuplicateId(String id) {
	    boolean duplicate = false;

	    if (id == null || id.trim().equals("")) {
	        return false;
	    }

	    String sql = "select count(*) as cnt "
	               + "from my_권동훈_kotoba_member "
	               + "where id = ?";

	    try {
	        con = DBConnection.getConnection();
	        ps = new LogPreparedStatement(con, sql);
	        ps.setString(1, id.trim());

	        rs = ps.executeQuery();

	        if (rs.next() && rs.getInt("cnt") > 0) {
	            duplicate = true;
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        DBConnection.closeDB(con, ps, rs);
	    }

	    return duplicate;
	}

	// ============================================================
	// MemberDao.java 맨 아래(마지막 } 바로 위)에 추가하세요.
	// 상단에 import java.util.ArrayList; 도 추가해야 합니다.
	// ============================================================

		// 관리자용: 전체 회원 조회 (탈퇴 회원 포함, DB에서 삭제하지 않음)
		public ArrayList<MemberDto> memberList(String keyword) {

			ArrayList<MemberDto> list = new ArrayList<MemberDto>();

			String sql = "select id, password, name, email, purpose, "
					   + "to_char(reg_date, 'yyyy-MM-dd hh24:mi:ss') as reg_date, "
					   + "to_char(exit_date, 'yyyy-MM-dd hh24:mi:ss') as exit_date "
					   + "from my_권동훈_kotoba_member "
					   + "where (id like ? or name like ? or email like ?) "
					   + "order by reg_date desc";

			Connection con = null;
			LogPreparedStatement ps = null;
			ResultSet rs = null;

			try {

				con = DBConnection.getConnection();
				ps = new LogPreparedStatement(con, sql);

				String like = "%" + keyword + "%";
				ps.setString(1, like);
				ps.setString(2, like);
				ps.setString(3, like);

				rs = ps.executeQuery();

				while (rs.next()) {

					MemberDto dto = new MemberDto(
							rs.getString("id"),
							"",                       // 비밀번호는 관리자 화면에도 내려보내지 않음
							rs.getString("name"),
							rs.getString("email"),
							rs.getString("purpose"),
							rs.getString("reg_date"),
							rs.getString("exit_date")
					);

					list.add(dto);
				}

			} catch (Exception e) {

				e.printStackTrace();

			} finally {

				DBConnection.closeDB(con, ps, rs);

			}

			return list;
		}
	 
}