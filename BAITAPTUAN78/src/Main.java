import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        ArrayList<SACH> danhsachsach = new ArrayList<>();

        int Luachon;

        do{
            System.out.println("\n===== QUAN LY SACH THU VIEN =====" );
            System.out.println("1.Them sach ");
            System.out.println("2.Hien thi danh sach ");
            System.out.println("3.Tim sach ");
            System.out.println("4.Xoa sach ");
            System.out.println("5.Thoat");
            System.out.print("Nhap lua chon :");

            Luachon= Integer.parseInt(sc.nextLine());

            switch (Luachon){
                case 1:
                    System.out.print("Nhap ma sach: ");
                    String masach = sc.nextLine();

                    System.out.print("Tieu de sach : ");
                    String tieude = sc.nextLine();

                    System.out.print("Tac gia : ");
                    String tacgia = sc.nextLine();

                    System.out.print("Nam xuat ban :");
                    int namxuatban = Integer.parseInt(sc.nextLine());

                    System.out.print("So luong:");
                    int soluong = Integer.parseInt(sc.nextLine());

                    SACH s = new SACH(masach, tieude ,tacgia,namxuatban,soluong);

                    danhsachsach.add(s);

                    System.out.println("Them sach thanh cong");
                    break;

                case 2:
                    if (danhsachsach.isEmpty()){
                        System.out.println("\n Danh sach rong");
                    }
                    else{
                        System.out.println("\n Danh sach sach :");
                        for(SACH sach : danhsachsach){
                            sach.Xuat();
                        }
                    }
                    break;
                case 3:
                    System.out.print("Nhap ma sach can tim:" );
                    String macantim = sc.nextLine();

                    boolean timthay = false;

                    for(SACH sach : danhsachsach){
                        if(sach.masach.equals(macantim)){
                            System.out.println("Tim thay sach \n");
                            sach.Xuat();
                            timthay = true;
                            break;
                        }
                    }
                    if(!timthay){
                        System.out.println("\n Khong tim thay sach");
                    }
                    break;

                case 4:
                    System.out.print("Nhap ma sach can xoa :");
                    String macanxoa = sc.nextLine();

                    boolean daxoa = false;

                    for( int i = 0; i < danhsachsach.size(); i++ ){
                        if(danhsachsach.get(i).masach.equals(macanxoa)){
                            danhsachsach.remove(i);
                            daxoa = true;
                            System.out.println("\n Xoa thanh cong");
                            break;
                        }
                    }
                    if(!daxoa){
                        System.out.println("\n Khong tim thay sach");
                    }
                    break;

                case 5:
                    System.out.println("\n Ket thuc chuong trinh");
                    break;
                default:
                    System.out.println("\n Lua chon khong hop le !!!");
            }
        }while (Luachon !=5);

        sc.close();
    }
}