package ui.manager;

import entity.LinhKien;
import ui.manager.CrudController;

public interface ControllerSanPham extends CrudController<LinhKien>{
    void fillCategories();
    void chooseFile();
}

