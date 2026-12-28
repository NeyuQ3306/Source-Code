package codeptit;

import java.io.File;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class J07007 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("VANBAN.in"));
        Set<String> se = new TreeSet<>();

        while(sc.hasNextLine()){
            String line = sc.nextLine();
            String[] tok = line.trim().toLowerCase().split("\\s+");

            for (String s : tok) {
                se.add(s);
            }
        }

        for (String s : se) {
            System.out.println(s);
        }
    }
}
