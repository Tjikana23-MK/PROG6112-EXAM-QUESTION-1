
package product.sales.report;

// QUESTION 1.2 - CLASS IMPLEMENTATION
// This class implements the IProductSales interface
// and provides method definitions for each calculation.

public class ProductSales implements IProductSales 
{

    // Calculate total sales for all years and quarters
    @Override
    public int TotalSales(int[][] productSales) 
    {
        int total = 0;
        for (int[] year : productSales) 
        {
            for (int sale : year) 
            {
                total += sale;
            }
        }
        return total;
    }

    // Calculate average sales
    @Override
    public double AverageSales(int[][] productSales) 
    {
        int total = 0;
        int count = 0;
        for (int[] year : productSales) {
            for (int sale : year) {
                total += sale;
                count++;
            }
        }
        return (double) total / count;
    }

    // Find maximum sale
    @Override
    public int MaxSale(int[][] productSales) 
    {
        int max = productSales[0][0];
        for (int[] year : productSales) {
            for (int sale : year) {
                if (sale > max) {
                    max = sale;
                }
            }
        }
        return max;
    }

    // Find minimum sale
    @Override
    public int MinSale(int[][] productSales) 
    {
        int min = productSales[0][0];
        for (int[] year : productSales) {
            for (int sale : year) {
                if (sale < min) {
                    min = sale;
                }
            }
        }
        return min;
    }
}
