package codeptit;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class J07004 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));

        Map<Integer,Integer> mp = new TreeMap<>();
        while(sc.hasNextLine()){
            String line = sc.nextLine();
            String[] tok = line.trim().split("\\s+");

            for (String s : tok) {
                mp.put(Integer.parseInt(s),mp.getOrDefault(Integer.parseInt(s),0)+1);
            }
        }

        for (Map.Entry<Integer, Integer> integerIntegerEntry : mp.entrySet()) {
            System.out.println(integerIntegerEntry.getKey() + " " + integerIntegerEntry.getValue());
        }
    }
}
