package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import common.DBConnection;
import dto.NoticeDto;

public class NoticeDao {
	private NoticeDao(){} 
	private static NoticeDao dao = new NoticeDao();
	public static NoticeDao getdao() {
		return dao;
	}
	
	
	Connection con = null;
	LogPreparedStatement ps = null;
	ResultSet rs = null;
	
	
	
	// 전체 목록 (기존 호출부 호환용: 검색어 없이 호출하면 전체 조회)
	public List<NoticeDto> noticelist() {
		return noticelist("");
	}
	
	
	
	// 제목 검색 목록 (검색어가 비어 있으면 전체 조회)
	// 작성자 이름은 회원 테이블과 조인해서 가져온다.
	public List<NoticeDto> noticelist(String searchText) {
		List<NoticeDto> arr = new ArrayList<NoticeDto>();
		NoticeDto dto = null;
		
		if (searchText == null) searchText = "";
		searchText = searchText.trim();
		
		String sql =
				"select n.no, n.title, n.content, n.reg_id, n.reg_date, n.hit, "
			  + "m.name as reg_name "
			  + "from my_권동훈_kotoba_notice n "
			  + "left join my_권동훈_kotoba_member m on n.reg_id = m.id "
			  + "where n.title like ? "
			  + "order by n.no desc";
		
		
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, "%" + searchText + "%");
			rs = ps.executeQuery();
			
			while(rs.next()) {
				int no = rs.getInt("no");
				int hit = rs.getInt("hit");
				String title = rs.getString("title");
				String content = rs.getString("content");
				String reg_id = rs.getString("reg_id");
				String reg_date = rs.getString("reg_date");
				String reg_name = rs.getString("reg_name");
				
				dto = new NoticeDto(no, hit, title, content, reg_id, reg_date);
				dto.setReg_name(reg_name);
				arr.add(dto);
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			
			
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		
		return arr;
	}






		public int noticeSave(NoticeDto dto) {

			int result = 0;

			String sql =
					"insert into my_권동훈_kotoba_notice"
				  + "(no, title, content, reg_id, reg_date) "
				  + "values "
				  + "(?,?,?,?,to_date(?,'yyyy-MM-dd hh24:mi:ss'))";


			try {

				con = DBConnection.getConnection();

				ps = new LogPreparedStatement(con, sql);


				ps.setInt(1, dto.getNo());

				ps.setString(2, dto.getTitle());

				ps.setString(3, dto.getContent());

				ps.setString(4, dto.getReg_id());

				ps.setString(5, dto.getReg_date());


				result = ps.executeUpdate();


			}catch(Exception e) {

				e.printStackTrace();

			}finally {

				DBConnection.closeDB(con, ps, rs);

			}


			return result;
		}
	
	
		public int getNoticeNo() {
		    int no = 1;
		    String sql = "select nvl(max(no),0)+1 as no from my_권동훈_kotoba_notice";

		    try {
		        con = DBConnection.getConnection();
		        ps = new LogPreparedStatement(con, sql);
		        rs = ps.executeQuery();
		        if (rs.next()) {
		            no = rs.getInt("no");
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    } finally {
		        DBConnection.closeDB(con, ps, rs);
		    }
		    return no;
		}
	
		
		// 상세보기: 글 번호로 1건 조회 (작성자 이름 포함)
		public NoticeDto getNoticeView(int no) {

			NoticeDto dto = null;

			String sql =
					"select n.no, n.title, n.content, n.reg_id, n.reg_date, n.hit, "
				  + "m.name as reg_name "
				  + "from my_권동훈_kotoba_notice n "
				  + "left join my_권동훈_kotoba_member m on n.reg_id = m.id "
				  + "where n.no = ?";

			try {
				con = DBConnection.getConnection();
				ps = new LogPreparedStatement(con, sql);
				ps.setInt(1, no);
				rs = ps.executeQuery();

				if (rs.next()) {
					dto = new NoticeDto(
							rs.getInt("no"),
							rs.getInt("hit"),
							rs.getString("title"),
							rs.getString("content"),
							rs.getString("reg_id"),
							rs.getString("reg_date"));
					dto.setReg_name(rs.getString("reg_name"));
				}
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				DBConnection.closeDB(con, ps, rs);
			}

			return dto;
		}



		// 조회수 1 증가
		public int setHitcount(int no) {

			int result = 0;

			String sql =
					"update my_권동훈_kotoba_notice "
				  + "set hit = nvl(hit, 0) + 1 "
				  + "where no = ?";

			try {
				con = DBConnection.getConnection();
				ps = new LogPreparedStatement(con, sql);
				ps.setInt(1, no);
				result = ps.executeUpdate();
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				DBConnection.closeDB(con, ps, rs);
			}

			return result;
		}





		// 공지사항 수정 (제목, 내용만 변경)
		public int noticeUpdate(NoticeDto dto) {

			int result = 0;

			String sql =
					"update my_권동훈_kotoba_notice "
				  + "set title = ?, content = ? "
				  + "where no = ?";

			try {

				con = DBConnection.getConnection();

				ps = new LogPreparedStatement(con, sql);

				ps.setString(1, dto.getTitle());
				ps.setString(2, dto.getContent());
				ps.setInt(3, dto.getNo());

				result = ps.executeUpdate();

			} catch (Exception e) {

				e.printStackTrace();

			} finally {

				DBConnection.closeDB(con, ps, rs);

			}

			return result;
		}






		// 공지사항 삭제
		public int noticeDelete(int no) {

			int result = 0;

			String sql =
					"delete from my_권동훈_kotoba_notice "
				  + "where no = ?";

			try {

				con = DBConnection.getConnection();

				ps = new LogPreparedStatement(con, sql);

				ps.setInt(1, no);

				result = ps.executeUpdate();

			} catch (Exception e) {

				e.printStackTrace();

			} finally {

				DBConnection.closeDB(con, ps, rs);

			}

			return result;
		}
}