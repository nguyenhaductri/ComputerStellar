/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

import java.util.List;
import dao.DrinkDAO;
import entity.Drink;
import util.XJdbc;
import util.XQuery;

/*
 *
 * @author 6a3fs
 */
public abstract class DrinkDAOImpl implements DrinkDAO{
    private final String createSql = "insert into MayTinh values (?,?,?,?,?,?,?,?,?)";
    private final String updateSql = "update MayTinh set Ten = ?, Gia = ?, Giamgia = ?, Gioihan = ?, Anh = ?, Cosan = ?, Maloai = ?, Mota = ?, Hang = ? where Ma = ?";
    private final String update1Sql = "update MayTinh set Cosan = ? where Ma = ?";
    private final String deleteSql = "DELETE FROM MayTinh WHERE Ma=?";
    private final String findAllSql = "SELECT * FROM MayTinh";
    private final String findByIdSql = "…";
    private final String findByCategoryIdSql = "SELECT * FROM MayTinh WHERE Maloai=?";
    @Override
    public Drink create(Drink entity) {
        Object[] values ={
//            entity.getMa(),
            entity.getTen(),
            entity.getGia(),
            entity.getGiamgia(),
            entity.getGioihan(),
            entity.getAnh(),
            entity.getCosan(),
            entity.getMaloai(),
            entity.getMota(),
            entity.getHang(),
        };
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }

    public void update1(Drink entity) {
        
//        System.out.println(Cosan);
        Object[] values ={
           entity.getCosan(),
           entity.getMa()
        };
        XJdbc.executeUpdate(update1Sql, values);
    }
    
    public void update(Drink entity) {
        Object[] values ={
            entity.getTen(),
            entity.getGia(),
            entity.getGiamgia(),
            entity.getGioihan(),
            entity.getAnh(),
            entity.getCosan(),
            entity.getMaloai(),
            entity.getMota(),
            entity.getHang(),
            entity.getMa(),
        };
        XJdbc.executeUpdate(updateSql, values);
    }
    
    @Override
    public void deleteById(String id) {
        XJdbc.executeUpdate(deleteSql, id);
    }
    @Override
    public List< Drink> findAll() {
    return XQuery.getBeanList(Drink.class, findAllSql);
    }
    @Override
    public Drink findById(String id) {
    return XQuery.getSingleBean(Drink.class, findByIdSql, id);
    }
    @Override
    public List<Drink> findByCategoryId(String categoryId) {
    return XQuery.getBeanList(Drink.class, findByCategoryIdSql, categoryId);
 } 
}
