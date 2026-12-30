public class Main {
    public static void main(String[] args) {
        Sach s = new Sach("S001", "12/10/2026","NXB Giao Duc" ,
                2024, 50000, 10);
        s.hienThiThongTin();

        System.out.println("\n Ma sach: " + s.getMaSach());
        s.setDonGia(55000);
        System.out.println("Don gia sau khi sua: " + s.getDonGia());
    }
}