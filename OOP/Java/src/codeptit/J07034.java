package codeptit;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class J07034 {
    public static class MonHoc{
        private String mamon,tenmon,stc;

        public MonHoc(String x, String y, String z){
            this.mamon = x;
            this.tenmon = y;
            this.stc = z;
        }

        public String getMamon() {
            return mamon;
        }

        public void setMamon(String mamon) {
            this.mamon = mamon;
        }

        public String getTenmon() {
            return tenmon;
        }

        public void setTenmon(String tenmon) {
            this.tenmon = tenmon;
        }

        public String getStc() {
            return stc;
        }

        public void setStc(String stc) {
            this.stc = stc;
        }

        public String toString(){
            return mamon + " " + tenmon + " " + stc;
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("MONHOC.in"));
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<MonHoc> a = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            a.add(new MonHoc(sc.nextLine(),sc.nextLine(),sc.nextLine()));
        }

        a.sort(Comparator.comparing(MonHoc::getTenmon));
        a.forEach(System.out::println);
    }
}
