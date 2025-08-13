package poly.cafe.dao.impl;


import java.util.List;
import dao.CardDAO;
import entity.Card;
import util.XJdbc;
import util.XQuery;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 6a3fs
 */
public class CardDAOImpl implements CardDAO{
    private final String createSql = "insert into Cards (Id, Status) values (?, ?)";
    private final String updateSql = "update Cards set Status = ? where Id = ?";
    private final String deleteSql = "delete from Cards where Id = ?";
    private final String findAllSql = "select * from Cards";
    private final String findByIdSql = "select * from Cards where Id = ?";
    @Override
    public Card create(Card entity) {
        Object[] values = {
            entity.getId(),
            entity.getStatus()
        };
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }

    @Override
    public void update(Card entity) {
        Object[] values = {
            entity.getStatus(),
            entity.getId()
        };
        XJdbc.executeUpdate(updateSql, values);
    }

    @Override
    public void deleteById(Integer id) {
        XJdbc.executeUpdate(deleteSql, id);
    }

    @Override
    public List<Card> findAll() {
        return XQuery.getBeanList(Card.class, findAllSql);
    }

    @Override
    public Card findById(Integer id) {
        return XQuery.getSingleBean(Card.class,findByIdSql, id);
    }
}
