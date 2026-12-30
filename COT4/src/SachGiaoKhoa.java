public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa(String maSach, String ngayNhap, int namXuatBan,
                        double donGia, int soLuong, String nhaXuatBan, String tinhTrang){

        super(maSach, ngayNhap, namXuatBan,donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    @Override
    public double tinhThanhTien() {
        if ("moi".equalsIgnoreCase(tinhTrang))
            return soLuong * donGia;
        else {
            return soLuong * donGia * 0.5;
        }
    }

    @Override
    public String toString() {
        return "SACH GIAO KHOA: " + super.toString()
                + ", Tinh trang: " + tinhTrang
                + ", Thanh tien: " + tinhThanhTien();
    }
}
