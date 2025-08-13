package ui.manager;

import entity.LinhKien;
import ui.manager.CrudController;

public interface ComputerController extends CrudController<LinhKien>{
    void fillCategories();
    void chooseFile();
}

