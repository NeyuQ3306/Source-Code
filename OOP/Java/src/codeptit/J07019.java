package codeptit;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class J07019 {
    public static class SanPham{
        private String msp, tensp;
        private long gialoai1, gialoai2;

        public SanPham(String x, String y, long z, long t){
            this.msp = x;
            this.tensp = y;
            this.gialoai1 = z;
            this.gialoai2 = t;
        }

        public String getMsp(){
            return this.msp;
        }

        public String getTensp(){
            return this.tensp;
        }

        public long getGialoai1(){
            return  this.gialoai1;
        }

        public long getGialoai2(){
            return this.gialoai2;
        }
    }

    public static class HoaDon{
        private String mhd, msp, tensp;
        private long tongTien, giamGia, thanhTien, sl, loai, giatien;
        private static int cnt = 0;

        public HoaDon(String s){
            String[] tok = s.split("\\s+");
            this.mhd = tok[0] + String.format("-%03d",++cnt);
            this.msp = tok[0].substring(0,2);
            this.sl = Long.parseLong(tok[1]);
            this.loai = Long.parseLong(String.valueOf(tok[0].charAt(2)));
        }

        public String getMsp(){
            return this.msp;
        }

        public long getLoai(){
            return this.loai;
        }

        public void setGiatien(long x){
            this.giatien = x;
        }

        public void setTongTien(){
            this.tongTien = this.sl * this.giatien;
        }

        public void setGiamGia(){
            if(this.sl >= 150){
                this.giamGia = (this.tongTien * 50 + 50) / 100;
            } else if(this.sl >= 100){
                this.giamGia = (this.tongTien * 30 + 50) / 100;
            } else if(this.sl >= 50){
                this.giamGia = (this.tongTien * 15 + 50) / 100;
            } else{
                this.giamGia = 0;
            }
        }

        public void setThanhTien(){
            this.thanhTien = this.tongTien - this.giamGia;
        }

        public void setTensp(String x){
            this.tensp = x;
        }

        public String toString(){
            return mhd + " " + tensp + " " + giamGia + " " + thanhTien;
        }

    }

    public static void main(String[] args) throws Exception {
        Scanner sc1 = new Scanner(new File("DATA1.in"));
        Scanner sc2 = new Scanner(new File("DATA2.in"));

//       Scanner sc1 = new Scanner(new File("C:/Users/LENOVO/OneDrive/Source_Code/OOP/Java/src/codeptit/t1.txt"));
//       Scanner sc2 = new Scanner(new File("C:/Users/LENOVO/OneDrive/Source_Code/OOP/Java/src/codeptit/t2.txt"));

        ArrayList<SanPham> sp = new ArrayList<>();
        int n = Integer.parseInt(sc1.nextLine());
        for (int i = 0; i < n; i++) {
            sp.add(new SanPham(sc1.nextLine(),sc1.nextLine(),Long.parseLong(sc1.nextLine()),Long.parseLong(sc1.nextLine())));
        }

        ArrayList<HoaDon> hd = new ArrayList<>();
        int m = Integer.parseInt(sc2.nextLine());
        for (int i = 0; i < m; i++) {
            hd.add(new HoaDon(sc2.nextLine()));
        }

        for (HoaDon hoaDon : hd) {
            for (SanPham sanPham : sp) {
                if(sanPham.getMsp().equals(hoaDon.getMsp())){
                    long loai = hoaDon.getLoai();
                    if(loai == 1){
                        hoaDon.setGiatien(sanPham.getGialoai1());
                    } else{
                        hoaDon.setGiatien(sanPham.getGialoai2());
                    }

                    hoaDon.setTensp(sanPham.getTensp());
                    hoaDon.setTongTien();
                    hoaDon.setGiamGia();
                    hoaDon.setThanhTien();

                    break;
                }
            }
        }

        for (HoaDon hoaDon : hd) {
            System.out.println(hoaDon);
        }
    }
}
