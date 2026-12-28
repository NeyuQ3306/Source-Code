package codeptit;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class J06006 {
    public static class KhachHang{
        private String mkh,tenkh,gtinh,ns,diachi;
        private static int cnt = 0;

        public KhachHang(String tenkh, String gtinh, String ns, String diachi) {
            this.tenkh = tenkh;
            this.gtinh = gtinh;
            this.ns = ns;
            this.diachi = diachi;
            this.mkh = String.format("KH%03d",++cnt);
        }

        public String getMkh() {
            return mkh;
        }

        public void setMkh(String mkh) {
            this.mkh = mkh;
        }

        public String getTenkh() {
            return tenkh;
        }

        public void setTenkh(String tenkh) {
            this.tenkh = tenkh;
        }

        public String getGtinh() {
            return gtinh;
        }

        public void setGtinh(String gtinh) {
            this.gtinh = gtinh;
        }

        public String getDiachi() {
            return diachi;
        }

        public void setDiachi(String diachi) {
            this.diachi = diachi;
        }

        public String getNs() {
            return ns;
        }

        public void setNs(String ns) {
            this.ns = ns;
        }
    }
    public static class MatHang{
        private String mmh,tmh,dvi;
        private long giamua,giaban;
        private static int cnt = 0;

        public MatHang(String tmh, String dvi, long giamua, long giaban) {
            this.tmh = tmh;
            this.dvi = dvi;
            this.giamua = giamua;
            this.giaban = giaban;
            this.mmh = String.format("MH%03d",++cnt);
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
        private String mhd,mkh,mmh,tkh,diachi,tmh,dvi;
        private long sl,giamua,giaban,thanhtien,loinhuan;
        private static int cnt = 0;

        public HoaDon(String s){
            String[] tok = s.split("\\s+");
            this.mkh = tok[0];
            this.mmh = tok[1];
            this.sl = Long.parseLong(tok[2]);
            this.mhd = String.format("HD%03d",++cnt);
        }

        public String getMhd() {
            return mhd;
        }

        public void setMhd(String mhd) {
            this.mhd = mhd;
        }

        public String getMkh() {
            return mkh;
        }

        public void setMkh(String mkh) {
            this.mkh = mkh;
        }

        public String getMmh() {
            return mmh;
        }

        public void setMmh(String mmh) {
            this.mmh = mmh;
        }

        public long getSl() {
            return sl;
        }

        public void setSl(long sl) {
            this.sl = sl;
        }

        public String getTkh() {
            return tkh;
        }

        public void setTkh(String tkh) {
            this.tkh = tkh;
        }

        public String getDiachi() {
            return diachi;
        }

        public void setDiachi(String diachi) {
            this.diachi = diachi;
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

        public long getThanhtien() {
            return thanhtien;
        }

        public void setThanhtien(long thanhtien) {
            this.thanhtien = thanhtien;
        }

        public long getLoinhuan() {
            return loinhuan;
        }

        public void setLoinhuan(long loinhuan) {
            this.loinhuan = loinhuan;
        }

        public String toString(){
            return mhd + " " + tkh + " " + diachi + " " + tmh + " " + sl + " " + thanhtien + " " + loinhuan;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<KhachHang> a = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            a.add(new KhachHang(sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine()));
        }

        int m = Integer.parseInt(sc.nextLine());
        ArrayList<MatHang> b = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            b.add(new MatHang(sc.nextLine(),sc.nextLine(),Long.parseLong(sc.nextLine()),Long.parseLong(sc.nextLine())));
        }

        int k = Integer.parseInt(sc.nextLine());
        ArrayList<HoaDon> c = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            c.add(new HoaDon(sc.nextLine()));
        }

        for (HoaDon hoaDon : c) {
            for (MatHang matHang : b) {
                if(matHang.getMmh().equals(hoaDon.getMmh())){
                    hoaDon.setTmh(matHang.getTmh());
                    hoaDon.setDvi(matHang.getDvi());
                    hoaDon.setGiamua(matHang.getGiamua());
                    hoaDon.setGiaban(matHang.getGiaban());
                    hoaDon.setThanhtien(hoaDon.getSl() * hoaDon.getGiaban());
                    hoaDon.setLoinhuan(hoaDon.getThanhtien() - hoaDon.getGiamua() * hoaDon.getSl());
                    break;
                }
            }

            for (KhachHang khachHang : a) {
                if(khachHang.getMkh().equals(hoaDon.getMkh())){
                    hoaDon.setTkh(khachHang.getTenkh());
                    hoaDon.setDiachi(khachHang.getDiachi());
                    break;
                }
            }
        }

        c.sort(Comparator.comparing(HoaDon::getLoinhuan,Comparator.reverseOrder()));
        for (HoaDon hoaDon : c) {
            System.out.println(hoaDon);
        }
    }
}
