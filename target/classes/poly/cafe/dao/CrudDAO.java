package poly.cafe.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import poly.cafe.util.XJdbc;

/**
 * API truy vấn và thao tác dữ liệu cơ bản
 *
 * @param <T> kiểu thực thể
 * @param <ID> kiểu trường khóa của thực thể
 * @author Poly
 * @version 1.0
 */
public interface CrudDAO<T, ID> {

    T create(T entity);
    void update(T entity);
    void deleteById(ID id);
    List<T> findAll();
    T findById(ID id);
}