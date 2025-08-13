/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;



/**
 *
 * @author 6a3fs
 */

public class LinhKien {
    private int ma;
    private String ten;
    private double gia;
    private int giamgia;
    private int gioihan;
    private int cosan;
    private String loai;
    private String ddqt1;
    private String ddqt2;
    private String hang;
    private String anh;
    private String mota;

    public LinhKien() {
    }

    public LinhKien(int ma, String ten, double gia, int giamgia, int gioihan, int cosan, String loai, String ddqt1, String ddqt2, String hang, String anh, String mota) {
        this.ma = ma;
        this.ten = ten;
        this.gia = gia;
        this.giamgia = giamgia;
        this.gioihan = gioihan;
        this.cosan = cosan;
        this.loai = loai;
        this.ddqt1 = ddqt1;
        this.ddqt2 = ddqt2;
        this.hang = hang;
        this.anh = anh;
        this.mota = mota;
    }

    public int getMa() {
        return ma;
    }

    public void setMa(int ma) {
        this.ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public double getGia() {
        return gia;
    }

    public void setGia(double gia) {
        this.gia = gia;
    }

    public int getGiamgia() {
        return giamgia;
    }

    public void setGiamgia(int giamgia) {
        this.giamgia = giamgia;
    }

    public int getGioihan() {
        return gioihan;
    }

    public void setGioihan(int gioihan) {
        this.gioihan = gioihan;
    }

    public int getCosan() {
        return cosan;
    }

    public void setCosan(int cosan) {
        this.cosan = cosan;
    }

    public String getLoai() {
        return loai;
    }

    public void setLoai(String loai) {
        this.loai = loai;
    }

    public String getDdqt1() {
        return ddqt1;
    }

    public void setDdqt1(String ddqt1) {
        this.ddqt1 = ddqt1;
    }

    public String getDdqt2() {
        return ddqt2;
    }

    public void setDdqt2(String ddqt2) {
        this.ddqt2 = ddqt2;
    }

    public String getHang() {
        return hang;
    }

    public void setHang(String hang) {
        this.hang = hang;
    }

    public String getAnh() {
        return anh;
    }

    public void setAnh(String anh) {
        this.anh = anh;
    }

    public String getMota() {
        return mota;
    }

    public void setMota(String mota) {
        this.mota = mota;
    }

}
