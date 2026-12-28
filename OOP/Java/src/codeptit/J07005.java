package codeptit;
import java.io.*;

public class J07005 {
    public static void main(String[] args) throws IOException {
        int[] cnt = new int[1000];

        try (DataInputStream dis = new DataInputStream(
                new FileInputStream("DATA.IN"))) {

            for (int i = 0; i < 100000; i++) {
                int x = dis.readInt();
                cnt[x]++;
            }
        }

        // Duyệt cả giá trị 0
        for (int i = 0; i < 1000; i++) {
            if (cnt[i] > 0) {
                System.out.println(i + " " + cnt[i]);
            }
        }
    }
}