package dao;

import entity.HoaDon;
import java.util.List;
import util.XQuery;


public class LichSuDAO {

    public List<HoaDon> getLichSu(long maHoaDonGoc) {
        String sql = "SELECT * FROM HoaDon WHERE Mahoadoncu = ? ORDER BY Ngaytao DESC";
        return XQuery.getBeanList(HoaDon.class, sql, maHoaDonGoc);
    }
    public List<HoaDon> getGoc(long maHoaDonGoc) {
        String sql = "SELECT * FROM HoaDon WHERE Ma = ?";
        return XQuery.getBeanList(HoaDon.class, sql, maHoaDonGoc);
    }
}
