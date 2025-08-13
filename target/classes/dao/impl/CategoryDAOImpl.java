/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

import java.util.List;
import dao.CategoryDAO;
import entity.Dong;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author 6a3fs
 */
public class CategoryDAOImpl implements CategoryDAO{
    private final String createSql = "INSERT INTO Dong(Ma, Ten, Loai) VALUES(?, ?,?)";
    private final String updateSql = "UPDATE Dong SET Ten=?, Loai=? WHERE Ma=?";
    private final String deleteSql = "DELETE FROM Dong WHERE Ma=?";
    private final String findAllSql = "SELECT * FROM Dong";
    private final String findByIdSql = "SELECT * FROM Categories WHERE Id=?";
    @Override
    public Dong create(Dong entity){
        Object[] values = {
        entity.getMa(),
        entity.getTen(),
        entity.isLoai() 
        };
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }

    @Override
    public void update(Dong entity) {
        Object[] values = {
        entity.getTen(),
        entity.isLoai(),
        entity.getMa(),
        };
        XJdbc.executeUpdate(updateSql, values);
    }

    @Override
    public void deleteById(String id) {
        XJdbc.executeUpdate(deleteSql, id);
    }

    @Override
    public List<Dong> findAll() {
        return XQuery.getBeanList(Dong.class, findAllSql);
    }

    @Override
    public Dong findById(String id) {
        return XQuery.getSingleBean(Dong.class, findByIdSql, id);
    }
}
