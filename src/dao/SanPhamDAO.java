package dao;

import model.*;
import java.sql.*;
import java.util.*;

public class SanPhamDAO {

    public static List<SanPham> getAll() throws Exception {
        List<SanPham> list = new ArrayList<>();
        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM sanpham");

        while (rs.next()) {
            String ma = rs.getString("maSP");
            String ten = rs.getString("tenSP");
            double gia = rs.getDouble("giaNhap");
            String loai = rs.getString("loai");
            double ts = rs.getDouble("thongSo");

            SanPham sp = loai.equals("Đồ uống")
                    ? new DoUong(ma, ten, gia, ts)
                    : new ThucPham(ma, ten, gia, (int) ts);

            list.add(sp);
        }
        conn.close();
        return list;
    }

    public static void insert(SanPham sp) throws Exception {
        String sql = "INSERT INTO sanpham VALUES (?,?,?,?,?)";
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, sp.getMaSP());
        ps.setString(2, sp.getTenSP());
        ps.setDouble(3, sp.getGiaNhap());
        ps.setString(4, sp.getLoai());
        ps.setDouble(5, sp instanceof DoUong
                ? ((DoUong) sp).getDungTich()
                : ((ThucPham) sp).getHanSuDung());

        ps.executeUpdate();
        conn.close();
    }

    public static void update(SanPham sp) throws Exception {
        String sql = "UPDATE sanpham SET tenSP=?, giaNhap=?, loai=?, thongSo=? WHERE maSP=?";
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, sp.getTenSP());
        ps.setDouble(2, sp.getGiaNhap());
        ps.setString(3, sp.getLoai());
        ps.setDouble(4, sp instanceof DoUong
                ? ((DoUong) sp).getDungTich()
                : ((ThucPham) sp).getHanSuDung());
        ps.setString(5, sp.getMaSP());

        ps.executeUpdate();
        conn.close();
    }

    public static void delete(String maSP) throws Exception {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps =
                conn.prepareStatement("DELETE FROM sanpham WHERE maSP=?");
        ps.setString(1, maSP);
        ps.executeUpdate();
        conn.close();
    }

    public static List<SanPham> search(String key) throws Exception {
        List<SanPham> list = new ArrayList<>();
        Connection conn = DBConnection.getConnection();
        String sql = "SELECT * FROM sanpham WHERE maSP LIKE ? OR tenSP LIKE ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, "%" + key + "%");
        ps.setString(2, "%" + key + "%");

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            String loai = rs.getString("loai");
            SanPham sp = loai.equals("Đồ uống")
                    ? new DoUong(
                    rs.getString("maSP"),
                    rs.getString("tenSP"),
                    rs.getDouble("giaNhap"),
                    rs.getDouble("thongSo"))
                    : new ThucPham(
                    rs.getString("maSP"),
                    rs.getString("tenSP"),
                    rs.getDouble("giaNhap"),
                    (int) rs.getDouble("thongSo"));
            list.add(sp);
        }
        conn.close();
        return list;
    }
}
