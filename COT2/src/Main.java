import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // Tao danh sach sach
        ArrayList<Sach> ds = new ArrayList<>();

        // Tao sach giao khoa
        SachGiaoKhoa sgk1 = new SachGiaoKhoa(
                "SGK01", "12/10/2026", 2024,
                50000, 10, "NXB Giao Duc", "moi");

        SachGiaoKhoa sgk2 = new SachGiaoKhoa(
                "SGK02", "13/10/2026", 2023,
                40000, 5, "NXB Tre", "cu");

        // Tao sach tham khao
        SachThamKhao stk1 = new SachThamKhao(
                "STK01", "14/10/2026", 2025,
                80000, 5, "NXB Giao Duc", 10000);

        SachThamKhao stk2 = new SachThamKhao(
                "STK02", "15/10/2026", 2024,
                60000, 3, "NXB Kim Dong", 5000);

        // Them sach vao danh sach
        ds.add(sgk1);
        ds.add(sgk2);
        ds.add(stk1);
        ds.add(stk2);

        // Hien thi danh sach sach
        System.out.println("DANH SACH SACH");
        double tongTien = 0;
        for (Sach s : ds) {
            System.out.println(s);
            tongTien = tongTien + s.tinhThanhTien();
        }

        // Hien thi tong tien
        System.out.println("\nTong tien tat ca sach: " + tongTien);
    }
}