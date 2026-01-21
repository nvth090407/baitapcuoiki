package ui;

import dao.SanPhamDAO;
import model.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class QuanLySanPhamUI extends JFrame {

    JTextField txtMa, txtTen, txtGia, txtThongSo, txtTim;
    JComboBox<String> cboLoai;
    JTable table;
    DefaultTableModel model;

    public QuanLySanPhamUI() {
        setTitle("Quản lý sản phẩm cửa hàng tiện lợi");
        setSize(800, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ==== FORM ====
        JPanel form = new JPanel(new GridLayout(5,2,5,5));
        txtMa = new JTextField();
        txtTen = new JTextField();
        txtGia = new JTextField();
        txtThongSo = new JTextField();
        cboLoai = new JComboBox<>(new String[]{"Đồ uống", "Thực phẩm"});

        form.add(new JLabel("Mã SP")); form.add(txtMa);
        form.add(new JLabel("Tên SP")); form.add(txtTen);
        form.add(new JLabel("Giá nhập")); form.add(txtGia);
        form.add(new JLabel("Loại")); form.add(cboLoai);
        form.add(new JLabel("Dung tích / HSD")); form.add(txtThongSo);

        // ==== BUTTON ====
        JPanel btnPanel = new JPanel();
        JButton btnThem = new JButton("Thêm");
        JButton btnSua = new JButton("Sửa");
        JButton btnXoa = new JButton("Xóa");
        JButton btnMoi = new JButton("Làm mới");
        btnPanel.add(btnThem);
        btnPanel.add(btnSua);
        btnPanel.add(btnXoa);
        btnPanel.add(btnMoi);

        // ==== TABLE ====
        model = new DefaultTableModel(
                new String[]{"Mã", "Tên", "Giá nhập", "Loại", "Thông số"}, 0);
        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        // ==== SEARCH ====
        JPanel search = new JPanel();
        txtTim = new JTextField(15);
        JButton btnTim = new JButton("Tìm");
        search.add(new JLabel("Tìm kiếm:"));
        search.add(txtTim);
        search.add(btnTim);

        add(form, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);
        add(search, BorderLayout.WEST);

        loadTable();

        // ==== EVENTS ====
        btnThem.addActionListener(e -> them());
        btnSua.addActionListener(e -> sua());
        btnXoa.addActionListener(e -> xoa());
        btnMoi.addActionListener(e -> lamMoi());
        btnTim.addActionListener(e -> tim());
        table.getSelectionModel().addListSelectionListener(e -> fillForm());
    }

    private void loadTable() {
        try {
            model.setRowCount(0);
            for (SanPham sp : SanPhamDAO.getAll()) {
                model.addRow(new Object[]{
                        sp.getMaSP(), sp.getTenSP(),
                        sp.getGiaNhap(), sp.getLoai(),
                        sp instanceof DoUong
                                ? ((DoUong) sp).getDungTich()
                                : ((ThucPham) sp).getHanSuDung()
                });
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    private SanPham getForm() {
        return cboLoai.getSelectedIndex() == 0
                ? new DoUong(txtMa.getText(), txtTen.getText(),
                Double.parseDouble(txtGia.getText()),
                Double.parseDouble(txtThongSo.getText()))
                : new ThucPham(txtMa.getText(), txtTen.getText(),
                Double.parseDouble(txtGia.getText()),
                Integer.parseInt(txtThongSo.getText()));
    }

    private void them() {
        try {
            SanPhamDAO.insert(getForm());
            loadTable();
        } catch (Exception e) { JOptionPane.showMessageDialog(this, e.getMessage()); }
    }

    private void sua() {
        try {
            SanPhamDAO.update(getForm());
            loadTable();
        } catch (Exception e) { JOptionPane.showMessageDialog(this, e.getMessage()); }
    }

    private void xoa() {
        try {
            SanPhamDAO.delete(txtMa.getText());
            loadTable();
        } catch (Exception e) { JOptionPane.showMessageDialog(this, e.getMessage()); }
    }

    private void tim() {
        try {
            model.setRowCount(0);
            for (SanPham sp : SanPhamDAO.search(txtTim.getText())) {
                model.addRow(new Object[]{
                        sp.getMaSP(), sp.getTenSP(),
                        sp.getGiaNhap(), sp.getLoai(),
                        sp instanceof DoUong
                                ? ((DoUong) sp).getDungTich()
                                : ((ThucPham) sp).getHanSuDung()
                });
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void lamMoi() {
        txtMa.setText("");
        txtTen.setText("");
        txtGia.setText("");
        txtThongSo.setText("");
        loadTable();
    }

    private void fillForm() {
        int r = table.getSelectedRow();
        if (r >= 0) {
            txtMa.setText(model.getValueAt(r, 0).toString());
            txtTen.setText(model.getValueAt(r, 1).toString());
            txtGia.setText(model.getValueAt(r, 2).toString());
            cboLoai.setSelectedItem(model.getValueAt(r, 3).toString());
            txtThongSo.setText(model.getValueAt(r, 4).toString());
        }
    }
}
