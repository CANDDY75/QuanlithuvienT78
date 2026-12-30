public class Main {
    public static void main(String[] args) {

        DSSach ds = new DSSach();

        try {
            // Them sach giao khoa
            ds.them(new SachGiaoKhoa(
                    "G01", "01/10/2026", 2024,
                    20000, 10, "NXB Giao Duc", "moi"));

            ds.them(new SachGiaoKhoa(
                    "G02", "02/10/2026", 2022,
                    30000, 5, "NXB Tre", "cu"));

            // Them sach tham khao
            ds.them(new SachThamKhao(
                    "T01", "03/10/2026", 2025,
                    50000, 3, "NXB Giao Duc", 10000));

            ds.them(new SachThamKhao(
                    "T02", "04/10/2026", 2024,
                    60000, 2, "NXB Kim Dong", 5000));

            // Hien thi danh sach
            System.out.println("\nDANH SACH SACH");
            ds.hienThi();

            // Thong ke
            System.out.println("\nTONG TIEN SACH GIAO KHOA: "+ ds.tongTienSGK());

            System.out.println("TONG TIEN SACH THAM KHAO: "+ ds.tongTienSTK());

            System.out.println("TONG TIEN TAT CA SACH: "+ ds.tongTienTatCa());

            System.out.println("TRUNG BINH DON GIA SACH THAM KHAO: "+ ds.trungBinhDonGiaThamKhao());

            // Xuat sach giao khoa theo NXB
            System.out.println("\nSACH GIAO KHOA CUA NXB GIAO DUC");
            ds.xuatSGKTheoNXB("NXB Giao Duc");

            // Tim sach
            System.out.println("\nTIM SACH G01");
            System.out.println(ds.tim("G01"));

            // Sua sach
            System.out.println("\nSUA SACH G01");
            ds.sua("G01", 25000, 8);

            // Xoa sach
            System.out.println("\nXOA SACH T02");
            ds.xoa("T02");

            // Hien thi lai
            System.out.println("\nDANH SACH SAU KHI SUA VA XOA");
            ds.hienThi();

        }
        catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }
}