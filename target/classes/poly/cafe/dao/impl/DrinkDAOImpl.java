/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.cafe.dao.impl;

import java.util.List;
import dao.DrinkDAO;
import entity.Drink;
import util.XJdbc;
import util.XQuery;

/*
 *
 * @author 6a3fs
 */
public class DrinkDAOImpl implements DrinkDAO{
    private final String createSql = "insert into Drinks values (?,?,?,?,?,?,?)";
    private final String updateSql = "update Drinks set Name = ?, UnitPrice = ?, Discount = ?, Image = ?, Available = ?, CategoryId = ? where Id = ?";
    private final String deleteSql = "DELETE FROM Drinks WHERE Id=?";
    private final String findAllSql = "…";
    private final String findByIdSql = "…";
    private final String findByCategoryIdSql = "SELECT * FROM Drinks WHERE CategoryId=?";
    @Override
    public Drink create(Drink entity) {
        Object[] values ={
            entity.getId(),
            entity.getName(),
            entity.getUnitPrice(),
            entity.getDiscount(),
            entity.getImage(),
            entity.isAvailable(),
            entity.getCategoryId()
        };
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }
    @Override
    public void update(Drink entity) {
        Object[] values ={
            
            entity.getName(),
            entity.getUnitPrice(),
            entity.getDiscount(),
            entity.getImage(),
            entity.isAvailable(),
            entity.getCategoryId(),
            entity.getId()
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
