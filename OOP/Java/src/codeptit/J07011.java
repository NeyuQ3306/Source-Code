package codeptit;

import java.io.File;
import java.util.*;
import java.util.stream.Collectors;

/*
Bài này cần xử lý regex tổng quát chứ ko chỉ tách theo các dấu câu đề bài liệt kê
Cần xử lý chuỗi rỗng trong từng dòng nếu có
 */

public class J07011 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("VANBAN.in"));
        // Scanner sc = new Scanner(new File("t1.txt"));
        int n = Integer.parseInt(sc.nextLine());

        Map<String,Integer> mp = new TreeMap<>();
        for (int i = 0; i < n; i++) {
            String s = sc.nextLine().toLowerCase();
            String[] tok = s.trim().split("[^a-z0-9]+");
            // String[] tok = s.trim().split("[\\s,.?!:;()\\-/]+");

            for (String string : tok) {
                if(!string.isEmpty()){
                    mp.put(string, mp.getOrDefault(string,0)+1);
                }
            }
        }

        Map<String,Integer> ans = mp.entrySet().stream()
                .sorted(Comparator.comparingInt((Map.Entry<String,Integer> e) -> e.getValue()).reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey, Map.Entry::getValue, (oldValue, newValue) -> oldValue, LinkedHashMap::new
                ));

        for (Map.Entry<String, Integer> entry : ans.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }
}
