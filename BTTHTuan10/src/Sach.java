import java.util.Scanner;

public abstract class Sach implements IThanhtien {
    protected String maSach;
    protected String tenSach;
    protected String tacGia;
    protected int namXuatBan;
    protected double donGia;
    protected int soLuong;

    // Hàm khởi tạo
    public Sach(String maSach, String tenSach, String tacGia,
                int namXuatBan, double donGia, int soLuong) {

        this.maSach = maSach;
        this.tenSach = tenSach;
        this.tacGia = tacGia;
        this.namXuatBan = namXuatBan;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    // Nhập thông tin sách
    public void nhapThongTin() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập mã sách: ");
        maSach = sc.nextLine();

        System.out.print("Nhập tên sách: ");
        tenSach = sc.nextLine();

        System.out.print("Nhập tác giả: ");
        tacGia = sc.nextLine();

        System.out.print("Nhập năm xuất bản: ");
        namXuatBan = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập đơn giá: ");
        donGia = Double.parseDouble(sc.nextLine());

        System.out.print("Nhập số lượng: ");
        soLuong = Integer.parseInt(sc.nextLine());
    }

    // In thông tin sách
    public void inSach() {
        System.out.println("Mã sách: " + maSach);
        System.out.println("Tên sách: " + tenSach);
        System.out.println("Tác giả: " + tacGia);
        System.out.println("Năm xuất bản: " + namXuatBan);
        System.out.println("Đơn giá: " + donGia);
        System.out.println("Số lượng: " + soLuong);
    }

    public String getMaSach() {
        return maSach;
    }

    public abstract double tinhThanhTien();
}
