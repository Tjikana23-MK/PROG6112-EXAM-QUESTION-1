
package product.sales.report;
// QUESTION 1.2 - INTERFACE DECLARATION
// This interface defines the methods for calculating
// total, average, maximum, and minimum product sales.


public interface IProductSales
{
   int TotalSales(int[][] productSales);

    double AverageSales(int[][] productSales);

    int MaxSale(int[][] productSales);

    int MinSale(int[][] productSales); 
    
    
}
