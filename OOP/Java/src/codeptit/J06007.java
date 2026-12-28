package codeptit;

import java.util.ArrayList;
import java.util.Scanner;

public class J06007 {
    public static class MonHoc{
        private String mmh,tmh;
        public MonHoc(String s){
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

        public GiangVien(String s){
            this.mgv = s.substring(0,4);
            this.tgv = s.substring(4).trim();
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
            return tgv + " " + String.format("%.2f", tonggio);
        }
    }
    public static class HocPhan{
        private String mgv,mmh;
        private double giochuan;

        public HocPhan(String s){
            String[] tok = s.split("\\s+");
            this.mgv = tok[0];
            this.mmh = tok[1];
            this.giochuan = Double.parseDouble(tok[2]);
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

        public String getMgv() {
            return mgv;
        }

        public void setMgv(String mgv) {
            this.mgv = mgv;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<MonHoc> a = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            a.add(new MonHoc(sc.nextLine()));
        }

        int m = Integer.parseInt(sc.nextLine());
        ArrayList<GiangVien> b = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            b.add(new GiangVien(sc.nextLine()));
        }

        int k = Integer.parseInt(sc.nextLine());
        ArrayList<HocPhan> c = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            c.add(new HocPhan(sc.nextLine()));
        }

        for (GiangVien giangVien : b) {
            for (HocPhan hocPhan : c) {
                if(hocPhan.getMgv().equals(giangVien.getMgv())){
                    giangVien.setTonggio(giangVien.getTonggio() + hocPhan.getGiochuan());
                }
            }
        }

        for (GiangVien giangVien : b) {
            System.out.println(giangVien);
        }
    }
}
