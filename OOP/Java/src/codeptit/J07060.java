package codeptit;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class J07060 {
    public static class MonHoc{
        private String mmh,tmh,hinhthucthi;

        public MonHoc(String mmh, String tmh, String hinhthucthi) {
            this.mmh = mmh;
            this.tmh = tmh;
            this.hinhthucthi = hinhthucthi;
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

        public String getHinhthucthi() {
            return hinhthucthi;
        }

        public void setHinhthucthi(String hinhthucthi) {
            this.hinhthucthi = hinhthucthi;
        }
    }
    public static class CaThi{
        private String mct,ngaythi,giothi,phongthi;
        private static int cnt = 0;

        public CaThi(String ngaythi,String giothi,String phongthi) {
            this.mct = String.format("C%03d",++cnt);
            this.ngaythi = ngaythi;
            this.phongthi = phongthi;
            this.giothi = giothi;
        }

        public String getMct() {
            return mct;
        }

        public void setMct(String mct) {
            this.mct = mct;
        }

        public String getNgaythi() {
            return ngaythi;
        }

        public void setNgaythi(String ngaythi) {
            this.ngaythi = ngaythi;
        }

        public String getGiothi() {
            return giothi;
        }

        public void setGiothi(String giothi) {
            this.giothi = giothi;
        }

        public String getPhongthi() {
            return phongthi;
        }

        public void setPhongthi(String phongthi) {
            this.phongthi = phongthi;
        }
    }
    public static class LichThi{
        private String mct,mmh,mlop,ngaythi,giothi,tmh,phongthi;
        private long sl;

        public LichThi(String s) {
            String[] tok = s.split("\\s+");
            this.mct = tok[0];
            this.mmh = tok[1];
            this.mlop = tok[2];
            this.sl = Long.parseLong(tok[3]);
        }

        public String getMct() {
            return mct;
        }

        public void setMct(String mct) {
            this.mct = mct;
        }

        public String getMmh() {
            return mmh;
        }

        public void setMmh(String mmh) {
            this.mmh = mmh;
        }

        public String getMlop() {
            return mlop;
        }

        public void setMlop(String mlop) {
            this.mlop = mlop;
        }

        public String getNgaythi() {
            String[] tok = this.ngaythi.split("/");
            return tok[2] + tok[1] + tok[0];
        }

        public void setNgaythi(String ngaythi) {
            this.ngaythi = ngaythi;
        }

        public String getGiothi() {
            return giothi;
        }

        public void setGiothi(String giothi) {
            this.giothi = giothi;
        }

        public String getTmh() {
            return tmh;
        }

        public void setTmh(String tmh) {
            this.tmh = tmh;
        }

        public long getSl() {
            return sl;
        }

        public void setSl(long sl) {
            this.sl = sl;
        }

        public String getPhongthi() {
            return phongthi;
        }

        public void setPhongthi(String phongthi) {
            this.phongthi = phongthi;
        }

        public String toString(){
            return ngaythi + " " + giothi + " " + phongthi + " " + tmh + " " + mlop + " " + sl;
        }
    }

    public static void main(String[] args) throws Exception{
        Scanner sc1 = new Scanner(new File("MONTHI.in"));
        Scanner sc2 = new Scanner(new File("CATHI.in"));
        Scanner sc3 = new Scanner(new File("LICHTHI.in"));

//        Scanner sc1 = new Scanner(new File("C:/Users/LENOVO/OneDrive/Source_Code/OOP/Java/src/codeptit/t1.txt"));
//        Scanner sc2 = new Scanner(new File("C:/Users/LENOVO/OneDrive/Source_Code/OOP/Java/src/codeptit/t2.txt"));
//        Scanner sc3 = new Scanner(new File("C:/Users/LENOVO/OneDrive/Source_Code/OOP/Java/src/codeptit/t3.txt"));

        ArrayList<MonHoc> a = new ArrayList<>();
        ArrayList<CaThi> b = new ArrayList<>();
        ArrayList<LichThi> c = new ArrayList<>();

        int n = Integer.parseInt(sc1.nextLine());
        for (int i = 0; i < n; i++) {
            a.add(new MonHoc(sc1.nextLine(),sc1.nextLine(),sc1.nextLine()));
        }

        int m = Integer.parseInt(sc2.nextLine());
        for (int i = 0; i < m; i++) {
            b.add(new CaThi(sc2.nextLine(),sc2.nextLine(),sc2.nextLine()));
        }

        int k = Integer.parseInt(sc3.nextLine());
        for (int i = 0; i < k; i++) {
            c.add(new LichThi(sc3.nextLine()));
        }

        for (LichThi lichThi : c) {
            for (CaThi caThi : b) {
                if(caThi.getMct().equals(lichThi.getMct())){
                    lichThi.setGiothi(caThi.getGiothi());
                    lichThi.setNgaythi(caThi.getNgaythi());
                    lichThi.setPhongthi(caThi.getPhongthi());
                    break;
                }
            }

            for (MonHoc monHoc : a) {
                if(monHoc.getMmh().equals(lichThi.getMmh())){
                    lichThi.setTmh(monHoc.getTmh());
                    break;
                }
            }
        }

        c.sort(Comparator.comparing(LichThi::getNgaythi).thenComparing(LichThi::getGiothi).thenComparing(LichThi::getMct));
        c.forEach(System.out::println);
    }
}
