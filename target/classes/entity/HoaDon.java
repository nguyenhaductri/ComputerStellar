/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.util.Date;


/**
 *
 * @author 6a3fs
 */

public class HoaDon {
    private int ma;
    private long mahoadoncu;
    private int nguoiban;
    private long nguoimua;
    private Date ngaytao;
    private Date ngayban;
    private int trangthai;

    public HoaDon() {
    }

    public HoaDon(int ma, long mahoadoncu, int nguoiban, int nguoimua, Date ngaytao, Date ngayban, int trangthai) {
        this.ma = ma;
        this.mahoadoncu = mahoadoncu;
        this.nguoiban = nguoiban;
        this.nguoimua = nguoimua;
        this.ngaytao = ngaytao;
        this.ngayban = ngayban;
        this.trangthai = trangthai;
    }

    public int getMa() {
        return ma;
    }

    public void setMa(int ma) {
        this.ma = ma;
    }

    public long getMahoadoncu() {
        return mahoadoncu;
    }

    public void setMahoadoncu(long mahoadoncu) {
        this.mahoadoncu = mahoadoncu;
    }

    public int getNguoiban() {
        return nguoiban;
    }

    public void setNguoiban(int nguoiban) {
        this.nguoiban = nguoiban;
    }

    public long getNguoimua() {
        return nguoimua;
    }

    public void setNguoimua(long nguoimua) {
        this.nguoimua = nguoimua;
    }

    public Date getNgaytao() {
        return ngaytao;
    }

    public void setNgaytao(Date ngaytao) {
        this.ngaytao = ngaytao;
    }

    public Date getNgayban() {
        return ngayban;
    }

    public void setNgayban(Date ngayban) {
        this.ngayban = ngayban;
    }

    public int getTrangthai() {
        return trangthai;
    }

    public void setTrangthai(int trangthai) {
        this.trangthai = trangthai;
    }

    public static final String DATE_PATTERN = "HH:mm:ss dd-MM-yyyy";
}
