package ui.manager;

import entity.HoaDon;

public interface ControllerHoaDon extends CrudController<HoaDon>{
    void fillBillDetails();
    void selectTimeRange();
}

