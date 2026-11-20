import java.util.Scanner;

public class Sachthamkhao extends Sach{
    private double Thue;

    public Sachthamkhao(){super();}

    public double getThue() {return Thue;}
    public void setThue(double thue) {Thue = thue;}

    public Sachthamkhao(String Masach, String Ngaynhap, double Dongia, int Soluong ,String Nhaxuatban,double Thue)
    {
        super(Masach, Ngaynhap, Dongia, Soluong, Nhaxuatban);
        this.Thue = Thue;

    }

    @Override
    public void Nhapsach() {
        Scanner sc = new Scanner(System.in);

        super.Nhapsach();
        System.out.print("Nhap thue:");
        Thue = Double.parseDouble(sc.nextLine());
    }

    @Override
    public double Tinhthanhtien() {
        return getSoluong() * getDongia() +Thue;
    }

    @Override
    public void Insach() {
        System.out.println("\n===== SÁCH THAM KHẢO =====");
        super.Insach();
        System.out.println("Thue :" +Thue );
        System.out.println("Thanh tien :" +Tinhthanhtien());
    }
}
