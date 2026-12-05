package common;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DBConnection {
	public static void closeDB(Connection con, PreparedStatement ps, ResultSet rs){
		if(rs!=null) {
			try {
				rs.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
		if(ps!=null) {
			try {
				ps.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
		
		if(con != null) {
			try {
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
		
	}

	
	public static Connection getConnection(){
		Connection con = null;
		
		// 1번째 oracle driver 가져온다.
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		// 2번쨰 DB(DataBase)에 접속한다.
											//jsl505-001
		String db_url = "jdbc:oracle:thin:@YOUR_DB_HOST:1521/xe";      //  DB 주소
		String db_user = "YOUR_DB_USER";     // 계정 ID
		String db_password = "YOUR_DB_PASSWORD";  // 계정 비밀번호
		
		try {
			con = DriverManager.getConnection(db_url, db_user, db_password);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return con;
	}

}
