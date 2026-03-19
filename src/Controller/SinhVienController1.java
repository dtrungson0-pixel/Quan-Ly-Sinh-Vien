package Controller;

import Model.SinhVienTableModel;
import View.SinhVienView1;

public class SinhVienController1 {
private SinhVienTableModel sinhModel;
private SinhVienView1 sinhVienView1;
public SinhVienController1(SinhVienTableModel sinhModel, SinhVienView1 sinhVienView1) {
	this.sinhModel = sinhModel;
	this.sinhVienView1 = sinhVienView1;
}
public void showSinhVienView() {
	this.sinhVienView1.showSinhVien(sinhModel);
}
}
