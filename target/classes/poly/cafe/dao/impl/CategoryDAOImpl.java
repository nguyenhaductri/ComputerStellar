/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.cafe.dao.impl;

import java.util.List;
import dao.CategoryDAO;
import entity.Loai;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author 6a3fs
 */
public class CategoryDAOImpl implements CategoryDAO{
    private final String createSql = "INSERT INTO Categories(Id, Name) VALUES(?, ?)";
    private final String updateSql = "UPDATE Categories SET Name=? WHERE Id=?";
    private final String deleteSql = "DELETE FROM Categories WHERE Id=?";
    private final String findAllSql = "SELECT * FROM Categories";
    private final String findByIdSql = "SELECT * FROM Categories WHERE Id=?";
    @Override
    public Loai create(Loai entity){
        Object[] values = {
        entity.getId(),
        entity.getName()
        };
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }

    @Override
    public void update(Loai entity) {
        Object[] values = {
            entity.getName(),
            entity.getId()
        };
        XJdbc.executeUpdate(updateSql, values);
    }

    @Override
    public void deleteById(String id) {
        XJdbc.executeUpdate(deleteSql, id);
    }

    @Override
    public List<Loai> findAll() {
        return XQuery.getBeanList(Loai.class, findAllSql);
    }

    @Override
    public Loai findById(String id) {
        return XQuery.getSingleBean(Loai.class, findByIdSql, id);
    }
}
