package codeptit;

import java.io.File;
import java.util.Scanner;

public class J07010 {
    public static class SinhVien{
        private String ten,lop,ns,msv;
        private double diem;
        private static int cnt = 0;

        public SinhVien(String s, String t, String x, double y){
            ten = s;
            lop = t;
            ns = chuanhoans(x);
            diem = y;

            msv = String.format("B20DCCN%03d", ++cnt);
        }

        public String chuanhoans(String s){
            String[] tok = s.trim().split("/");

            String d = tok[0], m = tok[1], y = tok[2];
            return String.format("%02d/%02d/%04d", Integer.parseInt(d), Integer.parseInt(m), Integer.parseInt(y));
        }

        public String toString(){
            return msv + " " + ten + " " + lop + " " + ns + " " + String.format("%.2f",diem);
        }

    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("SV.in"));
        // Scanner sc = new Scanner(new File("t1.txt"));
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            SinhVien a = new SinhVien(sc.nextLine(),sc.nextLine(),sc.nextLine(),Double.parseDouble(sc.nextLine()));
            System.out.println(a);
        }
    }
}
