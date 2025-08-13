package poly.cafe.dao;

import java.util.List;
import poly.cafe.entity.BillDetail;

public interface BillDetailDAO extends CrudDAO<BillDetail, Long>{
    public List<BillDetail> findByBillId(Long billId);
    public List<BillDetail> findByDrinkId(String drinkId);
}
