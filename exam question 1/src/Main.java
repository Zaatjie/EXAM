public class Main {
    public static void main(String[] args) {
        String[] years = {"Year 1", "Year 2"};
        String[] quarters = {"quarter 1", "quarter 2", "Quarter 3"};
        int[][] productSales = {
                {300, 150, 700}, // this is year 1
                {250, 200, 600} //this is year 2
        };

        ProductSales ps = new ProductSales();

        System.out.println("PRODUCT SALES REPORT - 2025");
        System.out.println("------------------------------------------------");
        System.out.printf("%-10s %-10s %-10s \n", "", quarters[0], quarters[1], quarters[2]);
        System.out.println("------------------------------------------------");

        for (int i = 0; i < years.length; i++) {
            System.out.printf("%-10s", years[i]);
                    for (int j = 0; j < quarters.length; j++) {
                            System.out.printf("%-10d", productSales[i][j]);
                            }
            System.out.println("");
        }

        System.out.println("------------------------------------------------");
        System.out.println("PRODUCT SALES REPORT - 2025");
        System.out.println("Total Sales: " + ps.TotalSales(productSales));
        System.out.println("Average Sales: " + ps.AverageSales(productSales));
        System.out.println("Maximum Sale: " + ps.MaxSale(productSales));
        System.out.println("Minimum Sale: " + ps.MinSale(productSales));
    }
}