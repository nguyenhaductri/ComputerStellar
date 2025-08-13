/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

import java.util.List;
import entity.Loai;
import util.XJdbc;
import util.XQuery;
import dao.LoaiDAO;

/**
 *
 * @author 6a3fs
 */
public class LoaiDAOImpl implements LoaiDAO{
    private final String createSql = "INSERT INTO Loai(Ma, Ten) VALUES(?, ?)";
    private final String updateSql = "UPDATE Loai SET Ten=? WHERE Ma=?";
    private final String deleteSql = "DELETE FROM Loai WHERE Ma=?";
    private final String findAllSql = "SELECT * FROM Loai";
    private final String findByIdSql = "SELECT * FROM Categories WHERE Id=?";
    @Override
    public Loai create(Loai entity){
        Object[] values = {
        entity.getMa(),
        entity.getTen(),
        };
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }

    @Override
    public void update(Loai entity) {
        Object[] values = {
        entity.getTen(),
        entity.getMa(),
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
