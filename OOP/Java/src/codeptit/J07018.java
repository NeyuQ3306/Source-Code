package codeptit;

import java.io.File;
import java.util.Scanner;

public class J07018 {
    public static class SinhVien{
        private String msv,ten,lop,ns;
        private double gpa;
        private static int cnt = 0;

        public SinhVien(String x, String y, String z, double t){
            this.msv = String.format("B20DCCN%03d",++cnt);

            String chuanhoaten = x.trim().toLowerCase();
            String ans = "";
            String[] tokk = chuanhoaten.split("\\s+");
            for (String str : tokk) {
                ans += Character.toUpperCase(str.charAt(0)) + str.substring(1) + " ";
            }
            this.ten = ans.trim();


            this.lop = y;

            String chuanhoans = z;
            String[] tok = chuanhoans.split("/");
            int d = Integer.parseInt(tok[0]);
            int m = Integer.parseInt(tok[1]);
            int yy = Integer.parseInt(tok[2]);

            this.ns = String.format("%02d/%02d/%04d",d,m,yy);
            this.gpa = t;
        }

        public String toString(){
            return msv + " " + ten + " " + lop + " " + ns + " " + String.format("%.2f",gpa);
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            SinhVien a = new SinhVien(sc.nextLine(),sc.nextLine(),sc.nextLine(),Double.parseDouble(sc.nextLine()));
            System.out.println(a);
        }

    }
}
