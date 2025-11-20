package application;
/*
* Class: CMSC203
* Instructor: Ahmed Tarek
* Description: TwoDimRaggedArrayUtility is a utility class that reads, writes and computes values from a
* two-dimensional ragged array
* Due: 11/19/2025
* Platform/compiler: Javac
* I pledge that I have completed the programming
* assignment independently. I have not copied the code
* from a student or any source. I have not given my code
* to any student.
Print your Name here: Lokesh Sai Dasari
*/
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
/**
 * TwoDimRaggedArrayUtility is a A utility class that reads, writes and computes values from a
 * two-dimensional ragged array
 * @author Lokesh Sai Dasari
 * @version 1.0
 */
public final class TwoDimRaggedArrayUtility {
    private static final int MAX_ROWS = 10;
    private static final int MAX_COLS = 10;
    /**
     * No-args constructor.
     */
    public TwoDimRaggedArrayUtility() {
    }
    /**
     * Reads from a file and returns a ragged array of doubles.
     * @param file the file to read from
     * @return data a two-dimensional ragged array of doubles if the file is not empty,
     *         null if the file is empty
     * @throws FileNotFoundException if the file cannot be opened
     */
    public static double[][] readFile(File file) throws FileNotFoundException {
        Scanner scan = new Scanner(file);
        // temporary storage as Strings
        String[][] temp = new String[MAX_ROWS][MAX_COLS];
        int rowCount = 0;

        while (scan.hasNextLine() && rowCount < MAX_ROWS) {
            String line = scan.nextLine().trim();
            if (line.isEmpty()) {
                continue; 
            }

            String[] tokens = line.split("\\s+");
            int colCount = Math.min(tokens.length, MAX_COLS);

            for (int col = 0; col < colCount; col++) {
                temp[rowCount][col] = tokens[col];
            }
            rowCount++;
        }
        scan.close();

        // find number of valid rows
        if (rowCount == 0) {
            return null; 
        }

        double[][] data = new double[rowCount][];
        
        // for each row, determine column count and create ragged array
        for (int row = 0; row < rowCount; row++) {
            int colCount = 0;
            for (int col = 0; col < MAX_COLS; col++) {
                if (temp[row][col] != null) {
                    colCount++; 
                }
                else { 
                    break;
                }
            }

            data[row] = new double[colCount];
            for (int col = 0; col < colCount; col++) {
                data[row][col] = Double.parseDouble(temp[row][col]);
            }
        }
        return data;
    }

    /**
     * Writes the ragged array of doubles into the file.
     * Each row is on a separate line and each double is separated by a space.
     * @param data       two dimensional ragged array of doubles
     * @param outputFile the file to write to
     * @throws FileNotFoundException if outputFile is not valid
     */
    public static void writeToFile(double[][] data, File outputFile) throws FileNotFoundException {
        PrintWriter pw = new PrintWriter(outputFile);

        for (int row = 0; row < data.length; row++) {
            for (int col = 0; col < data[row].length; col++) {
                pw.print(data[row][col]);
                if (col < data[row].length - 1) {
                    pw.print(" ");
                }
            }
            pw.println();
        }
        pw.close();
    }

    /**
     * Returns the total of all the elements of the two dimensional array.
     * @param data the two dimensional array getting total of
     * @return the sum of all elements
     */
    public static double getTotal(double[][] data) {
        double total = 0.0;
        for (int row = 0; row < data.length; row++) {
            for (int col = 0; col < data[row].length; col++) {
                total += data[row][col];
            }
        }
        return total;
    }

    /**
     * Returns the average of the elements in the two dimensional array.
     * @param data the two dimensional array getting the average of
     * @return average (total / number of elements)
     */
    public static double getAverage(double[][] data) {
        double total = 0.0;
        int count = 0;

        for (int row = 0; row < data.length; row++) {
            for (int col = 0; col < data[row].length; col++) {
                total += data[row][col];
                count++;
            }
        }
        if (count == 0) {
            return 0.0; // defensive
        }
        return total / count;
    }

    /**
     * Returns the total of the selected row in the two dimensional array.
     * Index 0 refers to the first row.
     * @param data the two dimensional array
     * @param row  the row index (0 = first row)
     * @return the total of the row
     */
    public static double getRowTotal(double[][] data, int row) {
        double total = 0.0;
        for (int col = 0; col < data[row].length; col++) {
            total += data[row][col];
        }
        return total;
    }

    /**
     * Returns the total of the selected column in the two dimensional array.
     * Index 0 refers to the first column.
     * @param data the two dimensional array
     * @param col  the column index (0 = first column)
     * @return the total of the column
     */
    public static double getColumnTotal(double[][] data, int col) {
        double total = 0.0;
        for (int row = 0; row < data.length; row++) {
            if (col < data[row].length) {
                total += data[row][col];
            }
        }
        return total;
    }

