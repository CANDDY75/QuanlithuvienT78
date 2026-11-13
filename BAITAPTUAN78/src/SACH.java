public class SACH {
    String masach;
    String tieude;
    String tacgia;
    int namxuatban;
    int soluong;

    SACH(String masach ,String tieude, String tacgia, int namxuatban, int soluong){
        this.masach = masach;
        this.tieude = tieude;
        this.tacgia = tacgia;
        this.namxuatban = namxuatban;
        this.soluong = soluong;
    }

    void Xuat(){
        System.out.println("Ma sach :" +masach);
        System.out.println("Tieu de : "+tieude);
        System.out.println("Tac gia :" +tacgia);
        System.out.println("Nam xuat ban :" +namxuatban);
        System.out.println("So luong :" +soluong);
    }
}


