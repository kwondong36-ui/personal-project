package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import common.DBConnection;
import dto.CommunityDto;



public class CommunityDao {

	private CommunityDao() {}
	private static CommunityDao dao = new CommunityDao();
	public static CommunityDao getdao() {
	return dao;
	}
	
	
	Connection con = null;
	LogPreparedStatement ps = null;
	ResultSet rs = null;
	
	
	
	public List<CommunityDto> communityList(String category, String word) {
		List<CommunityDto> arr = new ArrayList<CommunityDto>();
		String sql ="select c.no, c.category, c.title, c.content, c.reg_id, "
				+ "nvl(m.name, c.reg_id) as reg_name, "
				+ "to_char(c.reg_date, 'yyyy-mm-dd') as reg_date_str, c.hit "
				+ "from my_권동훈_kotoba_community c "
				+ "left outer join my_권동훈_kotoba_member m on c.reg_id = m.id "
				+ "where 1=1 ";

		// 카테고리 검색
		if(category != null && !category.equals("") && !category.equals("전체")) {
			sql += " and c.category = ? ";
		}

		// 제목 검색
		if(word != null && !word.trim().equals("")) {
			sql += " and c.title like ? ";
		}

		sql += " order by c.no desc";

		try {
			con = DBConnection.getConnection();
			 ps = new LogPreparedStatement(con, sql);

			 int count = 1;

			 if(category != null && !category.equals("") && !category.equals("전체")) {
				 ps.setString(count, category);
				 count++;
			 }

			 if(word != null && !word.trim().equals("")) {
				 ps.setString(count, "%" + word.trim() + "%");
			 }

			 rs = ps.executeQuery();

			 while(rs.next()) {
				 int num = rs.getInt("no");
				 String cate = rs.getString("category");
				 String title = rs.getString("title");
				 String content = rs.getString("content");
				 String reg_id = rs.getString("reg_id");
				 String reg_name = rs.getString("reg_name");
				 String reg_date = rs.getString("reg_date_str");
				 int hit = rs.getInt("hit");

				 CommunityDto dto = new CommunityDto(num, cate, title, content, reg_id, reg_name, reg_date, hit);
				 arr.add(dto);
			 }

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("communityList 오류:");

		}finally {
			DBConnection.closeDB(con, ps, rs);
		}


		return arr;

	}



	public int getCommunityNo() {
		 
		int no = 1;
 
		Connection con = null;
		LogPreparedStatement ps = null;
		ResultSet rs = null;
 
		String sql = "select nvl(max(no),0)+1 as no from my_권동훈_kotoba_community";
 
		try {
 
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			rs = ps.executeQuery();
 
			if(rs.next()) {
				no = rs.getInt("no");
			}
 
		} catch(Exception e) {
 
			e.printStackTrace();
			System.out.println("getCommunityNo() 오류");
 
		} finally {
 
			DBConnection.closeDB(con, ps, rs);
 
		}
 
		return no;
	}
 
 
	// 글 등록
	// 작성일은 sysdate 대신 자바에서 만든 날짜 문자열을 to_date 로 넣음
	public int communitySave(int no, String category, String title, String content, String reg_id) {
 
		int result = 0;
 
		Connection con = null;
		LogPreparedStatement ps = null;
		ResultSet rs = null;
 
		String now = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
 
		String sql = "insert into my_권동훈_kotoba_community "
				   + "(no, category, title, content, reg_id, reg_date, hit) "
				   + "values (?, ?, ?, ?, ?, to_date(?, 'yyyy-mm-dd hh24:mi:ss'), 0)";
 
		try {
 
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
 
			ps.setInt(1, no);
			ps.setString(2, category);
			ps.setString(3, title);
			ps.setString(4, content);
			ps.setString(5, reg_id);
			ps.setString(6, now);
 
			result = ps.executeUpdate();
 
		} catch(Exception e) {
 
			e.printStackTrace();
			System.out.println("communitySave() 오류");
 
		} finally {
 
			DBConnection.closeDB(con, ps, rs);
 
		}
 
		return result;
	}
	
	
}
