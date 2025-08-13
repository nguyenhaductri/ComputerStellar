package dao;

import entity.HoaDon;
import entity.KhachHang;
import entity.NguoiDung;
import java.util.List;

public interface KhachHangDAO extends CrudDAO<KhachHang, String>{

    public void updateDiem(KhachHang entity);

    public List<KhachHang> findAllNa();


}
