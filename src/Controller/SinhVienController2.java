package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import Model.SinhVien;
import Model.SinhVienDAO;
import Model.SinhVienTableModel;
import View.SinhVienView2;

public class SinhVienController2 {
	SinhVienDAO DAO;
	private SinhVienTableModel sinhVienTableModel;
	private SinhVienView2 sinhVienView2;

	public SinhVienController2(SinhVienDAO dAO, SinhVienTableModel sinhVienTableModel, SinhVienView2 sinhVienView2) {
		DAO = dAO;
		this.sinhVienTableModel = sinhVienTableModel;
		this.sinhVienView2 = sinhVienView2;
	}

	public void showSinhVienView() {
		sinhVienView2.showListSinhVien(sinhVienTableModel);
		sinhVienView2.addSinhVienSelecttionListenner(new ListStudentSelectionListener());
		sinhVienView2.adddeleteSinhVienListenner(new DeleteStudentListener());
		sinhVienView2.addEditSinhVienListenner(new UpdateSinhVienListener());
		sinhVienView2.addInsertSinhVienListenner(new InsertSinhVienListener());
		sinhVienView2.addHuySinhVienListenner(new actionClearSinhVienListener());
		sinhVienView2.setVisible(true);
		sinhVienView2.setEnabled(true);
	}

	class ListStudentSelectionListener implements ListSelectionListener {
		@Override
		public void valueChanged(ListSelectionEvent e) {
			sinhVienView2.fillSinhVienFromSelectRow();
		}
	}

	class DeleteStudentListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			SinhVien sv = sinhVienView2.getSinhVienInfo();
			if (sv != null) {
				try {
					DAO.delete(sv);
					sinhVienView2.clearSinhVienInfo();
					ArrayList<SinhVien> ds = DAO.getAll();
					if (ds != null) {
						sinhVienView2.showListSinhVien(new SinhVienTableModel(ds));
						sinhVienView2.showMessage("Xoa thanh cong!");

					} else {
						sinhVienView2.updateTableData(new SinhVienTableModel(new ArrayList<>()));
						sinhVienView2.showMessage("Khong con du lieu!");
					}
					sinhVienView2.showMessage("Khong co du lieu hien thi");

				} catch (Exception e2) {
					sinhVienView2.showMessage(e2.toString());
				}
			}

		}
	}

	class UpdateSinhVienListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			SinhVien sv = sinhVienView2.getSinhVienInfo();
			if (sv != null) {
				try {
					DAO.update(sv);
					sinhVienView2.showListSinhVien(new SinhVienTableModel(DAO.getAll()));
					sinhVienView2.showMessage("Cap nhat thong tin thanh cong!");
				} catch (Exception e1) {
					sinhVienView2.showMessage(e1.toString());
				}
			}

		}
	}

	class actionClearSinhVienListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			sinhVienView2.clearSinhVienInfo();

		}
	}

	class InsertSinhVienListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			SinhVien sv = sinhVienView2.getSinhVienInfo();
			if (sv != null) {
				try {
					DAO.insert(sv);
					sinhVienView2.clearSinhVienInfo();
					sinhVienView2.showListSinhVien(new SinhVienTableModel(DAO.getAll()));
					sinhVienView2.showMessage("Them Sinh Vien Thanh Cong!");

				} catch (Exception e1) {
					sinhVienView2.showMessage(e1.toString());
				}
			}

		}

	}
}