package Model;

import java.util.ArrayList;

import javax.swing.table.AbstractTableModel;

public class SinhVienTableModel extends AbstractTableModel {
	private ArrayList<SinhVien> dsSinhVien = null;
	private Object[][] data = null;
	private String[] columnNames = {"ID", "Họ tên", "Địa chỉ", "Lớp", "Ngày sinh"};
	public SinhVienTableModel(ArrayList<SinhVien> _dsSinhVien) {
		System.out.println("init sinhVienModel");
		dsSinhVien = _dsSinhVien;
		data = new Object[dsSinhVien.size()][];
		for (int i = 0; i < dsSinhVien.size(); i++) {
			SinhVien sv = dsSinhVien.get(i);
			Object[] row = { sv.getId(),sv.getName(), sv.getDiaChi(), sv.getTenLop(), sv.getNamSinh() };
			data[i] = row;
		}
	}

	@Override
	public int getRowCount() {
		
		return data.length;
	}

	@Override
	public String getColumnName(int column) {
		
		return columnNames[column];
	}
	@Override
    public int getColumnCount() {
        return columnNames.length;
    }
	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {
		System.out.println("rowIndex: "+rowIndex+"columnIndex"+columnIndex);
		return data[rowIndex][columnIndex];
	}

}
