package codeptit;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

public class J07015 {
    public static boolean nt(Integer n){
        for(int i=2; i<=Math.sqrt(n); i++){
            if(n%i == 0) return false;
        }
        return n>1;
    }


    public static void main(String[] args) throws Exception {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("SONGUYEN.in"));
        ArrayList<Integer> a = (ArrayList<Integer>) ois.readObject();

        Map<Integer,Integer> mp = new TreeMap<>();
        for (Integer i : a) {
            if(nt(i))
                mp.put(i,mp.getOrDefault(i,0)+1);
        }

        mp.forEach((k,v) -> System.out.println(k + " " + v));
    }
}
