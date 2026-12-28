package codeptit;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class J07037 {
    public static class DoanhNghiep{
        private String mdn,tdn;
        private int sl;

        public DoanhNghiep(String mdn, String tdn, int sl) {
            this.mdn = mdn;
            this.tdn = tdn;
            this.sl = sl;
        }

        public String getMdn() {
            return mdn;
        }

        public void setMdn(String mdn) {
            this.mdn = mdn;
        }

        public String getTdn() {
            return tdn;
        }

        public void setTdn(String tdn) {
            this.tdn = tdn;
        }

        public int getSl() {
            return sl;
        }

        public void setSl(int sl) {
            this.sl = sl;
        }

        public String toString(){
            return mdn + " " + tdn + " " + sl;
        }
    }

    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(new File("DN.in"));
        //Scanner sc = new Scanner(new File("C:/Users/LENOVO/OneDrive/Source_Code/OOP/Java/src/codeptit/t1.txt"));
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<DoanhNghiep> a = new ArrayList<>();

        for (int i = 0; i < n; ++i) {
            String id = sc.next();
            sc.nextLine();
            String name = sc.nextLine();
            int numOfSV = sc.nextInt();
            a.add(new DoanhNghiep(id, name, numOfSV));
        }

        Collections.sort(a, (x, y) -> x.getMdn().compareTo(y.getMdn()));
        a.forEach(System.out::println);
    }
}
