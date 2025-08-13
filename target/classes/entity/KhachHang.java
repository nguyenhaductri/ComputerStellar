/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author 6a3fs
 */
public class KhachHang {
    private int ma;
    private String tenthat;
    private String sdt;
    private String email;
    private int diem;
    public KhachHang() {
    }
    public KhachHang(int ma, String tenthat, String sdt, String email, int diem) {
        this.ma = ma;
        this.tenthat = tenthat;
        this.sdt = sdt;
        this.email = email;
        this.diem = diem;
    }

    public int getMa() {
        return ma;
    }

    public void setMa(int ma) {
        this.ma = ma;
    }

    public String getTenthat() {
        return tenthat;
    }

    public void setTenthat(String tenthat) {
        this.tenthat = tenthat;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getDiem() {
        return diem;
    }

    public void setDiem(int diem) {
        this.diem = diem;
    }
}
