package codeptit;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

/*
Bài này chú ý công thức tính số tiền giảm giá và phí phục vụ phòng:
    Tiền phòng = đơn giá ngày * số ngày ở tính tiền ( != số ngày ở thực tế nếu = 0 thì tính là 1, ngược lại thì = nhau)
    Giảm giá (tính trên tiền phòng thôi) = tiền phòng * phí phục vụ
    Tổng phí phục vụ = (tiền phòng - giảm giá) * số ngày ở tính tiền
    Thành tiền = tiền phòng - giảm giá + tổng phí phục vụ
    
Xử lý trường hợp số ngày ở chưa đủ 1 ngày thì:
    Vẫn phải in ra số ngày ở thực tế là 0
    Các công thức tính chi phí tính trên số ngày ở tính tiền = 1
 */

public class J07047 {
    public static class Phong{
        private String loai,ten;
        private double dongiangay, phiphucvu;

        public Phong(String s) {
            String[] tok = s.split("\\s+");
            this.loai = tok[0];
            this.ten = tok[1];
            this.phiphucvu = Double.parseDouble(tok[3]);
            this.dongiangay = Double.parseDouble(tok[2]);
        }

        public String getLoai() {
            return loai;
        }

        public void setLoai(String loai) {
            this.loai = loai;
        }

        public String getTen() {
            return ten;
        }

        public void setTen(String ten) {
            this.ten = ten;
        }

        public double getDongiangay() {
            return dongiangay;
        }

        public void setDongiangay(double dongiangay) {
            this.dongiangay = dongiangay;
        }

        public double getPhiphucvu() {
            return phiphucvu;
        }

        public void setPhiphucvu(double phiphucvu) {
            this.phiphucvu = phiphucvu;
        }

        public String toString(){
            return loai + " " + ten + " " + dongiangay + " " + phiphucvu;
        }
    }
    public static class KhachHang{
        private String mkh,ten,mphong,loai;
        private double tongphiphucvu,giamgia,thanhtien,dongiangay,phiphucvu;
        private long songayothucte,songayotinhtien;
        private static int cnt = 0;
        public KhachHang(String x, String y, String z, String t){
            this.mkh = String.format("KH%02d",++cnt);
            this.ten = x;
            this.mphong = y;
            this.loai = String.valueOf(y.charAt(2));

            DateTimeFormatter form = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate start = LocalDate.parse(z,form);
            LocalDate end = LocalDate.parse(t,form);

            this.songayothucte = ChronoUnit.DAYS.between(start,end);
            if(this.songayothucte == 0) this.songayotinhtien = 1;
            else this.songayotinhtien = this.songayothucte;
        }

        public String getMkh() {
            return mkh;
        }

        public void setMkh(String mkh) {
            this.mkh = mkh;
        }

        public String getTen() {
            return ten;
        }

        public void setTen(String ten) {
            this.ten = ten;
        }

        public String getMphong() {
            return mphong;
        }

        public void setMphong(String mphong) {
            this.mphong = mphong;
        }

        public String getLoai() {
            return loai;
        }

        public void setLoai(String loai) {
            this.loai = loai;
        }

        public double getTongphiphucvu() {
            return tongphiphucvu;
        }

        public void setTongphiphucvu(double tongphiphucvu) {
            this.tongphiphucvu = tongphiphucvu;
        }

        public double getGiamgia() {
            return giamgia;
        }

        public void setGiamgia() {
            double tongtien = this.songayotinhtien * this.dongiangay;
            if(this.songayotinhtien > 30){
                this.giamgia = tongtien * 6 / 100;
            } else if(this.songayotinhtien >= 20){
                this.giamgia = tongtien * 4 / 100;
            } else if(this.songayotinhtien >= 10){
                this.giamgia = tongtien * 2 / 100;
            } else{
                this.giamgia = 0;
            }
        }

        public double getThanhtien() {
            return thanhtien;
        }

        public void setThanhtien() {
            this.thanhtien = this.songayotinhtien * this.dongiangay + this.tongphiphucvu - this.giamgia;
        }

        public double getDongiangay() {
            return dongiangay;
        }

        public void setDongiangay(double dongiangay) {
            this.dongiangay = dongiangay;
        }

        public double getPhiphucvu() {
            return phiphucvu;
        }

        public void setPhiphucvu(double phiphucvu) {
            this.phiphucvu = phiphucvu;
        }

        public long getSongayotinhtien() {
            return songayotinhtien;
        }

        public void setSongayotinhtien(long songayo) {
            this.songayotinhtien = songayo;
        }

        public String toString(){
            return mkh + " " + ten + " " + mphong + " " + songayothucte + " " + String.format("%.2f",thanhtien);
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("DATA.in"));
        //Scanner sc = new Scanner(new File("C:/Users/LENOVO/OneDrive/Source_Code/OOP/Java/src/codeptit/t1.txt"));

        int n = Integer.parseInt(sc.nextLine());
        ArrayList<Phong> a = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            a.add(new Phong(sc.nextLine()));
        }

        int m = Integer.parseInt(sc.nextLine());
        ArrayList<KhachHang> b = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            b.add(new KhachHang(sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine()));
        }

        for (KhachHang khachHang : b) {
            for (Phong phong : a) {
                if(phong.getLoai().equals(khachHang.getLoai())){
                    khachHang.setDongiangay(phong.getDongiangay());
                    khachHang.setPhiphucvu(phong.getPhiphucvu());
                    khachHang.setGiamgia();
                    khachHang.setTongphiphucvu(khachHang.getPhiphucvu() * (khachHang.getDongiangay() * khachHang.getSongayotinhtien() - khachHang.getGiamgia()));
                    khachHang.setThanhtien();
                    break;
                }
            }
        }

        b.sort(Comparator.comparing(KhachHang::getSongayotinhtien, Comparator.reverseOrder()));
        b.forEach(System.out::println);
    }
}
