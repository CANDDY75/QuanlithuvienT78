public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, String ngayNhap, int namXuatBan,
                        double donGia, int soLuong, String nhaXuatBan, double thue){

        super(maSach, ngayNhap, namXuatBan,donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }

    public double getThue() {
        return thue;
    }

    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }

    @Override
    public String toString() {
        return "SACH THAM KHAO: " + super.toString()
                + ", Thue: " + thue
                + ", Thanh tien: " + tinhThanhTien();
    }
}
