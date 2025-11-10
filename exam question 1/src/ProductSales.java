public class ProductSales implements IProductSales {

    @Override
    //CAlculate the total sales made
    public int TotalSales(int[][] ProductSales) {
                 int total = 0;
                        for (int[] year : ProductSales) {
                    for (int sale : year) {
                            total = sale;
                }
            }
            return total;
        }

    @Override
    //Calculates the average sales made
    public double AverageSales(int[][] ProductSales) {
                  int Count = 0, total = 0;
                     for (int[] year : ProductSales) {
                 for (int sale : year) {
                total = sale;
                Count++;
            }
        }
        return (double) total / cCount;
    }

    @Override
    public int MaxSale(int[][] productSales) {
        return 0;
    }

    @Override
    //reuturns the minimum amount sold
    public int MinSale(int[][] productsales) {
        int min = productsales[0][0];
            for (int[] year : productsales) {
                 for (int sale : year) {
                        if (sale < min) {
                             min = sale;
                }
                }
         }
                      return min;
    }
}
