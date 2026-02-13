import org.example.ThingsStock;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ExceptionControlTest {

    @Test
    void ArrayIndexOutOfBoundsExceptionInThingsStockTest(){
        ThingsStock thingsStock = new ThingsStock("Cosa1", "Cosa2", "Cosa3");
        assertThrows(IndexOutOfBoundsException.class, () -> thingsStock.getStockThingByIndex(4));
    }

}
