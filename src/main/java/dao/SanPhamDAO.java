package dao;

import java.util.List;
import entity.SanPham;

public interface SanPhamDAO extends CrudDAO<SanPham, String>{
    List<SanPham> findByCategoryId(String categoryId);

    public void update1(SanPham entity);




}
