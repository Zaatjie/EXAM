public class ProductSales implements iProductSales{
    @Override
    public int[][] GetProductSales() {
        return new int[0][];
    }

    @Override
    public int GetTotalSales() {
        return 0;
    }

    @Override
    public int GetSalesOverLimit() {
        return 0;
    }

    @Override
    public int GetSalesUnderlimit() {
        return 0;
    }

    @Override
    public int GetProductsProcessed() {
        return 0;
    }

    @Override
    public double GetAverageSales() {
        return 0;
    }
}
