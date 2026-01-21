package model;

public abstract class SanPham {
    protected String maSP;
    protected String tenSP;
    protected double giaNhap;

    public SanPham(String maSP, String tenSP, double giaNhap) {
        if (giaNhap < 0) throw new IllegalArgumentException("Giá nhập >= 0");
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.giaNhap = giaNhap;
    }

    public String getMaSP() { return maSP; }
    public String getTenSP() { return tenSP; }
    public double getGiaNhap() { return giaNhap; }

    public abstract double tinhGiaBan();
    public abstract String getLoai();
}
