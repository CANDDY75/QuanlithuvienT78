import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        DSSach ds = new DSSach();

        int luaChon;

        do {
            System.out.println("\n========== QUAN LY SACH THU VIEN ==========");
            System.out.println("1. Nhap sach giao khoa");
            System.out.println("2. Nhap sach tham khao");
            System.out.println("3. Xuat danh sach sach");
            System.out.println("4. Tinh tong tien tat ca sach");
            System.out.println("5. Thoat");

            System.out.print("Nhap lua chon: ");
            luaChon = Integer.parseInt(sc.nextLine());

            switch (luaChon) {

                case 1:
                    System.out.print("Nhap ma sach: ");
                    String maSGK = sc.nextLine();

                    System.out.print("Nhap ten sach: ");
                    String tenSGK = sc.nextLine();

                    System.out.print("Nhap tac gia: ");
                    String tgSGK = sc.nextLine();

                    System.out.print("Nhap nam xuat ban: ");
                    int namSGK = Integer.parseInt(sc.nextLine());

                    System.out.print("Nhap don gia: ");
                    double giaSGK = Double.parseDouble(sc.nextLine());

                    System.out.print("Nhap so luong: ");
                    int slSGK = Integer.parseInt(sc.nextLine());

                    System.out.print("Nhap tinh trang moi/cu: ");
                    String tinhTrang = sc.nextLine();

                    ds.themSach(maSGK, tenSGK, tgSGK,
                            namSGK, giaSGK, slSGK, tinhTrang);
                    break;

                case 2:
                    System.out.print("Nhap ma sach: ");
                    String maSTK = sc.nextLine();

                    System.out.print("Nhap ten sach: ");
                    String tenSTK = sc.nextLine();

                    System.out.print("Nhap tac gia: ");
                    String tgSTK = sc.nextLine();

                    System.out.print("Nhap nam xuat ban: ");
                    int namSTK = Integer.parseInt(sc.nextLine());

                    System.out.print("Nhap don gia: ");
                    double giaSTK = Double.parseDouble(sc.nextLine());

                    System.out.print("Nhap so luong: ");
                    int slSTK = Integer.parseInt(sc.nextLine());

                    System.out.print("Nhap thue: ");
                    double thue = Double.parseDouble(sc.nextLine());

                    ds.themSach(maSTK, tenSTK, tgSTK,
                            namSTK, giaSTK, slSTK, thue);
                    break;

                case 3:
                    ds.xuatDanhSach();
                    break;

                case 4:
                    ds.tinhTongTien();
                    break;

                case 5:
                    System.out.println("Ket thuc chuong trinh!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } while (luaChon != 5);

        sc.close();
    }
}