package codeptit;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.*;

public class J07016 {
    static int[] prime = new int[10005];
    public static void sang(){
        Arrays.fill(prime,1);

        prime[0] = prime[1] = 0;
        for (int i = 2; i <= Math.sqrt(10005) ; i++) {
            if(prime[i] == 1){
                for (int j = i*i; j < 10005; j+=i) {
                    prime[j] = 0;
                }
            }
        }
    }

    public static void main(String[] args) throws Exception {
        ObjectInputStream ois1 = new ObjectInputStream(new FileInputStream("DATA1.in"));
        ObjectInputStream ois2 = new ObjectInputStream(new FileInputStream("DATA2.in"));

        ArrayList<Integer> a1 = (ArrayList<Integer>) ois1.readObject();
        ArrayList<Integer> a2 = (ArrayList<Integer>) ois2.readObject();

        Map<Integer,Integer> mp1 = new TreeMap<>();
        Map<Integer,Integer> mp2 = new TreeMap<>();
        sang();


        for (Integer i : a1) {
            if(prime[i] == 1){
                mp1.put(i, mp1.getOrDefault(i,0)+1);
            }
        }

        for (Integer i : a2) {
            if(prime[i] == 1){
                mp2.put(i, mp2.getOrDefault(i,0)+1);
            }
        }

        mp1.forEach((k, v) -> {
            if (mp2.containsKey(k)) {
                System.out.println(k + " " + v + " " + mp2.get(k));
            }
        });
    }
}
