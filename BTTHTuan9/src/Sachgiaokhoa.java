import java.util.Scanner;

public class Sachgiaokhoa extends Sach {
    private String Trangthai;

    public String getTrangthai() {return Trangthai;}
    public void setTrangthai(String trangthai) {Trangthai = trangthai;}

    public Sachgiaokhoa(){super();}

    public Sachgiaokhoa(String Masach, String Ngaynhap, double Dongia, int Soluong ,String Nhaxuatban,String Trangthai)
    {
        super(Masach, Ngaynhap, Dongia, Soluong, Nhaxuatban);
        this.Trangthai = Trangthai;
    }

    @Override
    public void Nhapsach() {
        Scanner sc=new Scanner(System.in);

        super.Nhapsach();
        System.out.print("Nhap trang thai:");
        Trangthai = sc.nextLine();
    }

    @Override
    public double Tinhthanhtien() {
        if (Trangthai.equalsIgnoreCase("moi")){
            return getSoluong() * getDongia();
        }
        else {
            return getSoluong() * getDongia() *0.5;
        }
    }

    public void Insach() {
        System.out.println("\n=====Sach giao khoa=====");
        super.Insach();
        System.out.println("Trang thai:" +Trangthai);
        System.out.println("Thanh tien :"+Tinhthanhtien());
    }
}


