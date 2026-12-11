import java.util.ArrayList;
import java.util.Scanner;

public class DSSach {
    Scanner sc = new Scanner(System.in);

    ArrayList<Sach> danhSach = new ArrayList<>();

    // 1. Thêm đối tượng Sach đã được tạo sẵn
    public void themSach(Sach s) {
        danhSach.add(s);
        System.out.println("Đã thêm sách thành công!");
    }

    // 2. Tạo và thêm sách tham khảo
    public void themSach(String maSach, String tenSach, String tacGia,
                         int namXuatBan, double donGia, int soLuong,
                         double thue) {

        SachThamKhao stk = new SachThamKhao(
                maSach, tenSach, tacGia,
                namXuatBan, donGia, soLuong, thue
        );

        danhSach.add(stk);
        System.out.println("Đã thêm sách tham khảo!");
    }

    // 3. Tạo và thêm sách giáo khoa
    public void themSach(String maSach, String tenSach, String tacGia,
                         int namXuatBan, double donGia, int soLuong,
                         String tinhTrangMoiCu) {

        SachGiaoKhoa sgk = new SachGiaoKhoa(
                maSach, tenSach, tacGia,
                namXuatBan, donGia, soLuong, tinhTrangMoiCu
        );

        danhSach.add(sgk);
        System.out.println("Đã thêm sách giáo khoa!");
    }

    // Xuất danh sách sách
    public void xuatDanhSach() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sách sách trống!");
        } else {
            for (Sach s : danhSach) {
                System.out.println("----------------------");
                s.inSach();
                System.out.println("Thành tiền: " + s.tinhThanhTien());
            }
        }
    }

    // Xóa sách
    public void xoaSach() {
        System.out.print("Nhập mã sách cần xóa: ");
        String ma = sc.nextLine();

        boolean timThay = false;

        for (int i = 0; i < danhSach.size(); i++) {
            if (danhSach.get(i).getMaSach().equals(ma)) {
                danhSach.remove(i);
                timThay = true;
                System.out.println("Đã xóa sách!");
                break;
            }
        }

        if (!timThay) {
            System.out.println("Không tìm thấy sách!");
        }
    }

    // Tính tổng tiền tất cả sách
    public void tinhTongTien() {
        double tongTien = 0;

        for (Sach s : danhSach) {
            tongTien = tongTien + s.tinhThanhTien();
        }
        System.out.println("----------------------");
        System.out.println("Tổng tiền tất cả sách: " + tongTien);
    }
}
