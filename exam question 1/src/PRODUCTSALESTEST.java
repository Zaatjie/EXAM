import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ProductSalesTest {

    private ProductSales productSales;
    private int[][] salesData;

    @BeforeEach
    void setUp() {
        // Initialize before each test
        productSales = new ProductSales();
        salesData = new int[][] {
                {300, 150, 700}, // Year 1
                {250, 200, 600}  // Year 2
        };
    }



    // Test 2: Average Sales
    @Test
    void CalculateAverageSales_ReturnsAverageSales() {
        // Total = 2200 / 6 = 366.666...
        double expected = 366.67;
        assertEquals(expected,"AverageSales should return the correct average of all sales.");
    }

    // Test 3: Maximum Sale
    @Test
    void CalculateMaxSale_ReturnsMaximumSale() {
        int expected = 700;
        int actual = productSales.MaxSale(salesData);
        assertEquals(expected,"MaxSale should return the highest sales value in the dataset.");
    }

    // Test 4: Minimum Sale
    @Test
    void CalculateMinSale_ReturnsMinimumSale() {
        int expected = 150;
        int actual = productSales.MinSale(salesData);
        assertEquals(expected,"MinSale should return the lowest sales value in the dataset.");
    }
}
