package codeptit;

import java.io.File;
import java.util.Scanner;

public class J07021 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("DATA.in"));
         // Scanner sc = new Scanner(System.in);
        while(sc.hasNextLine()){
            String s = sc.nextLine().trim().toLowerCase();
            if(s.equals("end")) System.exit(0);
            if(s.isEmpty()) continue;

            String[] tok = s.split("\\s+");
            String ans = "";
            for (String str : tok) {
                ans += Character.toUpperCase(str.charAt(0)) + str.substring(1) + " ";
            }

            System.out.println(ans.trim());
        }
    }
}
