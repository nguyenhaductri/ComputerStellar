/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

//import entity.LinhKien;
import dao.LinhKienDAO;
import entity.LinhKien;
import java.util.Arrays;
import java.util.List;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author Admin
 */
public class LinhKienDAOImpl implements LinhKienDAO{
    private final String createSql = "insert into LinhKien values (?,?,?,?,?,?,?,?,?,?,?)";
//    private final String createSql = "update LinhKien set Ten = ?, Gia = ?, GiamGia = ?, GioiHan = ?, Cosan = ?, Loai = ?, DDQT1 = ?, DDQT2 = ?, Hang = ?, Anh = ?, Mota = ? where Ma = ?";
    private final String updateSql = "update LinhKien set Ten = ?, Gia = ?, GiamGia = ?, GioiHan = ?, Cosan = ?, Loai = ?, DDQT1 = ?, DDQT2 = ?, Hang = ?, Anh = ?, Mota = ? where Ma = ?";
    private final String deleteSql = "DELETE FROM LinhKien WHERE Ma=?";
    private final String findAllSql = "SELECT * FROM LinhKien";
    private final String findByIdSql = "SELECT * FROM LinhKien WHERE Ma=?";
    
        public LinhKien create(LinhKien entity) {
        Object[] values ={
//            entity.getMa(),
            entity.getTen(),
            entity.getGia(),
            entity.getGiamgia(),
            entity.getGioihan(),
            entity.getCosan(),
            entity.getLoai(),
            entity.getDdqt1(),
            entity.getDdqt2(),
            entity.getHang(),
            entity.getAnh(),
            entity.getMota(),
        };
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }
        public void update(LinhKien entity) {
            
        Object[] values ={
            entity.getTen(),
            entity.getGia(),
            entity.getGiamgia(),
            entity.getGioihan(),
            entity.getCosan(),
            entity.getLoai(),
            entity.getDdqt1(),
            entity.getDdqt2(),
            entity.getHang(),
            entity.getAnh(),
            entity.getMota(),
            entity.getMa(),
        };
        System.out.println("Cập nhật với các giá trị: " + Arrays.toString(values));
        XJdbc.executeUpdate(updateSql, values);
        System.out.printf("?");
    }
        
    public void deleteById(String id) {
        XJdbc.executeUpdate(deleteSql, id);
    }
    
    public List< LinhKien> findAll() {
    return XQuery.getBeanList(LinhKien.class, findAllSql);
    }
        public LinhKien findById(String id) {
    return XQuery.getSingleBean(LinhKien.class, findByIdSql, id);
    }
}