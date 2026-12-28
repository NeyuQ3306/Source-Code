package codeptit;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class J07036 {
    public static String chuanhoaten(String x){
        String res = "";
        String[] tok = x.trim().toLowerCase().split("\\s+");

        for (String str : tok) {
            res += Character.toUpperCase(str.charAt(0)) + str.substring(1) + " ";
        }

        return res.trim();
    }
    public static String chuanhoafloat(double x){
        if(x * 10 % 10 == 0) return String.format("%.0f", x);
        else return String.format("%.1f",x);
    }

    public static class SinhVien{
        private String msv,ten,lop,mail;

        public SinhVien(String msv, String ten, String lop, String mail) {
            this.msv = msv;
            this.ten = chuanhoaten(ten);
            this.lop = lop;
            this.mail = mail;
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

        public String getLop() {
            return lop;
        }

        public void setLop(String lop) {
            this.lop = lop;
        }

        public String getMail() {
            return mail;
        }

        public void setMail(String mail) {
            this.mail = mail;
        }
    }
    public static class MonHoc{
        private String mmh,tmh;
        private int stc;

        public MonHoc(String mmh, String tmh, int stc) {
            this.mmh = mmh;
            this.tmh = tmh;
            this.stc = stc;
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

        public int getStc() {
            return stc;
        }

        public void setStc(int stc) {
            this.stc = stc;
        }
    }
    public static class BangDiem{
        private String msv,mmh,ten,lop,tenmh;
        private double diem;

        public BangDiem(String s) {
            String[] tok = s.split("\\s+");
            this.msv = tok[0];
            this.mmh = tok[1];
            this.diem = Double.parseDouble(tok[2]);
        }

        public String getTenmh() {
            return tenmh;
        }

        public void setTenmh(String tenmh) {
            this.tenmh = tenmh;
        }

        public String getMsv() {
            return msv;
        }

        public void setMsv(String msv) {
            this.msv = msv;
        }

        public String getMmh() {
            return mmh;
        }

        public void setMmh(String mmh) {
            this.mmh = mmh;
        }

        public String getTen() {
            return ten;
        }

        public void setTen(String ten) {
            this.ten = ten;
        }

        public String getLop() {
            return lop;
        }

        public void setLop(String lop) {
            this.lop = lop;
        }

        public double getDiem() {
            return diem;
        }

        public void setDiem(double diem) {
            this.diem = diem;
        }

        public String toString(){
            return msv + " " + ten + " " + mmh + " " + tenmh + " " + chuanhoafloat(diem);
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner sc1 = new Scanner(new File("SINHVIEN.in"));
        Scanner sc2 = new Scanner(new File("MONHOC.in"));
        Scanner sc3 = new Scanner(new File("BANGDIEM.in"));

//        Scanner sc1 = new Scanner(new File("C:/Users/LENOVO/OneDrive/Source_Code/OOP/Java/src/codeptit/t1.txt"));
//        Scanner sc2 = new Scanner(new File("C:/Users/LENOVO/OneDrive/Source_Code/OOP/Java/src/codeptit/t2.txt"));
//        Scanner sc3 = new Scanner(new File("C:/Users/LENOVO/OneDrive/Source_Code/OOP/Java/src/codeptit/t3.txt"));

        ArrayList<SinhVien> a = new ArrayList<>();
        ArrayList<MonHoc> b = new ArrayList<>();
        ArrayList<BangDiem> c = new ArrayList<>();

        int n = Integer.parseInt(sc1.nextLine());
        int m = Integer.parseInt(sc2.nextLine());
        int k = Integer.parseInt(sc3.nextLine());

        for (int i = 0; i < n; i++) {
            a.add(new SinhVien(sc1.nextLine(),sc1.nextLine(),sc1.nextLine(),sc1.nextLine()));
        }

        for (int i = 0; i < m; i++) {
            b.add(new MonHoc(sc2.nextLine(),sc2.nextLine(),Integer.parseInt(sc2.nextLine())));
        }

        for (int i = 0; i < k; i++) {
            c.add(new BangDiem(sc3.nextLine()));
        }

        for (BangDiem bangDiem : c) {
            for (SinhVien sinhVien : a) {
                if(sinhVien.getMsv().equals(bangDiem.getMsv())){
                    bangDiem.setTen(sinhVien.getTen());
                    bangDiem.setLop(sinhVien.getLop());
                    break;
                }
            }

            for (MonHoc monHoc : b) {
                if(monHoc.getMmh().equals(bangDiem.getMmh())){
                    bangDiem.setTenmh(monHoc.getTmh());
                    break;
                }
            }
        }

        c.sort(Comparator.comparing(BangDiem::getMmh).thenComparing(BangDiem::getMsv));
        int q = Integer.parseInt(sc3.nextLine());
        while(q-->0){
            String s = sc3.nextLine();

            System.out.println("BANG DIEM lop " + s + ":");

            for (BangDiem bangDiem : c) {
                if(bangDiem.getLop().equals(s)){
                    System.out.println(bangDiem);
                }
            }
        }
    }
}
