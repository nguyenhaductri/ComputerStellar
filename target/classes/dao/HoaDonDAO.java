package dao;

import java.util.Date;
import java.util.List;
import entity.HoaDon;

public interface HoaDonDAO extends CrudDAO<HoaDon, Long>{
//    public List<HoaDon> findByUsername(String username);
//    public List<HoaDon> findByCardId(Integer cardId);
//    public HoaDon findServicingByCardId(Integer cardId);
    public List<HoaDon> findByTimeRange(Date from, Date to);
//    public List<HoaDon> findByUserAndTimeRange(int Ma, Date from, Date to);

//    public void deletetrangthai();

    public void update1(HoaDon entity);

    public void deletetrangthai(int i);

    public void create1(HoaDon entity);

    public void update2(HoaDon bill);
}