    /**
     * Returns the largest element of the selected row in the two dimensional array.
     * @param data the two dimensional array
     * @param row  the row index (0 = first row)
     * @return the largest element of the row
     */
    public static double getHighestInRow(double[][] data, int row) {
        double highest = data[row][0];
        for (int col = 1; col < data[row].length; col++) {
            if (data[row][col] > highest) {
                highest = data[row][col];
            }
        }
        return highest;
    }

    /**
     * Returns the index of the largest element of the selected row in the array.
     * @param data the two dimensional array
     * @param row  the row index (0 = first row)
     * @return the column index of the largest element in the row
     */
    public static int getHighestInRowIndex(double[][] data, int row) {
        int index = 0;
        double highest = data[row][0];

        for (int col = 1; col < data[row].length; col++) {
            if (data[row][col] > highest) {
                highest = data[row][col];
                index = col;
            }
        }
        return index;
    }

    /**
     * Returns the smallest element of the selected row in the array.
     * @param data the two dimensional array
     * @param row  the row index (0 = first row)
     * @return the smallest element of the row
     */
    public static double getLowestInRow(double[][] data, int row) {
        double lowest = data[row][0];
        for (int col = 1; col < data[row].length; col++) {
            if (data[row][col] < lowest) {
                lowest = data[row][col];
            }
        }
        return lowest;
    }

    /**
     * Returns the index of the smallest element of the selected row in the array.
     * @param data the two dimensional array
     * @param row  the row index (0 = first row)
     * @return the column index of the smallest element in the row
     */
    public static int getLowestInRowIndex(double[][] data, int row) {
        int index = 0;
        double lowest = data[row][0];

        for (int col = 1; col < data[row].length; col++) {
            if (data[row][col] < lowest) {
                lowest = data[row][col];
                index = col;
            }
        }
        return index;
    }

    /**
     * Returns the largest element of the selected column in the array.
     * @param data the two dimensional array
     * @param col  the column index (0 = first column)
     * @return the largest element of the column
     */
    public static double getHighestInColumn(double[][] data, int col) {
        double highest = Double.NEGATIVE_INFINITY;
        boolean found = false;

        for (int row = 0; row < data.length; row++) {
            if (col < data[row].length) {
                if (!found || data[row][col] > highest) {
                    highest = data[row][col];
                    found = true;
                }
            }
        }
        if(found)
        	return highest;
        else 
        	return 0.0;
    }

    /**
     * Returns the index (row index) of the largest element of the selected column.
     * @param data the two dimensional array
     * @param col  the column index (0 = first column)
     * @return the row index of the largest element of the column, or -1 if none
     */
    public static int getHighestInColumnIndex(double[][] data, int col) {
        double highest = Double.NEGATIVE_INFINITY;
        int index = -1;

        for (int row = 0; row < data.length; row++) {
            if (col < data[row].length) {
                if (index == -1 || data[row][col] > highest) {
                    highest = data[row][col];
                    index = row;
                }
            }
        }

        return index;
    }

    /**
     * Returns the smallest element of the selected column in the array.
     * Rows that do not contain that column index are skipped.
     * @param data the two dimensional array
     * @param col  the column index (0 = first column)
     * @return the smallest element of the column
     */
    public static double getLowestInColumn(double[][] data, int col) {
        double lowest = Double.POSITIVE_INFINITY;
        boolean found = false;

        for (int row = 0; row < data.length; row++) {
            if (col < data[row].length) {
                if (!found || data[row][col] < lowest) {
                    lowest = data[row][col];
                    found = true;
                }
            }
        }
        if (found)
        	return lowest;
        else
        	return 0.0;
    }

    /**
     * Returns the index (row index) of the smallest element of the selected column.
     * @param data the two dimensional array
     * @param col  the column index (0 = first column)
     * @return the row index of the smallest element of the column, or -1 if none
     */
    public static int getLowestInColumnIndex(double[][] data, int col) {
        double lowest = Double.POSITIVE_INFINITY;
        int index = -1;

        for (int row = 0; row < data.length; row++) {
            if (col < data[row].length) {
                if (index == -1 || data[row][col] < lowest) {
                    lowest = data[row][col];
                    index = row;
                }
            }
        }
        return index;
    }

    /**
     * Returns the largest element in the two dimensional array.
     * @param data the two dimensional array
     * @return the largest element in the array
     */
    public static double getHighestInArray(double[][] data) {
        double highest = data[0][0];

        for (int row = 0; row < data.length; row++) {
            for (int col = 0; col < data[row].length; col++) {
                if (data[row][col] > highest) {
                    highest = data[row][col];
                }
            }
        }
        return highest;
    }

    /**
     * Returns the smallest element in the two dimensional array.
     * @param data the two dimensional array
     * @return the smallest element in the array
     */
    public static double getLowestInArray(double[][] data) {
        double lowest = data[0][0];

        for (int row = 0; row < data.length; row++) {
            for (int col = 0; col < data[row].length; col++) {
                if (data[row][col] < lowest) {
                    lowest = data[row][col];
                }
            }
        }
        return lowest;
    }
}
