package View;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Panel;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.ListSelectionListener;

import Model.SinhVien;
import Model.SinhVienTableModel;

public class SinhVienView2 extends JFrame {
	JButton btnThem, btnSua, btnXoa, btnHuy, btnGhi;
	JTextField txtID, txtHoten, txtDiaChi, txtLop, txtNamSinh;
	JTable table;

	public SinhVienView2() {
		Panel southPane, txtPane, buttonPane;
		buttonPane = new Panel(new FlowLayout());
		btnThem = new JButton("Them");
		btnSua = new JButton("Sua");
		btnXoa = new JButton("Xoa");
		btnHuy = new JButton("Huy");
		btnGhi = new JButton("Ghi");
		buttonPane.add(btnThem);
		buttonPane.add(btnSua);
		buttonPane.add(btnXoa);
		buttonPane.add(btnHuy);
		buttonPane.add(btnGhi);
		txtPane = new Panel(new GridLayout(5, 2));
		txtID = new JTextField(5);
		txtHoten = new JTextField(15);
		txtDiaChi = new JTextField(15);
		txtLop = new JTextField(10);
		txtNamSinh = new JTextField(15);
		txtPane.add(new JLabel("ID:"));
		txtPane.add(txtID);

		txtPane.add(new JLabel("HO TEN:"));
		txtPane.add(txtHoten);

		txtPane.add(new JLabel("DIA CHI:"));
		txtPane.add(txtDiaChi);

		txtPane.add(new JLabel("LOP:"));
		txtPane.add(txtLop);

		txtPane.add(new JLabel("NAM SINH:"));
		txtPane.add(txtNamSinh);

		southPane = new Panel(new BorderLayout());
		southPane.add(buttonPane, BorderLayout.SOUTH);
		southPane.add(txtPane, BorderLayout.CENTER);

		this.add(southPane, BorderLayout.SOUTH);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(500, 400);
		this.setVisible(true);

	}

	public void showListSinhVien(SinhVienTableModel sinhVienTableModel) {
		table = new JTable(sinhVienTableModel);
		table.getColumnModel().getColumn(0).setPreferredWidth(20);
		table.getColumnModel().getColumn(1).setPreferredWidth(130);
		table.getColumnModel().getColumn(2).setPreferredWidth(200);
		table.getColumnModel().getColumn(3).setPreferredWidth(50);
		table.getColumnModel().getColumn(4).setPreferredWidth(90);

		JScrollPane tblPane = new JScrollPane(table);
		this.add(tblPane, BorderLayout.CENTER);
	}

	public void fillSinhVienFromSelectRow() {
		int row = table.getSelectedRow();
		if (row >= 0) {
			txtID.setText(table.getModel().getValueAt(row, 0).toString());
			txtHoten.setText(table.getModel().getValueAt(row, 1).toString());
			txtDiaChi.setText(table.getModel().getValueAt(row, 2).toString());
			txtLop.setText(table.getModel().getValueAt(row, 3).toString());
			txtNamSinh.setText(table.getModel().getValueAt(row, 4).toString());
		}
		btnThem.setEnabled(false);
		btnSua.setEnabled(true);
		btnXoa.setEnabled(true);
		btnHuy.setEnabled(true);
		btnGhi.setEnabled(true);
	}

	public void clearSinhVienInfo() {
		txtID.setText("");
		txtHoten.setText("");
		txtDiaChi.setText("");
		txtLop.setText("");
		txtNamSinh.setText("");
		btnXoa.setEnabled(false);
		btnSua.setEnabled(false);
		btnThem.setEnabled(true);
	}

	public SinhVien getSinhVienInfo() {
		try {
			SinhVien sv = new SinhVien();
			if (txtID.getText() != null && !"".equals(txtID.getText())) {
				sv.setId(Integer.parseInt(txtID.getText()));

			}
			sv.setName(txtHoten.getText().trim());
			sv.setDiaChi(txtDiaChi.getText().trim());
			sv.setTenLop(txtLop.getText().trim());
			sv.setNamSinh(txtNamSinh.getText().trim());
			return sv;
		} catch (Exception e) {
			showMessage(e.getMessage());
		}
		return null;
	}

	public void updateTableData(SinhVienTableModel model) {
		table.setModel(model);
		table.getColumnModel().getColumn(0).setPreferredWidth(20);
		table.getColumnModel().getColumn(1).setPreferredWidth(200);
		table.getColumnModel().getColumn(2).setPreferredWidth(100);
		table.getColumnModel().getColumn(3).setPreferredWidth(50);
		table.getColumnModel().getColumn(4).setPreferredWidth(50);
		

	}

	public void showMessage(String message) {
		JOptionPane.showMessageDialog(this, message);

	}

	public void addInsertSinhVienListenner(ActionListener listener) {
		btnThem.addActionListener(listener);
	}

	public void addEditSinhVienListenner(ActionListener listener) {
		btnSua.addActionListener(listener);
	}

	public void adddeleteSinhVienListenner(ActionListener listener) {
		btnXoa.addActionListener(listener);
	}

	public void addHuySinhVienListenner(ActionListener listener) {
		btnHuy.addActionListener(listener);
	}

	public void addSinhVienSelecttionListenner(ListSelectionListener listener) {
		table.getSelectionModel().addListSelectionListener(listener);
	}

}
