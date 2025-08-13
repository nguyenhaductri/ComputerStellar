/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;



/**
 *
 * @author 6a3fs
 */

public class SanPham {
    private int ma;
    private String ten;
    private double gia;
    private long giamgia;
    private long gioihan;
    private String anh;
    private int cosan;
    private int maloai;
    private String mota;
    private String hang;

    public SanPham() {
    }

    public SanPham(int ma, String ten, double gia, long giamgia, long gioihan, String anh, int cosan, int maloai, String mota, String hang) {
        this.ma = ma;
        this.ten = ten;
        this.gia = gia;
        this.giamgia = giamgia;
        this.gioihan = gioihan;
        this.anh = anh;
        this.cosan = cosan;
        this.maloai = maloai;
        this.mota = mota;
        this.hang = hang;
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

    public long getGiamgia() {
        return giamgia;
    }

    public void setGiamgia(long giamgia) {
        this.giamgia = giamgia;
    }

    public long getGioihan() {
        return gioihan;
    }

    public void setGioihan(long gioihan) {
        this.gioihan = gioihan;
    }

    public String getAnh() {
        return anh;
    }

    public void setAnh(String anh) {
        this.anh = anh;
    }

    public int getCosan() {
        return cosan;
    }

    public void setCosan(int cosan) {
        this.cosan = cosan;
    }

    public int getMaloai() {
        return maloai;
    }

    public void setMaloai(int maloai) {
        this.maloai = maloai;
    }

    public String getMota() {
        return mota;
    }

    public void setMota(String mota) {
        this.mota = mota;
    }

    public String getHang() {
        return hang;
    }

    public void setHang(String hang) {
        this.hang = hang;
    }


}
