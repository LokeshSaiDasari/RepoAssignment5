package application;
/*
* Class: CMSC203
* Instructor: Ahmed Tarek
* Description: Holiday Bonus calculates bonus amounts for stores based on their sales across different 
* categories using the data provided by the utility class.
* Due: 11/19/2025
* Platform/compiler: Javac
* I pledge that I have completed the programming
* assignment independently. I have not copied the code
* from a student or any source. I have not given my code
* to any student.
Print your Name here: Lokesh Sai Dasari
*/


/**
 * Holiday Bonus calculates bonus amounts for stores based on their sales across different 
 * categories using the data provided by the utility class.
 * @author Lokesh Sai Dasari
 * @version 1.0
 */
public class HolidayBonus {
    public static final double HIGHEST_BONUS = 5000.0;
    public static final double LOWEST_BONUS  = 1000.0;
    public static final double OTHER_BONUS   = 2000.0;

    /**
     * no-args constructor.
     */
    public HolidayBonus() {
    }

    /**
     * Calculates the holiday bonus for each store.
     * For each category, the store with the highest positive salesgets HIGHEST_BONUS
     * The store with the lowest positive sales gets LOWEST_BONUS. 
     * All other stores with positive sales in that category get OTHER_BONUS
     * Stores with zero or negative sales in a category receive no bonus
     * for that category.
     * @param data the two dimensional array of store sales
     * @return an array of the bonus for each store (same length as data.length)
     */
    public static double[] calculateHolidayBonus(double[][] data) {
        if (data == null || data.length == 0) {
            return new double[0];
        }

        int numStores = data.length;
        double[] bonuses = new double[numStores];

        // Determine maximum number of categories
        int maxCols = 0;
        for (int row = 0; row < numStores; row++) {
            if (data[row] != null && data[row].length > maxCols) {
                maxCols = data[row].length;
            }
        }

        // Process each category independently
        for (int col = 0; col < maxCols; col++) {
            double highest = Double.NEGATIVE_INFINITY;
            double lowest  = Double.POSITIVE_INFINITY;
            int highestIndex = -1;
            int lowestIndex  = -1;
            boolean hasPositive = false;

            // Find highest and lowest, separately track whether there is at least one positive.
            for (int row = 0; row < numStores; row++) {
                if (data[row] != null && col < data[row].length) {
                    double value = data[row][col];

                    if (value > highest) {
                        highest = value;
                        highestIndex = row;
                    }
                    if (value < lowest) {
                        lowest = value;
                        lowestIndex = row;
                    }
                    if (value > 0) {
                        hasPositive = true;
                    }
                }
            }

            // no bonuses for this column, if there are no positive values
            if (!hasPositive) {
                continue;
            }

            // Assign bonuses only to stores with positive values
            for (int row = 0; row < numStores; row++) {
                if (data[row] != null && col < data[row].length) {
                    double value = data[row][col];

                    if (value > 0) {
                        if (row == highestIndex) {
                            bonuses[row] += HIGHEST_BONUS;
                        } else if (row == lowestIndex) {
                            bonuses[row] += LOWEST_BONUS;
                        } else {
                            bonuses[row] += OTHER_BONUS;
                        }
                    }
                }
            }
        }
        return bonuses;
    }
    /**
     * Calculates the total of all holiday bonuses.
     * @param data the two dimensional array of store sales
     * @return the total of all holiday bonuses
     */
    public static double calculateTotalHolidayBonus(double[][] data) {
        double[] bonuses = calculateHolidayBonus(data);
        double total = 0.0;
        for (double b : bonuses) {
            total += b;
        }
        return total;
    }
}

