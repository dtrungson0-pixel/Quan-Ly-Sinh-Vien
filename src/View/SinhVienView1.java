package View;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import Model.SinhVienTableModel;

public class SinhVienView1 extends JFrame {
	JTable table;
	public void showSinhVien(SinhVienTableModel sinhVienTableModel) {
		table = new JTable(sinhVienTableModel);
		table.getColumnModel().getColumn(0).setPreferredWidth(20);
		table.getColumnModel().getColumn(1).setPreferredWidth(130);
		table.getColumnModel().getColumn(2).setPreferredWidth(200);
		table.getColumnModel().getColumn(3).setPreferredWidth(50);
		table.getColumnModel().getColumn(4).setPreferredWidth(90);
		JScrollPane tableJScrollPane = new JScrollPane(table);
		this.add(tableJScrollPane, BorderLayout.CENTER);
	}
	public SinhVienView1() {
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(500,400);
		
	}

}
