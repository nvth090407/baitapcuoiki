package model;

public class DoUong extends SanPham {

    private double dungTich;

    public DoUong(String maSP, String tenSP, double giaNhap, double dungTich) {
        super(maSP, tenSP, giaNhap);
        this.dungTich = dungTich;
    }

    public double getDungTich() {
        return dungTich;
    }

    @Override
    public double tinhGiaBan() {
        return giaNhap * 1.3;
    }

    @Override
    public String getLoai() {
        return "Đồ uống";
    }
}
