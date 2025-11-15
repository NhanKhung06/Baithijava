/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ADMIN
 */
    public class TheLoai {
    private String maTL;
    private String tenLoai;
    public TheLoai() {
    }
    public TheLoai(String maTL, String tenLoai) {
        this.maTL = maTL;
        this.tenLoai = tenLoai;
    }
    public String getMaTL() {
        return maTL;
    }
    public void setMaTL(String maTL) {
        this.maTL = maTL;
    }
    public String getTenLoai() {
        return tenLoai;
    }
    public void setTenLoai(String tenLoai) {
        this.tenLoai = tenLoai;
    }
    @Override
    public String toString() {
        return "Loại: " + tenLoai + ", Mã: " + maTL;
    }
}
