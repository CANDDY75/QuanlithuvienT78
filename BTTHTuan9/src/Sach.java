import java.util.Scanner;

public class Sach {
        private String Masach;
        private String Ngaynhap;
        private double    Dongia;
        private int     Soluong;
        private String Nhaxuatban;

        public String getMasach() {return Masach;}
        public void setMasach(String masach) {Masach = masach;}

        public String getNgaynhap() {return Ngaynhap;}
        public void setNgaynhap(String ngaynhap) {Ngaynhap = ngaynhap;}

        public double getDongia() {return Dongia;}
        public void setDongia(double dongia) {Dongia = dongia;}

        public int getSoluong() {return Soluong;}
        public void setSoluong(int soluong) {Soluong = soluong;}

        public String getNhaxuatban() {return Nhaxuatban;}
        public void setNhaxuatban(String nhaxuatban) {Nhaxuatban = nhaxuatban;}

        public Sach(){
            //khong doi
        }
        public Sach(String Masach, String Ngaynhap, double Dongia, int Soluong ,String Nhaxuatban)
        {
            this.Masach = Masach;
            this.Ngaynhap = Ngaynhap;
            this.Dongia = Dongia;
            this.Soluong = Soluong;
            this.Nhaxuatban = Nhaxuatban;
        }
        public void Nhapsach(){
            Scanner sc = new Scanner(System.in);

            System.out.print("Nhap ma sach:");
            Masach = sc.nextLine();

            System.out.print("Ngay nhap:");
            Ngaynhap = sc.nextLine();

            System.out.print("Nhap don gia:");
            Dongia = Double.parseDouble(sc.nextLine());

            System.out.print("Nhap so luong:");
            Soluong = Integer.parseInt(sc.nextLine());

            System.out.print("Nhap nha xuat ban:");
            Nhaxuatban = sc.nextLine();
        }

        public double Tinhthanhtien() {
            return Soluong * Dongia;
        }

        public void Insach(){
            System.out.println("Ma sach:" +Masach);
            System.out.println("Ngay nhap:" +Ngaynhap);
            System.out.println("Don gia:" +Dongia);
            System.out.println("So luong:" +Soluong);
            System.out.println("Nha xuat ban:" +Nhaxuatban);

        }
}


