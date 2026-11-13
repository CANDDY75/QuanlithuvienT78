import java.time.Year;

public class SACH {
    private String masach;
    private String tieude;
    private String tacgia;
    private int namxuatban;
    private int soluong;

    public SACH(String masach ,String tieude, String tacgia, int namxuatban, int soluong)
    {
        this.masach = masach;
        this.tieude = tieude;
        this.tacgia = tacgia;

        setnamxuatban(namxuatban);
        setsoluong(soluong);
    }

    public String getmasach() {return masach; }
    public void setmasach(String masach) {this.masach = masach; }

    public String gettieude() {return tieude;}
    public void settieude(String tieude) {this.tieude = tieude;}

    public String gettacgia() {return tacgia;    }
    public void settacgia(String tacgia) {this.tacgia = tacgia;}

    public int getNamXuatBan() {return namxuatban;}

    public void setnamxuatban(int namxuatban) {
        int currentYear = Year.now().getValue();

        if (namxuatban > 0 && namxuatban <= currentYear) {
            this.namxuatban = namxuatban;
        }
        else {
            System.out.println("Nam xuat ban khong hop le!");
        }
    }

    public int getSoLuong() {return soluong;}
    public void setsoluong(int soluong) {
        if (soluong >= 0) {
            this.soluong = soluong;
        }
        else {
            System.out.println("So luong khong duoc am!");
        }
    }


    void Xuat(){
        System.out.println("Ma sach :" +masach);
        System.out.println("Tieu de : "+tieude);
        System.out.println("Tac gia :" +tacgia);
        System.out.println("Nam xuat ban :" +namxuatban);
        System.out.println("So luong :" +soluong);
    }
}


