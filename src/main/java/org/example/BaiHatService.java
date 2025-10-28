package org.example;

import java.util.ArrayList;
import java.util.List;

public class BaiHatService {
    List<BaiHat> baiHatList =  new ArrayList<>();
    BaiHat baiHat = new BaiHat("BH1","Hung ngu quyet gay","Duc Buh",90f,"Sex");
    public boolean addBaiHat(BaiHat baiHat){
        if (baiHat.getMa()==null||baiHat.getMa().isBlank()||baiHat.getTen()==null||baiHat.getTen().isBlank()||baiHat.getTenCasi()==null||baiHat.getTenCasi().isBlank()||baiHat.getTheLoai()==null||baiHat.getTheLoai().isBlank()||baiHat.getThoiLuong()==null){
            throw new IllegalArgumentException("Khong duoc trong");
        }
        if(baiHat.getThoiLuong()<120||baiHat.getThoiLuong()>360){
            throw new IllegalArgumentException("Thoi luong phai tu 2:00-5:59");
        }
        baiHatList.add(baiHat);
        return true;
    }
}
