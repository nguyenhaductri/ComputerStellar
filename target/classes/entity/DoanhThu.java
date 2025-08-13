package entity;

import java.util.Date;


public class DoanhThu {

    public DoanhThu() {
    }
    
    public static class TheoLoai {

        private int maloai;
        private double doanhthu;
        private int soluong;
        private double giathapnhat;
        private double giacaonhat;
        private double giatrungbinh;

        public TheoLoai() {
        }

        public TheoLoai(int maloai, double doanhthu, int soluong, double giathapnhat, double giacaonhat, double giatrungbinh) {
            this.maloai = maloai;
            this.doanhthu = doanhthu;
            this.soluong = soluong;
            this.giathapnhat = giathapnhat;
            this.giacaonhat = giacaonhat;
            this.giatrungbinh = giatrungbinh;
        }

        public int getMaloai() {
            return maloai;
        }

        public void setMaloai(int maloai) {
            this.maloai = maloai;
        }

        public double getDoanhthu() {
            return doanhthu;
        }

        public void setDoanhthu(double doanhthu) {
            this.doanhthu = doanhthu;
        }

        public int getSoluong() {
            return soluong;
        }

        public void setSoluong(int soluong) {
            this.soluong = soluong;
        }

        public double getGiathapnhat() {
            return giathapnhat;
        }

        public void setGiathapnhat(double giathapnhat) {
            this.giathapnhat = giathapnhat;
        }

        public double getGiacaonhat() {
            return giacaonhat;
        }

        public void setGiacaonhat(double giacaonhat) {
            this.giacaonhat = giacaonhat;
        }

        public double getGiatrungbinh() {
            return giatrungbinh;
        }

        public void setGiatrungbinh(double giatrungbinh) {
            this.giatrungbinh = giatrungbinh;
        }


        
    }


    
    public static class TheoNguoiDung {

        private String nguoidung;
        private double doanhthu;
        private int soluong;
        private Date billdau;
        private Date billcuoi;

        public TheoNguoiDung() {
        }

        public TheoNguoiDung(String nguoidung, double doanhthu, int soluong, Date billdau, Date billcuoi) {
            this.nguoidung = nguoidung;
            this.doanhthu = doanhthu;
            this.soluong = soluong;
            this.billdau = billdau;
            this.billcuoi = billcuoi;
        }

        public String getNguoidung() {
            return nguoidung;
        }

        public void setNguoidung(String nguoidung) {
            this.nguoidung = nguoidung;
        }

        public double getDoanhthu() {
            return doanhthu;
        }

        public void setDoanhthu(double doanhthu) {
            this.doanhthu = doanhthu;
        }

        public int getSoluong() {
            return soluong;
        }

        public void setSoluong(int soluong) {
            this.soluong = soluong;
        }

        public Date getBillDau() {
            return billdau;
        }

        public void setBillDau(Date billdau) {
            this.billdau = billdau;
        }

        public Date getBillCuoi() {
            return billcuoi;
        }

        public void setBillCuoi(Date billcuoi) {
            this.billcuoi = billcuoi;
        }
        
    }
}
