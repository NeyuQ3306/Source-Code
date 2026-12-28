package codeptit;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Locale;
import java.util.Scanner;

public class J07025 {
    public static String chuanhoaten(String x){
        String res = "";
        String[] tok = x.trim().toLowerCase().split("\\s+");

        for (String str : tok) {
            res += Character.toUpperCase(str.charAt(0)) + str.substring(1) + " ";
        }

        return res.trim();
    }

    public static String chuanhoans(String x){
        String[] tok = x.split("/");
        int d = Integer.parseInt(tok[0]);
        int m = Integer.parseInt(tok[1]);
        int y = Integer.parseInt(tok[2]);

        return String.format("%02d/%02d/%04d",d,m,y);
    }


    public static class KhachHang{
        private String mkh,tkh,gtinh,ns,dchi;
        private static int cnt = 0;
        public KhachHang(String x, String y, String z, String t){
            this.mkh = String.format("KH%03d",++cnt);
            this.tkh = chuanhoaten(x);
            this.gtinh = y;
            this.ns = chuanhoans(z);
            this.dchi = t;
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

        public String getGtinh() {
            return gtinh;
        }

        public void setGtinh(String gtinh) {
            this.gtinh = gtinh;
        }

        public String getNs() {
            String[] tok = this.ns.split("/");
            return tok[2] + tok[1] + tok[0];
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

        public String toString(){
            return mkh + " " + tkh + " " + gtinh +  " " +  dchi + " " + ns;
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("KHACHHANG.in"));
        //Scanner sc = new Scanner(new File("C:/Users/LENOVO/OneDrive/Source_Code/OOP/Java/src/codeptit/t1.txt"));
        int n = Integer.parseInt(sc.nextLine());

        ArrayList<KhachHang> a = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            a.add(new KhachHang(sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine()));
        }

        a.sort(Comparator.comparing(KhachHang::getNs));
        a.forEach(System.out::println);
    }
}
