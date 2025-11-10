
package product.sales.report;
// QUESTION 1.1 & 1.2 - MAIN APPLICATION
// This main class uses both single and two-dimensional
// arrays to store product sales data. It also uses the
// ProductSales class to calculate totals, averages,
// maximum and minimum sales and display a report.

public class ProductSalesReport 
{

    
    public static void main(String[] args) 
    {
        // ===== Q.1.1: Using single and two-dimensional arrays =====
        int[][] salesData = {
            {300, 150, 700}, // Year 1
            {250, 200, 600}  // Year 2
        };

        // Create object of ProductSales class (Q.1.2)
        ProductSales ps = new ProductSales();

        // Calculate values using interface methods
        int totalSales = ps.TotalSales(salesData);
        double averageSales = ps.AverageSales(salesData);
        int maxSale = ps.MaxSale(salesData);
        int minSale = ps.MinSale(salesData);

        // ===== Display Report =====
        System.out.println("======================================");
        System.out.println("        PRODUCT SALES REPORT 2026     ");
        System.out.println("======================================");
        System.out.println("YEAR\tQ1\tQ2\tQ3");
        System.out.println("Year 1\t300\t150\t700");
        System.out.println("Year 2\t250\t200\t600");
        System.out.println("--------------------------------------");
        System.out.println("Total sales:   " + totalSales);
        System.out.printf("Average sales: %.0f%n", averageSales);
        System.out.println("Maximum sale:  " + maxSale);
        System.out.println("Minimum sale:  " + minSale);
        System.out.println("======================================");
        
    }
    
}
