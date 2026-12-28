package codeptit;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class J07028 {
    public static class MonHoc{
        private String mmh,tmh;

        public MonHoc(String s) {
            String[] tok = s.split("\\s+");
            this.mmh = tok[0];
            this.tmh = tok[1];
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
    }
    public static class GiangVien{
        private String mgv,tgv;
        private double tonggio;

        public GiangVien(String s) {
            this.mgv = s.substring(0,4);
            this.tgv = s.substring(4);
        }

        public String getMgv() {
            return mgv;
        }

        public void setMgv(String mgv) {
            this.mgv = mgv;
        }

        public String getTgv() {
            return tgv;
        }

        public void setTgv(String tgv) {
            this.tgv = tgv;
        }

        public double getTonggio() {
            return tonggio;
        }

        public void setTonggio(double tonggio) {
            this.tonggio = tonggio;
        }

        public String toString(){
            return tgv + " " + String.format("%.2f",tonggio);
        }
    }
    public static class GioChuan{
        private String mgv,mmh;
        private double giochuan;

        public GioChuan(String s) {
            String[] tok = s.split("\\s+");
            this.mgv = tok[0];
            this.mmh = tok[1];
            this.giochuan = Double.parseDouble(tok[2]);
        }

        public String getMgv() {
            return mgv;
        }

        public void setMgv(String mgv) {
            this.mgv = mgv;
        }

        public String getMmh() {
            return mmh;
        }

        public void setMmh(String mmh) {
            this.mmh = mmh;
        }


        public double getGiochuan() {
            return giochuan;
        }

        public void setGiochuan(double giochuan) {
            this.giochuan = giochuan;
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner sc1 = new Scanner(new File("MONHOC.in"));
        Scanner sc2 = new Scanner(new File("GIANGVIEN.in"));
        Scanner sc3 = new Scanner(new File("GIOCHUAN.in"));

//        Scanner sc1 = new Scanner(new File("C:/Users/LENOVO/OneDrive/Source_Code/OOP/Java/src/codeptit/t1.txt"));
//        Scanner sc2 = new Scanner(new File("C:/Users/LENOVO/OneDrive/Source_Code/OOP/Java/src/codeptit/t2.txt"));
//        Scanner sc3 = new Scanner(new File("C:/Users/LENOVO/OneDrive/Source_Code/OOP/Java/src/codeptit/t3.txt"));

        ArrayList<MonHoc> a = new ArrayList<>();
        int n = Integer.parseInt(sc1.nextLine());
        for (int i = 0; i < n; i++) {
            a.add(new MonHoc(sc1.nextLine()));
        }

        ArrayList<GiangVien> b = new ArrayList<>();
        int m = Integer.parseInt(sc2.nextLine());
        for (int i = 0; i < m; i++) {
            b.add(new GiangVien(sc2.nextLine()));
        }

        ArrayList<GioChuan> c = new ArrayList<>();
        int k = Integer.parseInt(sc3.nextLine());
        for (int i = 0; i < k; i++) {
            c.add(new GioChuan(sc3.nextLine()));
        }

        for (GioChuan gioChuan : c) {
            for (GiangVien giangVien : b) {
                if(giangVien.getMgv().equals(gioChuan.getMgv())){
                    giangVien.setTonggio(giangVien.getTonggio() + gioChuan.getGiochuan());
                    break;
                }
            }
        }

        b.forEach(System.out::println);
    }
}
