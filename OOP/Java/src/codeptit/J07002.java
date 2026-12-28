package codeptit;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class J07002 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
//        Scanner sc = new Scanner(System.in);
        long sum = 0;

        while(sc.hasNextLine()){
            try{
                sum += Integer.parseInt(sc.next());
            } catch (Exception e){
                
            }
        }

        System.out.println(sum);
        sc.close();
    }
}
