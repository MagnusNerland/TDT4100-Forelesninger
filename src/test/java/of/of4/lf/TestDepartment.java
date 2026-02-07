package of.of4.lf;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestDepartment {
    Department salg;

    @BeforeEach
    void setUpDepartment() {
        this.salg = new Department();
    }

    @Test
    void testConstructor() {
        assertNull(salg.getParent());
        Department salgOst = new Department(salg);
        assertEquals(salg, salgOst.getParent());
    }

    @Test
    void testError() {
        Employee mathias =  new Employee(salg);

        assertDoesNotThrow(() -> {mathias.quit();});

        assertThrows(IllegalStateException.class, () -> {mathias.quit();});
    }
}
