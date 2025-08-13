package dao;

import entity.NguoiDung;
import java.util.List;

public interface NguoiDungDAO extends CrudDAO<NguoiDung, String>{

    public NguoiDung findByt(String username);


}
