/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author 6a3fs
 */

public class HoaDonChiTiet {
    private int ma;
    private int mahoadon;
    private int mamaytinh;
    private Double gia;
    private long giamgia;
    private int soluong;

    public HoaDonChiTiet() {
    }

    public HoaDonChiTiet(int ma, int mahoadon, int mamaytinh, long malinhkien, Double gia, long giamgia, int soluong) {
        this.ma = ma;
        this.mahoadon = mahoadon;
        this.mamaytinh = mamaytinh;
        this.gia = gia;
        this.giamgia = giamgia;
        this.soluong = soluong;
    }

    public int getMa() {
        return ma;
    }

    public void setMa(int ma) {
        this.ma = ma;
    }

    public int getMahoadon() {
        return mahoadon;
    }

    public void setMahoadon(int mahoadon) {
        this.mahoadon = mahoadon;
    }

    public int getMamaytinh() {
        return mamaytinh;
    }

    public void setMamaytinh(int mamaytinh) {
        this.mamaytinh = mamaytinh;
    }


    public Double getGia() {
        return gia;
    }

    public void setGia(Double gia) {
        this.gia = gia;
    }

    public long getGiamgia() {
        return giamgia;
    }

    public void setGiamgia(long giamgia) {
        this.giamgia = giamgia;
    }

    public int getSoluong() {
        return soluong;
    }

    public void setSoluong(int soluong) {
        this.soluong = soluong;
    }


}
