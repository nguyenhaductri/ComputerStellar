package ui.manager;

import entity.HoaDon;

public interface BillController extends CrudController<HoaDon>{
    void fillBillDetails();
    void selectTimeRange();
}

