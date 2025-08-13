package dao;

import java.util.Date;
import java.util.List;
import entity.DoanhThu;
import entity.ThongKe;

public interface ThongKeDAO{

    List<ThongKe.ByCategory> getByCategory(Date begin, Date end);

    List<ThongKe.ByUser> getByUser(Date begin, Date end);
}
