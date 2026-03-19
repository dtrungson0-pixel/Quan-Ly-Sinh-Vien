package Model;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class dataBaseUtil {
	private String url = "jdbc:mysql://localhost:3306/quanlysinhvien";
	private String user = "root";
	private String password = "";
	
	public Connection getConnection() throws SQLException {
		Connection conn = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection(url, user, password);
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		
		return conn;
		
	}
	public void dongKetNoi(Connection conn,Statement stm, ResultSet rs) {
		try {
			if(rs != null) {
				rs.close();
			}
			
			if(stm != null) {
				stm.close();
			}
			if(conn != null) {
				conn.close();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
