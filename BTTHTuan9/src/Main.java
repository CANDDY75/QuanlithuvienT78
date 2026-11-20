import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Sach> danhSach = new ArrayList<>();

        int luaChon;

        do {
            System.out.println("\n========== QUAN LY SACH THU VIEN ==========");
            System.out.println("1. Nhap sach giao khoa");
            System.out.println("2. Nhap sach tham khao");
            System.out.println("3. Xuat danh sach sach");
            System.out.println("4. Tinh tong tien sach giao khoa");
            System.out.println("5. Tinh tong tien sach tham khao");
            System.out.println("6. Tinh trung binh don gia sach tham khao");
            System.out.println("7. Xuat sach giao khoa cua nha xuat ban X");
            System.out.println("8. Thoat");

            System.out.print("Nhap lua chon: ");
            luaChon = Integer.parseInt(sc.nextLine());

            switch (luaChon) {
                case 1:
                    Sachgiaokhoa sgk = new Sachgiaokhoa();
                    sgk.Nhapsach();
                    danhSach.add(sgk);

                    System.out.println("Da them sach giao khoa!");
                    break;

                case 2:
                    Sachthamkhao stk = new Sachthamkhao();
                    stk.Nhapsach();
                    danhSach.add(stk);

                    System.out.println("Da them sach tham khao!");
                    break;

                case 3:
                    if (danhSach.isEmpty()) {
                        System.out.println("Danh sach sach trong!");
                    }
                    else {
                        for (Sach s : danhSach) {
                            s.Insach();
                        }
                    }
                    break;

                case 4:
                    double tongSGK = 0;

                    for (Sach s : danhSach) {
                        if (s instanceof Sachgiaokhoa) {
                            tongSGK = tongSGK + s.Tinhthanhtien();
                        }
                    }

                    System.out.println("Tong tien sach giao khoa: " + tongSGK);
                    break;

                case 5:
                    double tongSTK = 0;

                    for (Sach s : danhSach) {
                        if (s instanceof Sachthamkhao) {
                            tongSTK = tongSTK + s.Tinhthanhtien();
                        }
                    }

                    System.out.println("Tong tien sach tham khao: " + tongSTK);
                    break;

                case 6:
                    double tongDonGia = 0;
                    int dem = 0;

                    for (Sach s : danhSach) {
                        if (s instanceof Sachthamkhao) {
                            tongDonGia = tongDonGia + s.getDongia();
                            dem++;
                        }
                    }

                    if (dem == 0) {
                        System.out.println("Chua co sach tham khao!");
                    }
                    else {
                        double trungBinh = tongDonGia / dem;

                        System.out.println("Trung binh don gia sach tham khao: "+ trungBinh);
                    }
                    break;

                case 7:
                    boolean timThay = false;

                    for (Sach s : danhSach) {
                        if (s instanceof Sachgiaokhoa
                                && s.getNhaxuatban().equalsIgnoreCase("X")) {

                            s.Insach();
                            timThay = true;
                        }
                    }

                    if (!timThay) {
                        System.out.println("Khong co sach giao khoa cua nha xuat ban X!");
                    }
                    break;

                case 8:
                    System.out.println("Ket thuc chuong trinh!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } while (luaChon != 8);

        sc.close();
    }
}