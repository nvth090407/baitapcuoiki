package model;

public class ThucPham extends SanPham {

    private int hanSuDung;

    public ThucPham(String maSP, String tenSP, double giaNhap, int hanSuDung) {
        super(maSP, tenSP, giaNhap);
        this.hanSuDung = hanSuDung;
    }

    public int getHanSuDung() {
        return hanSuDung;
    }

    @Override
    public double tinhGiaBan() {
        return giaNhap * 1.25;
    }

    @Override
    public String getLoai() {
        return "Thực phẩm";
    }
}
