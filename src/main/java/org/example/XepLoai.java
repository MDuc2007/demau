package org.example;

public class XepLoai {
    public String xepLoai(double diem){
        if(diem>=9){
            throw new IllegalArgumentException("Xuat xac");
        }else if(diem>=7||diem<9){
            throw new IllegalArgumentException("Gioi");
        }else if(diem>=5||diem<7){
            throw new IllegalArgumentException("Trung binh");
        }else if(diem<5){
            throw new  IllegalArgumentException("Yeu");
        }else{
            throw new IllegalArgumentException("Nhap diem tu 1-10");
        }
    }
}
