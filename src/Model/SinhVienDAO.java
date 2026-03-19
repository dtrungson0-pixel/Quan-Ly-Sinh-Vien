package Model;

import java.security.DrbgParameters.NextBytes;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class SinhVienDAO implements DAO<SinhVien>{
	dataBaseUtil util = new dataBaseUtil();

	@Override
	public ArrayList<SinhVien> getAll() {
		Connection conn = null;
		Statement stm = null;
		ResultSet rs = null;
		String sql = "SELECT * FROM SINHVIEN";
		ArrayList<SinhVien> listSV = new ArrayList<SinhVien>();
		
		try {
			conn = util.getConnection();
			stm = conn.createStatement();
			rs = stm.executeQuery(sql);
			while(rs.next()) {
				int id = rs.getInt("id");
				String name = rs.getString("name");
				String diaChi = rs.getString("diaChi");
				String tenLop = rs.getString("tenLop");
				String namSinh = rs.getString("namSinh");
				SinhVien sinhVien = new SinhVien(id, name, diaChi, tenLop, namSinh);
				listSV.add(sinhVien);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			util.dongKetNoi(conn, stm, rs);
		}
		
		return listSV;
	}

	@Override
	public boolean update(SinhVien t) {
		Connection conn = null;
		String updateSQL = "UPDATE sinhvien SET id =?,hoTen=?,diaChi=?,tenLop=?,namSinh= WHERE id =?";
		try {
			conn = util.getConnection();
			PreparedStatement pstm = conn.prepareStatement(updateSQL);
			pstm.setInt(0,t.getId());
			pstm.setString(1, t.getName());
			pstm.setString(1, t.getDiaChi());
			pstm.setString(1, t.getTenLop());
			pstm.setString(1, t.getNamSinh());
			
			int kq = pstm.executeUpdate();
			return kq>0;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			util.dongKetNoi(conn, null, null);
		}
		return false;
	}

	@Override
	public boolean insert(SinhVien t) {
		Connection conn = null;
		String insertSQL = "INSERT INTO sinhvien(id, name, diaChi, tenLop, namSinh) VALUES (?,?,?,?,?)";
		try {
			conn = util.getConnection();
			PreparedStatement pstm = conn.prepareStatement(insertSQL);
			pstm.setInt(1,t.getId());
			pstm.setString(2, t.getName());
			pstm.setString(3, t.getDiaChi());
			pstm.setString(4, t.getTenLop());
			pstm.setString(5, t.getNamSinh());
			int kq = pstm.executeUpdate();
			return kq>0;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			util.dongKetNoi(conn, null, null);
		}
		return false;
		
	}

	@Override
	public boolean delete(SinhVien t) {
		Connection conn = null;
		String insertSQL = "DELETE FROM sinhvien WHERE id =?";
		try {
			conn = util.getConnection();
			PreparedStatement pstm = conn.prepareStatement(insertSQL);
			pstm.setInt(0,t.getId());	
			int kq = pstm.executeUpdate();
			return kq>0;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			util.dongKetNoi(conn, null, null);
		}
	
		return false;
	}
	

}
