

package dao.impl;

import dao.RevenueDAO;
import entity.Revenue.ByCategory;
import entity.Revenue.ByUser;
import util.XQuery;

import java.util.Date;
import java.util.List;

public class RevenueDAOImpl implements RevenueDAO {

    @Override
    public List<ByCategory> getByCategory(Date begin, Date end) {
        String sql = """
            SELECT 
                l.Ten AS category,
                SUM(hdct.Gia * hdct.Soluong * (1 - hdct.Giamgia / 100.0)) AS revenue,
                SUM(hdct.Soluong) AS quantity,
                MIN(hdct.Gia * (1 - hdct.Giamgia / 100.0)) AS minPrice,
                MAX(hdct.Gia * (1 - hdct.Giamgia / 100.0)) AS maxPrice,
                AVG(hdct.Gia * (1 - hdct.Giamgia / 100.0)) AS avgPrice
            FROM HoaDonChiTiet hdct
            JOIN HoaDon hd ON hd.Ma = hdct.Mahoadon
            JOIN MayTinh mt ON mt.Ma = hdct.Mamaytinh
            JOIN Loai l ON l.Ma = mt.Maloai
            WHERE hd.TrangThai = 1
              AND hd.Ngayban IS NOT NULL
              AND hd.Ngayban BETWEEN ? AND ?
            GROUP BY l.Ten
            ORDER BY revenue DESC
        """;
        return XQuery.getBeanList(ByCategory.class, sql, begin, end);
    }

    @Override
    public List<ByUser> getByUser(Date begin, Date end) {
        String sql = """
            SELECT 
                nd.TenThat AS [user],
                SUM(hdct.Gia * hdct.Soluong * (1 - hdct.Giamgia / 100.0)) AS revenue,
                SUM(hdct.Soluong) AS quantity,
                MIN(hd.Ngayban) AS firstTime,
                MAX(hd.Ngayban) AS lastTime
            FROM HoaDonChiTiet hdct
            JOIN HoaDon hd ON hd.Ma = hdct.Mahoadon
            JOIN NguoiDung nd ON nd.Ma = hd.Nguoiban
            WHERE hd.TrangThai = 1
              AND hd.Ngayban IS NOT NULL
              AND hd.Ngayban BETWEEN ? AND ?
            GROUP BY nd.TenThat
            ORDER BY revenue DESC
        """;
        return XQuery.getBeanList(ByUser.class, sql, begin, end);
    }
}

