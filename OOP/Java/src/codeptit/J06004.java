package codeptit;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class J06004 {
    public static class SinhVien{
        private String msv,ten,sdt,tendetai;
        private int stt;

        public SinhVien(String msv, String ten, String sdt, int stt) {
            this.msv = msv;
            this.ten = ten;
            this.sdt = sdt;
            this.stt = stt;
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

        public int getStt() {
            return stt;
        }

        public void setStt(int stt) {
            this.stt = stt;
        }

        public String getSdt() {
            return sdt;
        }

        public void setSdt(String sdt) {
            this.sdt = sdt;
        }

        public String getTendetai() {
            return tendetai;
        }

        public void setTendetai(String tendetai) {
            this.tendetai = tendetai;
        }

        public String toString(){
            return msv + " " + ten + " " + sdt + " " + stt + " " + tendetai;
        }
    }
    public static class DeTai{
        private String tendetai;
        private int stt;
        private static int cnt = 0;

        public DeTai(String s){
            this.tendetai = s;
            this.stt = ++cnt;
        }

        public String getTendetai() {
            return tendetai;
        }

        public void setTendetai(String tendetai) {
            this.tendetai = tendetai;
        }

        public int getStt() {
            return stt;
        }

        public void setStt(int stt) {
            this.stt = stt;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        sc.nextLine();

        ArrayList<SinhVien> a = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            a.add(new SinhVien(sc.nextLine(),sc.nextLine(),sc.nextLine(),Integer.parseInt(sc.nextLine())));
        }

        ArrayList<DeTai> b = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            b.add(new DeTai(sc.nextLine()));
        }

        for (SinhVien sinhVien : a) {
            for (DeTai deTai : b) {
                if(sinhVien.getStt() == deTai.getStt()){
                    sinhVien.setTendetai(deTai.getTendetai());
                    break;
                }
            }
        }

        a.sort(Comparator.comparing(SinhVien::getMsv));
        for (SinhVien sinhVien : a) {
            System.out.println(sinhVien);
        }
    }
}
