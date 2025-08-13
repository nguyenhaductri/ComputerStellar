/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author 6a3fs
 */
public class NguoiDung {
    private int ma;
    private String tendangnhap;
    private String tenthat;
    private String sdt;
    private String email;
    private String matkhau;
    private boolean kichhoat;
    private String avata;
    private int vaitro;

    public NguoiDung() {
    }

    public NguoiDung(int ma, String tendangnhap, String tenthat, String sdt, String email, String matkhau, boolean kichhoat, String avata, int vaitro) {
        this.ma = ma;
        this.tendangnhap = tendangnhap;
        this.tenthat = tenthat;
        this.sdt = sdt;
        this.email = email;
        this.matkhau = matkhau;
        this.kichhoat = kichhoat;
        this.avata = avata;
        this.vaitro = vaitro;
    }

    public int getMa() {
        return ma;
    }

    public void setMa(int ma) {
        this.ma = ma;
    }

    public String getTendangnhap() {
        return tendangnhap;
    }

    public void setTendangnhap(String tendangnhap) {
        this.tendangnhap = tendangnhap;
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

    public String getMatkhau() {
        return matkhau;
    }

    public void setMatkhau(String matkhau) {
        this.matkhau = matkhau;
    }

    public boolean isKichhoat() {
        return kichhoat;
    }

    public void setKichhoat(boolean kichhoat) {
        this.kichhoat = kichhoat;
    }

    public String getAvata() {
        return avata;
    }

    public void setAvata(String avata) {
        this.avata = avata;
    }

    public int getVaitro() {
        return vaitro;
    }

    public void setVaitro(int vaitro) {
        this.vaitro = vaitro;
    }

    


    // Builder class
    public static class Builder {
        private int ma;
        private String tendangnhap;
        private String tenthat;
        private String sdt;
        private String email;
        private String matkhau;
        private boolean kichhoat;
        private String avata;
        private int vaitro;

        public Builder Ma(int ma) {
            this.ma = ma;
            return this;
        }

        public Builder Tendangnhap(String tendangnhap) {
            this.tendangnhap = tendangnhap;
            return this;
        }

        public Builder Tenthat(String tenthat) {
            this.tenthat = tenthat;
            return this;
        }

        public Builder Sdt(String sdt) {
            this.sdt = sdt;
            return this;
        }

        public Builder Email(String email) {
            this.email = email;
            return this;
        }

        public Builder Matkhau(String matkhau) {
            this.matkhau = matkhau;
            return this;
        }

        public Builder Kichhoat(boolean kichhoat) {
            this.kichhoat = kichhoat;
            return this;
        }

        public Builder Avata(String avata) {
            this.avata = avata;
            return this;
        }

        public Builder Vaitro(int vaitro) {
            this.vaitro = vaitro;
            return this;
        }

        public NguoiDung build() {
            return new NguoiDung(ma,tendangnhap,tenthat, sdt, email, matkhau,kichhoat,avata, vaitro);
        }
    }

    // Static method gọi builder
    public static Builder builder() {
        return new Builder();
    }
}
