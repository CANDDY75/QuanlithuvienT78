public class SachThamKhao extends Sach{
    private double thue;

    public SachThamKhao(String maSach, String tenSach, String tacGia,
                        int namXuatBan, double donGia, int soLuong,double thue)
    {

        super(maSach, tenSach, tacGia, namXuatBan, donGia, soLuong);
        this.thue = thue;
    }

    public double getThue() {
        return thue;
    }

    @Override
    public double tinhThanhTien() {
        return donGia * soLuong;
    }

    @Override
    public void inSach() {
        super.inSach();
        System.out.println("Thuế: " + thue);
    }
}
