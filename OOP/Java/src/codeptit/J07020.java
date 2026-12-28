package codeptit;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class J07020 {
    public static class KhachHang{
        private String mkh,tkh,gtinh,ns,dchi;
        private static int cnt = 0;

        public KhachHang(String x, String y, String z, String t){
            this.mkh = String.format("KH%03d", ++cnt);
            this.tkh = x;
            this.gtinh = y;
            this.ns = z;
            this.dchi = t;
        }

        public String getTkh() {
            return tkh;
        }

        public void setTkh(String tkh) {
            this.tkh = tkh;
        }

        public String getGtinh() {
            return gtinh;
        }

        public void setGtinh(String gtinh) {
            this.gtinh = gtinh;
        }

        public String getNs() {
            return ns;
        }

        public void setNs(String ns) {
            this.ns = ns;
        }

        public String getDchi() {
            return dchi;
        }

        public void setDchi(String dchi) {
            this.dchi = dchi;
        }


        public String getMkh() {
            return mkh;
        }

        public void setMkh(String mkh) {
            this.mkh = mkh;
        }
    }
    public static class MatHang{
        private String mmh,tmh,dvi;
        private long giamua,giaban;
        private static int cnt = 0;

        public MatHang(String x, String y, long z, long t){
            this.mmh = String.format("MH%03d",++cnt);
            this.tmh = x;
            this.dvi = y;
            this.giamua = z;
            this.giaban = t;
        }

        public String getMmh() {
            return mmh;
        }

        public void setMmh(String mmh) {
            this.mmh = mmh;
        }

        public String getTmh() {
            return tmh;
        }

        public void setTmh(String tmh) {
            this.tmh = tmh;
        }

        public String getDvi() {
            return dvi;
        }

        public void setDvi(String dvi) {
            this.dvi = dvi;
        }

        public long getGiamua() {
            return giamua;
        }

        public void setGiamua(long giamua) {
            this.giamua = giamua;
        }

        public long getGiaban() {
            return giaban;
        }

        public void setGiaban(long giaban) {
            this.giaban = giaban;
        }
    }
    public static class HoaDon{
        private String mhd,mmh,mkh,tkh,dchi,tmh,dvi;
        private long sl,giamua,giaban,thanhtien;
        private static int cnt = 0;

        public HoaDon(String s){
            String[] tok = s.split("\\s+");
            this.mhd = String.format("HD%03d",++cnt);
            this.mkh = tok[0];
            this.mmh = tok[1];
            this.sl = Long.parseLong(tok[2]);
        }

        public String getMhd() {
            return mhd;
        }

        public void setMhd(String mhd) {
            this.mhd = mhd;
        }

        public String getMmh() {
            return mmh;
        }

        public void setMmh(String mmh) {
            this.mmh = mmh;
        }

        public String getMkh() {
            return mkh;
        }

        public void setMkh(String mkh) {
            this.mkh = mkh;
        }

        public String getTkh() {
            return tkh;
        }

        public void setTkh(String tkh) {
            this.tkh = tkh;
        }

        public String getDchi() {
            return dchi;
        }

        public void setDchi(String dchi) {
            this.dchi = dchi;
        }

        public String getTmh() {
            return tmh;
        }

        public void setTmh(String tmh) {
            this.tmh = tmh;
        }

        public String getDvi() {
            return dvi;
        }

        public void setDvi(String dvi) {
            this.dvi = dvi;
        }

        public long getSl() {
            return sl;
        }

        public void setSl(long sl) {
            this.sl = sl;
        }

        public long getGiamua() {
            return giamua;
        }

        public void setGiamua(long giamua) {
            this.giamua = giamua;
        }

        public long getGiaban() {
            return giaban;
        }

        public void setGiaban(long giaban) {
            this.giaban = giaban;
        }

        public long getThanhtien() {
            return thanhtien;
        }

        public void setThanhtien(long thanhtien) {
            this.thanhtien = thanhtien;
        }

        @Override
        public String toString() {
            return mhd + " " + tkh + " " + dchi + " " + tmh + " " + dvi + " " + giamua + " " + giaban + " " + sl + " " + thanhtien;
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner sc1 = new Scanner(new File("KH.in"));
        Scanner sc2 = new Scanner(new File("MH.in"));
        Scanner sc3 = new Scanner(new File("HD.in"));

//        Scanner sc1 = new Scanner(new File("C:/Users/LENOVO/OneDrive/Source_Code/OOP/Java/src/codeptit/t1.txt"));
//        Scanner sc2 = new Scanner(new File("C:/Users/LENOVO/OneDrive/Source_Code/OOP/Java/src/codeptit/t2.txt"));
//        Scanner sc3 = new Scanner(new File("C:/Users/LENOVO/OneDrive/Source_Code/OOP/Java/src/codeptit/t3.txt"));

        ArrayList<KhachHang> a = new ArrayList<>();
        int n = Integer.parseInt(sc1.nextLine());
        for (int i = 0; i < n; i++) {
            a.add(new KhachHang(sc1.nextLine(),sc1.nextLine(),sc1.nextLine(),sc1.nextLine()));
        }

        ArrayList<MatHang> b = new ArrayList<>();
        int m = Integer.parseInt(sc2.nextLine());
        for (int i = 0; i < m; i++) {
            b.add(new MatHang(sc2.nextLine(),sc2.nextLine(),Long.parseLong(sc2.nextLine()),Long.parseLong(sc2.nextLine())));
        }

        ArrayList<HoaDon> c = new ArrayList<>();
        int k = Integer.parseInt(sc3.nextLine());
        for (int i = 0; i < k; i++) {
            c.add(new HoaDon(sc3.nextLine()));
        }

        for (HoaDon hoaDon : c) {
            for (KhachHang khachHang : a) {
                if(khachHang.getMkh().equals(hoaDon.getMkh())){
                    hoaDon.setTkh(khachHang.getTkh());
                    hoaDon.setDchi(khachHang.getDchi());
                    break;
                }
            }

            for (MatHang matHang : b) {
                if(matHang.getMmh().equals(hoaDon.getMmh())){
                    hoaDon.setTmh(matHang.getTmh());
                    hoaDon.setDvi(matHang.getDvi());
                    hoaDon.setGiamua(matHang.getGiamua());
                    hoaDon.setGiaban(matHang.getGiaban());
                    hoaDon.setThanhtien(hoaDon.getSl() * hoaDon.getGiaban());
                    break;
                }
            }
        }

        for (HoaDon hoaDon : c) {
            System.out.println(hoaDon);
        }
    }
}
