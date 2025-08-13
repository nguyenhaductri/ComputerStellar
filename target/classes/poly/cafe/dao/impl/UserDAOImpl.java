/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.cafe.dao.impl;

import java.util.List;
import dao.UserDAO;
import entity.NguoiDung;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author 6a3fs
 */
public class UserDAOImpl implements UserDAO{
    private final String createSql = "insert into Users (Username, Password, Enabled, Fullname, Photo, Manager) values (?,?,?,?,?,?)";
    private final String updateSql = "update Users set  Password=?, Enabled=?, Fullname=?, Photo=?, Manager=? where Username=?";
    private final String deleteSql = "delete from Users where Username=?";
    private final String findAllSql = "select * from Users";
    private final String findByIdSql = "select * from Users where Username=?";
    @Override
    public NguoiDung create(NguoiDung entity) {
    Object[] values = {
            entity.getUsername(),
            entity.getPassword(),
            entity.isEnabled(),
            entity.getFullname(),
            entity.getPhoto(),
            entity.isManager()
        };
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }
    @Override
    public void update(NguoiDung entity) {
        Object[] values = {
            entity.getPassword(),
            entity.isEnabled(),
            entity.getFullname(),
            entity.getPhoto(),
            entity.isManager(),
            entity.getUsername()
        };
        XJdbc.executeUpdate(updateSql, values);
    }
    @Override
    public void deleteById(String id) {
        XJdbc.executeUpdate(deleteSql, id);
    }
    @Override
    public List< NguoiDung> findAll() {
        return XQuery.getBeanList(NguoiDung.class, findAllSql);
    }
    @Override
    public NguoiDung findById(String id) {
        return XQuery.getSingleBean(NguoiDung.class, findByIdSql, id);
    }
}
