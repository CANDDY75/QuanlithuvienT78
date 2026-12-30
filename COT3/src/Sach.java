public abstract class Sach implements ITinhTien {
    protected String maSach;
    protected String ngayNhap;
    protected int namXuatBan;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;

    public Sach(String maSach, String ngayNhap, int namXuatBan,
                double donGia, int soLuong, String nhaXuatBan) {

        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.namXuatBan = namXuatBan;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }

    public abstract double tinhThanhTien();

    @Override
    public String toString() {
        return "Ma sach: " + maSach
                + ", Ngay nhap: " + ngayNhap
                + ", Nam xuat ban: " + namXuatBan
                + ", Don gia: " + donGia
                + ", So luong: " + soLuong
                + ", Nha xuat ban: " + nhaXuatBan;
    }
}
