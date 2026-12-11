public class SachGiaoKhoa extends Sach{
    private String tinhTrangMoiCu;

    public SachGiaoKhoa(String maSach, String tenSach, String tacGia,
                        int namXuatBan, double donGia, int soLuong,String tinhTrangMoiCu)
    {

        super(maSach, tenSach, tacGia, namXuatBan, donGia, soLuong);
        this.tinhTrangMoiCu = tinhTrangMoiCu;
    }

    public String getTinhTrangMoiCu() {
        return tinhTrangMoiCu;
    }

    @Override
    public double tinhThanhTien() {
        return donGia * soLuong;
    }

    @Override
    public void inSach() {
        super.inSach();
        System.out.println("Tình trạng: " + tinhTrangMoiCu);
    }
}
