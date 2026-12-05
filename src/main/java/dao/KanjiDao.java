package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import command.kanji.kanjiList;
import common.DBConnection;
import dto.KanjiDto;

public class KanjiDao {

	private KanjiDao() {}
	private static KanjiDao dao = new KanjiDao();
	public static KanjiDao getdao() {
	return dao;
	}
	
	Connection con = null;
	LogPreparedStatement ps = null;
	ResultSet rs = null;
	
	
	
	
	public synchronized List<KanjiDto> KanjiList(String search) {

		List<KanjiDto> arr = new ArrayList<>();

		String sql = "select no, kanji, meaning, onyomi, kunyomi, example, jlpt_level "
				+ "from my_권동훈_kotoba_kanji ";


		if(search != null && !search.equals("")) {

			sql += " where kanji like ? "
					+ " or meaning like ? "
					+ " or onyomi like ? "
					+ " or kunyomi like ? ";

		}


		sql += " order by no";


		try {


			con = DBConnection.getConnection();

			ps = new LogPreparedStatement(con, sql);


			if(search != null && !search.equals("")) {

				ps.setString(1, "%" + search + "%");
				ps.setString(2, "%" + search + "%");
				ps.setString(3, "%" + search + "%");
				ps.setString(4, "%" + search + "%");

			}


			rs = ps.executeQuery();


			while(rs.next()) {


				int no = rs.getInt("no");

				String kanji = rs.getString("kanji");

				String meaning = rs.getString("meaning");

				String onyomi = rs.getString("onyomi");

				String kunyomi = rs.getString("kunyomi");

				String example = rs.getString("example");

				String jlpt_level = rs.getString("jlpt_level");


				arr.add(new KanjiDto(
						no,
						kanji,
						meaning,
						onyomi,
						kunyomi,
						example,
						jlpt_level
				));

			}


		} catch(Exception e) {

			e.printStackTrace();

			System.out.println("KanjiList() 오류");


		} finally {

			DBConnection.closeDB(con, ps, rs);

		}


		return arr;

	}


	public synchronized KanjiDto todayKanji() {

		KanjiDto dto = null;

		String countSql = "select count(*) from my_권동훈_kotoba_kanji";
		String sql = "select no, kanji, meaning, onyomi, kunyomi, example, jlpt_level "
				+ "from my_권동훈_kotoba_kanji "
				+ "order by no";

		try {
			con = DBConnection.getConnection();

			// 1) 전체 개수
			ps = new LogPreparedStatement(con, countSql);
			rs = ps.executeQuery();
			int total = 0;
			if (rs.next()) total = rs.getInt(1);
			rs.close();
			ps.close();

			System.out.println("todayKanji: 전체 개수 = " + total);

			if (total == 0) return null;

			// 2) 오늘 날짜로 몇 번째 행인지 계산
			int idx = (LocalDate.now().getDayOfYear() - 1) % total;

			// 3) idx번째 행 선택
			ps = new LogPreparedStatement(con, sql);
			rs = ps.executeQuery();
			int i = 0;
			while (rs.next()) {
				if (i == idx) {
					dto = new KanjiDto(
						rs.getInt("no"),
						rs.getString("kanji"),
						rs.getString("meaning"),
						rs.getString("onyomi"),
						rs.getString("kunyomi"),
						rs.getString("example"),
						rs.getString("jlpt_level")
					);
					break;
				}
				i++;
			}
			i++;
		

	} catch (Exception e) {
		e.printStackTrace();
	} finally {
		DBConnection.closeDB(con, ps, rs);
	}

	return dto;
	}



	public KanjiDto kanjiView(int no) {

	    KanjiDto dto = null;

	    String sql =
	            "select no, kanji, meaning, onyomi, kunyomi, example, jlpt_level "
	          + "from my_권동훈_kotoba_kanji "
	          + "where no = ?";

	    try {

	        con = DBConnection.getConnection();

	        ps = new LogPreparedStatement(con, sql);

	        ps.setInt(1, no);

	        rs = ps.executeQuery();


	        if(rs.next()) {

	        int No = rs.getInt("no");
	        String Kanji  = rs.getString("kanji");
	        String Mean =  rs.getString("meaning");
	        String On =  rs.getString("onyomi");
	        String Kun =  rs.getString("kunyomi");
	        String Ex  =  rs.getString("example");
	        String Level=   rs.getString("jlpt_level");

	       dto = new KanjiDto(No, Kanji, Mean, On, Kun, Ex, Level);

	        }


	    } catch(Exception e) {

	        e.printStackTrace();

	    } finally {

	        DBConnection.closeDB(con, ps, rs);

	    }


	    return dto;

	}
	
	// 새 한자 번호 (현재 최대 번호 + 1)
	public int getKanjiNo() {
		int no = 1;
		String sql = "select nvl(max(no),0)+1 as no from my_권동훈_kotoba_kanji";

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


	// 이미 등록된 한자인지 확인 (있으면 true)
	public boolean existsKanji(String kanji) {
		boolean exists = false;
		String sql = "select count(*) from my_권동훈_kotoba_kanji where kanji = ?";

		Connection c = null;
		LogPreparedStatement p = null;
		ResultSet r = null;
		try {
			c = DBConnection.getConnection();
			p = new LogPreparedStatement(c, sql);
			p.setString(1, kanji);
			r = p.executeQuery();
			if (r.next() && r.getInt(1) > 0) {
				exists = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(c, p, r);
		}
		return exists;
	}


	// 한자 등록
	public int kanjiSave(KanjiDto dto) {
		int result = 0;
		String sql = "insert into my_권동훈_kotoba_kanji "
				   + "(no, kanji, meaning, onyomi, kunyomi, example, jlpt_level) "
				   + "values (?,?,?,?,?,?,?)";

		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);

			ps.setInt(1, dto.getNo());
			ps.setString(2, dto.getKanji());
			ps.setString(3, dto.getMeaning());
			ps.setString(4, dto.getOnyomi());
			ps.setString(5, dto.getKunyomi());
			ps.setString(6, dto.getExample());
			ps.setString(7, dto.getJlpt_level());

			result = ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}
	
}