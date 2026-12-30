import java.util.Scanner;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();

        int chon = -1;

        do {
            System.out.println("\n========== QUAN LY SACH ==========");
            System.out.println("1. Them sach");
            System.out.println("2. Hien thi danh sach");
            System.out.println("3. Tim sach");
            System.out.println("4. Sua sach");
            System.out.println("5. Xoa sach");
            System.out.println("6. Thong ke tien");
            System.out.println("7. Trung binh don gia sach tham khao");
            System.out.println("8. Xuat SGK theo NXB");
            System.out.println("9. Ghi file SACH.TXT");
            System.out.println("10. Doc file SACH.TXT");
            System.out.println("0. Thoat");

            System.out.print("Nhap lua chon: ");

            try {
                chon = Integer.parseInt(sc.nextLine());

                switch (chon) {

                    case 1:
                        System.out.println("1. Sach giao khoa");
                        System.out.println("2. Sach tham khao");
                        System.out.print("Chon loai sach: ");

                        int loai = Integer.parseInt(sc.nextLine());

                        System.out.print("Ma sach: ");
                        String ma = sc.nextLine();

                        System.out.print("Ngay nhap: ");
                        String ngay = sc.nextLine();

                        System.out.print("Nam xuat ban: ");
                        int nam = Integer.parseInt(sc.nextLine());

                        System.out.print("Don gia: ");
                        double gia = Double.parseDouble(sc.nextLine());

                        System.out.print("So luong: ");
                        int sl = Integer.parseInt(sc.nextLine());

                        System.out.print("Nha xuat ban: ");
                        String nxb = sc.nextLine();

                        if (loai == 1) {

                            System.out.print("Tinh trang (moi/cu): ");
                            String tinhTrang = sc.nextLine();

                            ds.them(new SachGiaoKhoa(
                                    ma, ngay, nam, gia, sl, nxb, tinhTrang));

                        } else if (loai == 2) {

                            System.out.print("Thue: ");
                            double thue = Double.parseDouble(sc.nextLine());

                            ds.them(new SachThamKhao(
                                    ma, ngay, nam, gia, sl, nxb, thue));

                        } else {
                            System.out.println("Loai sach khong hop le!");
                        }

                        break;

                    case 2:
                        ds.hienThi();
                        break;

                    case 3:
                        System.out.print("Nhap ma sach can tim: ");
                        System.out.println(ds.tim(sc.nextLine()));
                        break;

                    case 4:
                        System.out.print("Nhap ma sach can sua: ");
                        String maSua = sc.nextLine();

                        System.out.print("Don gia moi: ");
                        double giaMoi = Double.parseDouble(sc.nextLine());

                        System.out.print("So luong moi: ");
                        int slMoi = Integer.parseInt(sc.nextLine());

                        ds.sua(maSua, giaMoi, slMoi);
                        break;

                    case 5:
                        System.out.print("Nhap ma sach can xoa: ");
                        ds.xoa(sc.nextLine());
                        break;

                    case 6:
                        System.out.println("Tong tien SGK: " + ds.tongTienSGK());
                        System.out.println("Tong tien STK: " + ds.tongTienSTK());
                        System.out.println("Tong tien tat ca: " + ds.tongTienTatCa());
                        break;

                    case 7:
                        System.out.println("Trung binh don gia STK: "
                                + ds.trungBinhDonGiaThamKhao());
                        break;

                    case 8:
                        System.out.print("Nhap ten NXB: ");
                        ds.xuatSGKTheoNXB(sc.nextLine());
                        break;

                    case 9:
                        ds.ghiFile("SACH.TXT");
                        System.out.println("Ghi file thanh cong!");
                        break;

                    case 10:
                        ds.docFile("SACH.TXT");
                        System.out.println("Doc file thanh cong!");
                        break;

                    case 0:
                        System.out.println("Ket thuc chuong trinh!");
                        break;

                    default:
                        System.out.println("Lua chon khong hop le!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap dung kieu du lieu!");

            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Loi: " + e.getMessage());

            } catch (IOException e) {
                System.out.println("Loi doc ghi file: " + e.getMessage());
            }

        } while (chon != 0);

        sc.close();
    }
}