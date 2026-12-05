package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import common.DBConnection;
import dto.WordDto;

public class WordDao {

	private WordDao(){}
	private static WordDao dao = new WordDao();
	public static WordDao getdao() {
		return dao;
	}
	
	Connection con = null;
	LogPreparedStatement ps = null;
	ResultSet rs = null;
	
	




		// 단어 목록 + 검색 + 레벨
	public List<WordDto> wordList(String level, String searchWord) {

		List<WordDto> arr = new ArrayList<WordDto>();

		String sql =
				"select no, word, meaning, reading, example, jlpt_level "
			  + "from my_권동훈_kotoba_word "
			  + "where 1=1 ";


		// JLPT 레벨 검색
		if(level != null && !level.equals("")) {

			sql += " and jlpt_level = ? ";

		}


		// 단어 검색
		if(searchWord != null && !searchWord.trim().equals("")) {

			sql += " and (word like ? "
				 + " or reading like ? "
				 + " or meaning like ?) ";

		}


		sql += " order by no";



		try {

			con = DBConnection.getConnection();

			ps = new LogPreparedStatement(con, sql);


			int count = 1;


			// 레벨 값 넣기
			if(level != null && !level.equals("")) {

				ps.setString(count, level);

				count++;

			}


			// 검색어 값 넣기
			if(searchWord != null && !searchWord.trim().equals("")) {

				String like = "%" + searchWord.trim() + "%";


				ps.setString(count, like);
				count++;

				ps.setString(count, like);
				count++;

				ps.setString(count, like);

			}



			rs = ps.executeQuery();


			while(rs.next()) {


				int no = rs.getInt("no");

				String word = rs.getString("word");

				String meaning = rs.getString("meaning");

				String reading = rs.getString("reading");

				String example = rs.getString("example");

				String jlpt_level = rs.getString("jlpt_level");


				WordDto dto = new WordDto(
						no,
						word,
						meaning,
						reading,
						example,
						jlpt_level
				);


				arr.add(dto);

			}


		} catch(Exception e) {

			e.printStackTrace();

			System.out.println("wordList() 오류");


		} finally {

			DBConnection.closeDB(con, ps, rs);

		}


		return arr;

	}





	public WordDto wordView(int no) {
		WordDto dto = null;


		String sql =
				"select no, word, meaning, reading, example, jlpt_level "
			  + "from my_권동훈_kotoba_word "
			  + "where no = " + no;



		try {


			con = DBConnection.getConnection();

			ps = new LogPreparedStatement(con, sql);

			rs = ps.executeQuery();



			if(rs.next()) {


				int no2 = rs.getInt("no");

				String word = rs.getString("word");

				String meaning = rs.getString("meaning");

				String reading = rs.getString("reading");

				String example = rs.getString("example");

				String jlpt_level = rs.getString("jlpt_level");


				dto = new WordDto(
						no2,
						word,
						meaning,
						reading,
						example,
						jlpt_level
				);


			}


		}catch(Exception e){

			e.printStackTrace();
			System.out.println("wordView() 오류:");

		}finally{

			DBConnection.closeDB(con, ps, rs);

		}


		return dto;

	}





public WordDto todayWord() {

	WordDto dto = null;


	String sql =
			"select no, word, meaning, reading, example, jlpt_level "
		  + "from (select * from my_권동훈_kotoba_word "
		  + "order by dbms_random.value) "
		  + "where rownum = 1";


	try {


		con = DBConnection.getConnection();

		ps = new LogPreparedStatement(con, sql);

		rs = ps.executeQuery();



		if(rs.next()) {


			int no = rs.getInt("no");

			String word = rs.getString("word");

			String meaning = rs.getString("meaning");

			String reading = rs.getString("reading");

			String example = rs.getString("example");

			String jlpt_level = rs.getString("jlpt_level");



			dto = new WordDto(
					no,
					word,
					meaning,
					reading,
					example,
					jlpt_level
			);


		}


	}catch(Exception e){

		e.printStackTrace();

		System.out.println("todayWord() 오류:");

	}finally{

		DBConnection.closeDB(con, ps, rs);

	}


	return dto;

}


// 새 단어 번호 (현재 최대 번호 + 1)
public int getWordNo() {
	int no = 1;
	String sql = "select nvl(max(no),0)+1 as no from my_권동훈_kotoba_word";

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


// 이미 등록된 단어인지 확인 (같은 단어 + 같은 읽기면 true)
public boolean existsWord(String word, String reading) {
	boolean exists = false;
	String sql = "select count(*) from my_권동훈_kotoba_word where word = ? and reading = ?";

	Connection c = null;
	LogPreparedStatement p = null;
	ResultSet r = null;
	try {
		c = DBConnection.getConnection();
		p = new LogPreparedStatement(c, sql);
		p.setString(1, word);
		p.setString(2, reading);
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


// 단어 등록
public int wordSave(WordDto dto) {
	int result = 0;
	String sql = "insert into my_권동훈_kotoba_word "
			   + "(no, word, meaning, reading, example, jlpt_level) "
			   + "values (?,?,?,?,?,?)";

	try {
		con = DBConnection.getConnection();
		ps = new LogPreparedStatement(con, sql);

		ps.setInt(1, dto.getNo());
		ps.setString(2, dto.getWord());
		ps.setString(3, dto.getMeaning());
		ps.setString(4, dto.getReading());
		ps.setString(5, dto.getExample());
		ps.setString(6, dto.getJlpt_level());

		result = ps.executeUpdate();

	} catch (Exception e) {
		e.printStackTrace();
	} finally {
		DBConnection.closeDB(con, ps, rs);
	}
	return result;
}

}