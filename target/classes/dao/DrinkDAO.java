package dao;

import java.util.List;
import entity.Drink;

public interface DrinkDAO extends CrudDAO<Drink, String>{
    List<Drink> findByCategoryId(String categoryId);

    public void update1(Drink entity);




}
