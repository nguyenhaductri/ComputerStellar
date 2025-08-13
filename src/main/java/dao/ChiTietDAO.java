package dao;

import java.util.List;
import entity.HoaDonChiTiet;

public interface ChiTietDAO extends CrudDAO<HoaDonChiTiet, Long>{
//    public List<HoaDonChiTiet> findByBillId(Long billId);
//    public List<HoaDonChiTiet> findByDrinkId(String drinkId);

    public void updategia(HoaDonChiTiet entity);
}
