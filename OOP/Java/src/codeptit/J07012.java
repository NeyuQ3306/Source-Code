package codeptit;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.*;

public class J07012 {
    public static void main(String[] args) throws Exception {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA.in"));
        ArrayList<String> a = (ArrayList<String>) ois.readObject();

        Map<String,Integer> mp = new TreeMap<>();
        int n = a.size();

        for (int i = 0; i < n; i++) {
            String s = a.get(i).toLowerCase();
            String[] tok = s.trim().split("[^a-z0-9]+");

            for (String str : tok) {
                if(!str.isEmpty()){
                    mp.put(str,mp.getOrDefault(str,0)+1);
                }
            }
        }

        mp.entrySet().stream()
                .sorted(Comparator.comparingInt((Map.Entry<String,Integer> e) -> e.getValue()).reversed())
                .forEach((Map.Entry<String,Integer> e) -> System.out.println(e.getKey() + " " + e.getValue()));

        ois.close();
    }
}
