import java.util.ArrayList;

public class DSSach {

    // Danh sach quan ly sach
    private ArrayList<Sach> danhSach = new ArrayList<>();

    // 1. Kiem tra du lieu
    private void kiemTra(Sach s) {
        if (s == null) {
            throw new IllegalArgumentException("Sach khong duoc rong!");
        }

        if (s.maSach == null || s.maSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma sach khong duoc de trong!");
        }

        if (s.namXuatBan <= 0 || s.namXuatBan > 2026) {
            throw new IllegalArgumentException("Nam xuat ban khong hop le!");
        }

        if (s.soLuong < 0) {
            throw new IllegalArgumentException("So luong khong hop le!");
        }

        if (s.donGia < 0) {
            throw new IllegalArgumentException("Don gia khong hop le!");
        }
    }

    // 2. Them sach
    public void them(Sach s) {
        kiemTra(s);

        for (Sach x : danhSach) {
            if (x.maSach.equalsIgnoreCase(s.maSach)) {
                throw new IllegalArgumentException("Ma sach da ton tai!");
            }
        }

        danhSach.add(s);
        System.out.println("Them sach thanh cong!");
    }

    // 3. Tim sach theo ma
    public Sach tim(String ma) {
        for (Sach s : danhSach) {
            if (s.maSach.equalsIgnoreCase(ma)) {
                return s;
            }
        }

        throw new IllegalArgumentException("Khong tim thay sach!");
    }

    // 4. Sua sach
    public void sua(String ma, double giaMoi, int soLuongMoi) {
        Sach s = tim(ma);

        if (giaMoi < 0 || soLuongMoi < 0) {
            throw new IllegalArgumentException("Gia va so luong khong hop le!");
        }

        s.donGia = giaMoi;
        s.soLuong = soLuongMoi;
        System.out.println("Sua sach thanh cong!");
    }

    // 5. Xoa sach
    public void xoa(String ma) {
        Sach s = tim(ma);
        danhSach.remove(s);
        System.out.println("Xoa sach thanh cong!");
    }

    // 6. Hien thi danh sach
    public void hienThi() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach sach rong!");
            return;
        }

        for (Sach s : danhSach) {
            System.out.println(s);
        }
    }

    // 7. Tinh tong tien sach giao khoa
    public double tongTienSGK() {
        double tong = 0;

        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                tong = tong + s.tinhThanhTien();
            }
        }

        return tong;
    }

    // 8. Tinh tong tien sach tham khao
    public double tongTienSTK() {
        double tong = 0;

        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tong = tong + s.tinhThanhTien();
            }
        }

        return tong;
    }

    // 9. Tinh tong tien tat ca sach
    public double tongTienTatCa() {
        double tong = 0;

        for (Sach s : danhSach) {
            tong = tong + s.tinhThanhTien();
        }

        return tong;
    }

    // 10. Tinh trung binh don gia sach tham khao
    public double trungBinhDonGiaThamKhao() {
        double tong = 0;
        int dem = 0;

        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tong = tong + s.donGia;
                dem++;
            }
        }

        if (dem == 0) {
            throw new IllegalStateException("Chua co sach tham khao!");
        }

        return tong / dem;
    }

    // 11. Xuat sach giao khoa theo nha xuat ban
    public void xuatSGKTheoNXB(String nxb) {
        boolean timThay = false;

        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa && s.nhaXuatBan.equalsIgnoreCase(nxb)) {
                System.out.println(s);
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong tim thay sach giao khoa cua NXB nay!");
        }
    }
}