package poly.cafe.dao;

import java.util.Date;
import java.util.List;
import poly.cafe.entity.Bill;

public interface BillDAO extends CrudDAO<Bill, Long>{
    public List<Bill> findByUsername(String username);
    public List<Bill> findByCardId(Integer cardId);
    public Bill findServicingByCardId(Integer cardId);
    public List<Bill> findByTimeRange(Date from, Date to);
    public List<Bill> findByUserAndTimeRange(String username, Date from, Date to);
}
