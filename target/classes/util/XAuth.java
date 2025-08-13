package util;

import entity.NguoiDung;

public class XAuth {
    public static NguoiDung user = NguoiDung.builder()
            .Ma(1)
            .Tendangnhap("Administrator")
            .Tenthat("Administrator")
            .Sdt("0987654321")
            .Email("admin@gmail.com")
            .Matkhau("123")
            .Kichhoat(true)
            .Avata("1.jpg")
            .Vaitro(0)
            .build();
}