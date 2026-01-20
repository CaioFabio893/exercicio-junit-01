package tests;

import entities.Financing;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FinancingTests {

    @Test
    public void constructorShouldCreateObjectWhenValidData(){

        Financing f = new Financing(100000.0, 2000.0, 80);

        Assertions.assertEquals(100000.0, f.getTotalAmount());
        Assertions.assertEquals(2000.0, f.getIncome());
        Assertions.assertEquals(80, f.getMonths());

    }

    @Test
    public void constructorShouldThrowIllegalArgumentExceptionWhenInvalidData(){

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Financing f = new Financing(100000.0, 2000.0, 20);

        });
    }

    @Test
    public void setTotalAmountShouldSetDataWhenValidData() {

        Financing f = new Financing(100000.0, 2000.0, 80);

        f.setTotalAmount(20000.0);

        Assertions.assertEquals(20000.0, f.getTotalAmount());
    }

    @Test
    public void setTotalAmountShouldThrowIllegalArgumentExceptionWhenInvalidData(){

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Financing f = new Financing(100000.0, 2000.0, 20);
            f.setTotalAmount(1100000.0);
        });
    }


    @Test
    public void setIncomeAmountShouldSetDataWhenValidData() {

        Financing f = new Financing(100000.0, 2000.0, 80);

        f.setIncome(40000.0);

        Assertions.assertEquals(40000.0, f.getIncome());
    }

    @Test
    public void setIncomeAmountShouldThrowIllegalArgumentExceptionWhenInvalidData(){

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Financing f = new Financing(100000.0, 2000.0, 20);
            f.setIncome(1000.0);
        });
    }


    @Test
    public void setMonthsAmountShouldSetDataWhenValidData() {

        Financing f = new Financing(100000.0, 2000.0, 80);

        f.setMonths(100);

        Assertions.assertEquals(100, f.getMonths());
    }

    @Test
    public void setMonthsAmountShouldThrowIllegalArgumentExceptionWhenInvalidData(){

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Financing f = new Financing(100000.0, 2000.0, 20);
            f.setMonths(10);
        });
    }

    @Test
    public  void entryShouldCalculateEntryCorrectly(){

        Financing f = new Financing(100000.0, 2000.0, 80);

        Assertions.assertEquals(20000.0, f.entry());
    }


    @Test
    public  void quotaShouldCalculateEntryCorrectly(){

        Financing f = new Financing(100000.0, 2000.0, 80);

        Assertions.assertEquals(1000.0, f.quota());
    }

}
