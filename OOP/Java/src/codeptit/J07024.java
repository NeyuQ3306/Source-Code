package codeptit;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.TreeSet;

public class J07024 {
    public static class WordSet{
        private TreeSet<String> a = new TreeSet<>();

        public WordSet(String filename) throws IOException{
            Scanner sc = new Scanner(new File(filename));
            while(sc.hasNextLine()){
                String s = sc.nextLine().toLowerCase();
                String[] tok = s.trim().split("\\s+");

                for (String str : tok) {
                    this.a.add(str);
                }
            }
        }

        public TreeSet<String> getA() {
            return a;
        }

        public String difference(WordSet b){
            TreeSet<String> se = new TreeSet<>(this.a);
            se.removeAll(b.getA());

            return String.join(" ", se);
        }
    }

    public static void main(String[] args) throws IOException {
        WordSet s1 = new WordSet("DATA1.in");
        WordSet s2 = new WordSet("DATA2.in");

//        WordSet s1 = new WordSet("C:/Users/LENOVO/OneDrive/Source_Code/OOP/Java/src/codeptit/t1.txt");
//        WordSet s2 = new WordSet("C:/Users/LENOVO/OneDrive/Source_Code/OOP/Java/src/codeptit/t2.txt");
        System.out.println(s1.difference(s2));
        System.out.println(s2.difference(s1));
    }
}
