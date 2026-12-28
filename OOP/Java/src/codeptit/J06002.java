package codeptit;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class J06002 {
    public static class SanPham{
        private String maloai,tensp;
        private double gialoai1,gialoai2;

        public SanPham(String maloai, String tensp, double gialoai1, double gialoai2) {
            this.maloai = maloai;
            this.tensp = tensp;
            this.gialoai1 = gialoai1;
            this.gialoai2 = gialoai2;
        }

        public String getMaloai() {
            return maloai;
        }

        public void setMaloai(String maloai) {
            this.maloai = maloai;
        }

        public String getTensp() {
            return tensp;
        }

        public void setTensp(String tensp) {
            this.tensp = tensp;
        }

        public double getGialoai1() {
            return gialoai1;
        }

        public void setGialoai1(double gialoai1) {
            this.gialoai1 = gialoai1;
        }

        public double getGialoai2() {
            return gialoai2;
        }

        public void setGialoai2(double gialoai2) {
            this.gialoai2 = gialoai2;
        }
    }
    public static class HoaDon{
        private String mhd,maloai,loaisp,tensp;
        private double gia,giamgia,thanhtien,sl;
        private static int cnt = 0;

        public HoaDon(String s){
            String[] tok = s.split("\\s+");
            this.mhd = tok[0] + String.format("-%03d",++cnt);
            this.maloai = tok[0].substring(0,2);
            this.loaisp = String.valueOf(tok[0].charAt(2));
            this.sl = Double.parseDouble(tok[1]);
        }

        public String getMhd() {
            return mhd;
        }

        public void setMhd(String mhd) {
            this.mhd = mhd;
        }

        public String getMaloai() {
            return maloai;
        }

        public void setMaloai(String maloai) {
            this.maloai = maloai;
        }

        public String getLoaisp() {
            return loaisp;
        }

        public void setLoaisp(String loaisp) {
            this.loaisp = loaisp;
        }

        public double getGia() {
            return gia;
        }

        public void setGia(double gia) {
            this.gia = gia;
        }

        public double getGiamgia() {
            return giamgia;
        }

        public void setGiamgia() {
            double tong = this.sl * this.gia;
            if(this.sl >= 150){
                this.giamgia = (tong * 50) / 100;
            } else if(this.sl >= 100){
                this.giamgia = (tong * 30) / 100;
            } else if(this.sl >= 50){
                this.giamgia = (tong * 15) / 100;
            } else{
                this.giamgia = 0;
            }
        }

        public double getThanhtien() {
            return thanhtien;
        }

        public void setThanhtien() {
            this.thanhtien = this.gia * this.sl - this.giamgia;
        }

        public double getSl() {
            return sl;
        }

        public void setSl(double sl) {
            this.sl = sl;
        }

        public String getTensp() {
            return tensp;
        }

        public void setTensp(String tensp) {
            this.tensp = tensp;
        }

        public String toString(){
            return mhd + " " + tensp + " " + String.format("%.0f %.0f", giamgia, thanhtien);
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<SanPham> a = new ArrayList<>();
        ArrayList<HoaDon> b = new ArrayList<>();

        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            a.add(new SanPham(sc.nextLine(),sc.nextLine(),Double.parseDouble(sc.nextLine()),Double.parseDouble(sc.nextLine())));
        }

        int m = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < m; i++) {
            b.add(new HoaDon(sc.nextLine()));
        }

        for (HoaDon hoaDon : b) {
            for (SanPham sanPham : a) {
                if(sanPham.getMaloai().equals(hoaDon.getMaloai())){
                    if(hoaDon.getLoaisp().equals("1")){
                        hoaDon.setGia(sanPham.getGialoai1());
                    } else{
                        hoaDon.setGia(sanPham.getGialoai2());
                    }
                    hoaDon.setTensp(sanPham.getTensp());
                    hoaDon.setGiamgia();
                    hoaDon.setThanhtien();
                }
            }
        }

        b.sort(Comparator.comparing(HoaDon::getThanhtien,Comparator.reverseOrder()));
        for (HoaDon hoaDon : b) {
            System.out.println(hoaDon);
        }
    }
}
