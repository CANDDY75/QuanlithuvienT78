public class Sach {
    private String maSach ;
    private String ngayNhap ;
    private String nhaXuatBan;
    private int namXuatBan;
    private int soLuong;
    private double donGia;

    public Sach() { }

    public Sach(String maSach, String ngayNhap,String nhaXuatBan, int namXuatBan,
                double donGia, int soLuong ) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.nhaXuatBan = nhaXuatBan;
        this.namXuatBan = namXuatBan;
        this.donGia = donGia;
        this.soLuong = soLuong;

    }

    public String getMaSach() {
        return maSach; }
    public void setMaSach(String maSach) {
        this.maSach = maSach; }

    public String getNgayNhap() {
        return ngayNhap; }
    public void setNgayNhap(String ngayNhap) {
        this.ngayNhap = ngayNhap; }

    public int getNamXuatBan() {
        return namXuatBan; }
    public void setNamXuatBan(int namXuatBan) {
        this.namXuatBan = namXuatBan; }

    public double getDonGia() {
        return donGia; }
    public void setDonGia(double donGia) {
        this.donGia = donGia; }

    public int getSoLuong() {
        return soLuong; }
    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong; }

    public String getNhaXuatBan() {
        return nhaXuatBan; }
    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan; }

    public void hienThiThongTin() {
        System.out.println("Ma sach: " + maSach);
        System.out.println("Ngay nhap: " + ngayNhap);
        System.out.println("Nam xuat ban: " + namXuatBan);
        System.out.println("Don gia: " + donGia);
        System.out.println("So luong: " + soLuong);
        System.out.println("Nha xuat ban: " + nhaXuatBan);
    }
}

