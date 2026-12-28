package codeptit;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class J07014 {
    public static class WordSet{
        private TreeSet<String> a = new TreeSet<>();

        public WordSet(String filename) throws IOException{
            Scanner sc = new Scanner(new File(filename));

            while(sc.hasNextLine()){
                String s = sc.nextLine();
                String[] tok = s.trim().toLowerCase().split("\\s+");

                for (String string : tok) {
                    this.a.add(string);
                }
            }

        }

        public TreeSet<String> getA(){
            return this.a;
        }

        /*
        addAll()	Hợp
        retainAll()	Giao
        removeAll()	Hiệu
         */
        public String intersection(WordSet b){
            Set<String> se = new TreeSet<>(this.a);
            se.retainAll(b.getA());
            return String.join(" ",se);
        }

        public String union(WordSet b){
            Set<String>  se = new TreeSet<>(this.a);
            se.addAll(b.getA());
            return String.join(" ",se);
        }
    }

    /*
    Chú ý điều kiện ngoại lệ của class main phải bao hàm tất cả ngoại lệ của class thành phần ở trên
    -> main là IOException mà class trên là Exception - class cha của tất cả ngoại lệ thì sinh lỗi
    -> Đồng bộ ngoại lệ của các class theo class main
     */
    public static void main(String[] args) throws IOException {
        WordSet s1 = new WordSet("DATA1.in");
        WordSet s2 = new WordSet("DATA2.in");
        System.out.println(s1.union(s2));
        System.out.println(s1.intersection(s2));
    }
}
