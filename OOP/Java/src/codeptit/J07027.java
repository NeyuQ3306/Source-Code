package codeptit;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class J07027 {
    public static class SinhVien{
        private String msv, ten, sdt;
        public SinhVien(String x, String y, String z){
            this.msv = x;
            this.ten = y;
            this.sdt = z;
        }

        public String getMsv() {
            return msv;
        }

        public void setMsv(String msv) {
            this.msv = msv;
        }

        public String getTen() {
            return ten;
        }

        public void setTen(String ten) {
            this.ten = ten;
        }

        public String getSdt() {
            return sdt;
        }

        public void setSdt(String sdt) {
            this.sdt = sdt;
        }
    }
    public static class BaiTap{
        private String detai;
        private int stt;
        private static int cnt = 0;

        public BaiTap(String s){
            this.stt = ++cnt;
            this.detai = s;
        }

        public String getDetai() {
            return detai;
        }

        public void setDetai(String detai) {
            this.detai = detai;
        }

        public int getStt() {
            return stt;
        }

        public void setStt(int stt) {
            this.stt = stt;
        }
    }
    public static class Nhom{
        private String msv,ten,sdt,detai;
        private int stt;

        public Nhom(String s){
            String[] tok = s.split("\\s+");
            this.msv = tok[0];
            this.stt = Integer.parseInt(tok[1]);
        }

        public String getMsv() {
            return msv;
        }

        public void setMsv(String msv) {
            this.msv = msv;
        }

        public String getTen() {
            return ten;
        }

        public void setTen(String ten) {
            this.ten = ten;
        }

        public String getSdt() {
            return sdt;
        }

        public void setSdt(String sdt) {
            this.sdt = sdt;
        }

        public String getDetai() {
            return detai;
        }

        public void setDetai(String detai) {
            this.detai = detai;
        }

        public int getStt() {
            return stt;
        }

        public void setStt(int stt) {
            this.stt = stt;
        }

        public String toString(){
            return msv + " " + ten + " " + sdt + " " + stt + " " + detai;
        }
    }

    public static void main(String[] args) throws Exception{
        Scanner sc1 = new Scanner(new File("SINHVIEN.in"));
        Scanner sc2 = new Scanner(new File("BAITAP.in"));
        Scanner sc3 = new Scanner(new File("NHOM.in"));

//        Scanner sc1 = new Scanner(new File("C:/Users/LENOVO/OneDrive/Source_Code/OOP/Java/src/codeptit/t1.txt"));
//        Scanner sc2 = new Scanner(new File("C:/Users/LENOVO/OneDrive/Source_Code/OOP/Java/src/codeptit/t2.txt"));
//        Scanner sc3 = new Scanner(new File("C:/Users/LENOVO/OneDrive/Source_Code/OOP/Java/src/codeptit/t3.txt"));

        ArrayList<SinhVien> a = new ArrayList<>();
        int n = Integer.parseInt(sc1.nextLine());
        for (int i = 0; i < n; i++) {
            a.add(new SinhVien(sc1.nextLine(),sc1.nextLine(),sc1.nextLine()));
        }

        ArrayList<BaiTap> b = new ArrayList<>();
        int m = Integer.parseInt(sc2.nextLine());
        for (int i = 0; i < m; i++) {
            b.add(new BaiTap(sc2.nextLine()));
        }

        ArrayList<Nhom> c = new ArrayList<>();
        while (sc3.hasNextLine()){
            c.add(new Nhom(sc3.nextLine()));
        }

        for (Nhom nhom : c) {
            for (SinhVien sinhVien : a) {
                if(sinhVien.getMsv().equals(nhom.getMsv())){
                    nhom.setTen(sinhVien.getTen());
                    nhom.setSdt(sinhVien.getSdt());
                    break;
                }
            }

            for (BaiTap baiTap : b) {
                if(baiTap.getStt() == nhom.getStt()){
                    nhom.setDetai(baiTap.getDetai());
                    break;
                }
            }
        }

        c.sort(Comparator.comparing(Nhom::getMsv));
        c.forEach(System.out::println);
    }
}
