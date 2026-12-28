package danhsachsinhvien1;

import java.io.*;
import java.text.*;
import java.util.*;

class SinhVien implements Serializable {

    // UID lấy từ phiên bản public class SinhVien trong lời giải tham khảo
    private static final long serialVersionUID = -2310979990177150982L;

    private String ma, ten, lop;
    private Date ngaysinh;
    private float gpa;

    public SinhVien(int id, String ten, String lop,
                    String ngaysinh, float gpa) throws ParseException {

        this.ma = String.format("B20DCCN%03d", id);
        this.ten = ten;
        this.lop = lop;

        SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy");
        this.ngaysinh = f.parse(ngaysinh);

        this.gpa = gpa;
    }

    @Override
    public String toString() {
        SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy");

        return ma + " " + ten + " " + lop + " "
                + f.format(ngaysinh) + " "
                + String.format("%.2f", gpa);
    }
}

public class J07013 {

    public static void main(String[] args)
            throws IOException, ClassNotFoundException {

        ObjectInputStream in =
                new ObjectInputStream(new FileInputStream("SV.in"));

        ArrayList<SinhVien> ds = (ArrayList<SinhVien>) in.readObject();

        for (SinhVien sv : ds) {
            System.out.println(sv);
        }

        in.close();
    }
}