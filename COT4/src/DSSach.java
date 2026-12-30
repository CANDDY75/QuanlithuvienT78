import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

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
        if (s instanceof SachGiaoKhoa) {
            SachGiaoKhoa g = (SachGiaoKhoa) s;
            if (!"moi".equalsIgnoreCase(g.getTinhTrang())
                    && !"cu".equalsIgnoreCase(g.getTinhTrang())) {
                throw new IllegalArgumentException("Tinh trang sach khong hop le (chi nhap moi/cu)!");
            }
        }
        if (s instanceof SachThamKhao) {
            SachThamKhao t = (SachThamKhao) s;
            if (t.getThue() < 0) {
                throw new IllegalArgumentException("Thue khong hop le!");
            }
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
            if (s.maSach.equalsIgnoreCase(ma))
                return s;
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
            if (s instanceof SachGiaoKhoa)
                tong = tong + s.tinhThanhTien();

        }

        return tong;
    }

    // 8. Tinh tong tien sach tham khao
    public double tongTienSTK() {
        double tong = 0;

        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao)
                tong = tong + s.tinhThanhTien();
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
            if (s instanceof SachGiaoKhoa
                    && s.nhaXuatBan.equalsIgnoreCase(nxb)) {

                System.out.println(s);
                timThay = true;
            }
        }

        if (!timThay) {
            System.out.println("Khong tim thay sach giao khoa cua NXB nay!");
        }
    }
    // Ghi danh sach sach vao file
    public void ghiFile(String tenFile) throws IOException {

        BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile));

        try {
            for (Sach s : danhSach) {

                String dong;

                if (s instanceof SachGiaoKhoa) {

                    SachGiaoKhoa g = (SachGiaoKhoa) s;

                    dong = "SGK|" + s.maSach + "|"
                            + s.ngayNhap + "|"
                            + s.namXuatBan + "|"
                            + s.donGia + "|"
                            + s.soLuong + "|"
                            + s.nhaXuatBan + "|"
                            + g.getTinhTrang();

                } else {

                    SachThamKhao t = (SachThamKhao) s;

                    dong = "STK|" + s.maSach + "|"
                            + s.ngayNhap + "|"
                            + s.namXuatBan + "|"
                            + s.donGia + "|"
                            + s.soLuong + "|"
                            + s.nhaXuatBan + "|"
                            + t.getThue();
                }

                bw.write(dong);
                bw.newLine();
            }

        } finally {
            bw.close();
        }
    }
    // Doc danh sach sach tu file
    public void docFile(String tenFile) throws IOException {
        ArrayList<Sach> tam = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(tenFile));

        try {
            String dong;
            while ((dong = br.readLine()) != null) {
                if (dong.trim().isEmpty()) {
                    continue;
                }

                String[] a = dong.split("\\|");
                if (a.length != 8) {
                    throw new IllegalArgumentException("Dong file sai dinh dang!");
                }

                String ma = a[1];
                String ngay = a[2];
                int nam = Integer.parseInt(a[3]);
                double gia = Double.parseDouble(a[4]);
                int sl = Integer.parseInt(a[5]);
                String nxb = a[6];

                Sach s;
                if (a[0].equals("SGK")) {
                    s = new SachGiaoKhoa(ma, ngay, nam, gia, sl, nxb, a[7]);
                } else if (a[0].equals("STK")) {
                    double thue = Double.parseDouble(a[7]);
                    s = new SachThamKhao(ma, ngay, nam, gia, sl, nxb, thue);
                } else {
                    throw new IllegalArgumentException("Loai sach khong hop le!");
                }

                kiemTra(s);

                for (Sach x : tam) {
                    if (x.maSach.equalsIgnoreCase(s.maSach)) {
                        throw new IllegalArgumentException("Ma sach bi trung!");
                    }
                }

                tam.add(s);
            }
        } finally {
            br.close();
        }

        danhSach.clear();
        danhSach.addAll(tam);
    }
}