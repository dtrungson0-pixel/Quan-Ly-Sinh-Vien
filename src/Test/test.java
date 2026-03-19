package Test;

import java.sql.SQLException;
import java.util.ArrayList;

import Model.SinhVien;
import Model.SinhVienDAO;
import Model.SinhVienTableModel;
import Controller.SinhVienController1;
import Controller.SinhVienController2;
import View.SinhVienView1;
import View.SinhVienView2;

public class test {
    public static void main(String[] args) throws SQLException {
        // 1. Lấy danh sách sinh viên từ Database thông qua DAO
        SinhVienDAO svDAO = new SinhVienDAO();
        ArrayList<SinhVien> listSV = svDAO.getAll();

        // 2. Khởi tạo Model với danh sách vừa lấy được
        SinhVienTableModel model = new SinhVienTableModel(listSV);

        // 3. Khởi tạo View (Chưa hiện bảng)
        SinhVienView2 view = new SinhVienView2();

        // 4. Dùng Controller để "ra lệnh" cho View hiển thị Model lên
        SinhVienController2 controller = new SinhVienController2(svDAO, model, view);
        controller.showSinhVienView();
    }
}