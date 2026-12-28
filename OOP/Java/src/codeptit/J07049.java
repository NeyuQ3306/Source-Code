package codeptit;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class J07049 {
    public static class SanPham{
        private String msp,tsp;
        private long giaban,baohanh;

        public SanPham(String x, String y, long z, long t){
            this.msp = x;
            this.tsp = y;
            this.giaban = z;
            this.baohanh = t;
        }

        public String getMsp() {
            return msp;
        }

        public void setMsp(String msp) {
            this.msp = msp;
        }

        public String getTsp() {
            return tsp;
        }

        public void setTsp(String tsp) {
            this.tsp = tsp;
        }

        public long getGiaban() {
            return giaban;
        }

        public void setGiaban(long giaban) {
            this.giaban = giaban;
        }

        public long getBaohanh() {
            return baohanh;
        }

        public void setBaohanh(long baohanh) {
            this.baohanh = baohanh;
        }
    }
    public static class KhachHang{
        private static int cnt = 0;
        private String mkh,tkh,dchi,msp,ngayhethanbaohanh,ngaymua;
        private long slm,giaban,thanhtien,baohanh;

        public KhachHang(String x, String y, String z, long t, String u){
            this.mkh = String.format("KH%02d",++cnt);
            this.tkh = x;
            this.dchi = y;
            this.msp = z;
            this.slm = t;
            this.ngaymua = u;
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

        public String getMsp() {
            return msp;
        }

        public void setMsp(String msp) {
            this.msp = msp;
        }

        public String getNgayhethanbaohanh() {
            String[] tok = this.ngayhethanbaohanh.split("/");
            return tok[2] + tok[1] + tok[0];
        }

        public void setNgayhethanbaohanh() {
            DateTimeFormatter form = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate ngaymua = LocalDate.parse(this.ngaymua,form);
            LocalDate ngayhethanbaohanh = ngaymua.plusMonths(this.baohanh);

            this.ngayhethanbaohanh = ngayhethanbaohanh.format(form);
        }

        public long getSlm() {
            return slm;
        }

        public void setSlm(long slm) {
            this.slm = slm;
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

        public void setThanhtien() {
            this.thanhtien = this.giaban * this.slm;
        }

        public long getBaohanh() {
            return baohanh;
        }

        public void setBaohanh(long baohanh) {
            this.baohanh = baohanh;
        }

        public String toString(){
            return mkh + " " + tkh + " " + dchi + " " + msp + " " + thanhtien + " " + ngayhethanbaohanh;
        }
    }

    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(new File("MUAHANG.in"));
        //Scanner sc = new Scanner(new File("C:/Users/LENOVO/OneDrive/Source_Code/OOP/Java/src/codeptit/t1.txt"));
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<SanPham> a = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            a.add(new SanPham(sc.nextLine(),sc.nextLine(),Long.parseLong(sc.nextLine()),Long.parseLong(sc.nextLine())));
        }

        int m = Integer.parseInt(sc.nextLine());
        ArrayList<KhachHang> b = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            b.add(new KhachHang(sc.nextLine(),sc.nextLine(),sc.nextLine(),Long.parseLong(sc.nextLine()),sc.nextLine()));
        }

        for (KhachHang khachHang : b) {
            for (SanPham sanPham : a) {
                if(sanPham.getMsp().equals(khachHang.getMsp())){
                    khachHang.setGiaban(sanPham.getGiaban());
                    khachHang.setBaohanh(sanPham.getBaohanh());
                    khachHang.setThanhtien();
                    khachHang.setNgayhethanbaohanh();
                }
            }
        }

        b.sort(Comparator.comparing(KhachHang::getNgayhethanbaohanh));
        for (KhachHang khachHang : b) {
            System.out.println(khachHang);
        }
    }
}
