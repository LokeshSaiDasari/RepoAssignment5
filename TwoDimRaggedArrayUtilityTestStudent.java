package application;
/*
* Class: CMSC203
* Instructor: Ahmed Tarek
* Description: JUnit tests for TwoDimRaggedArrayUtility methods.
* Due: 11/19/2025
* Platform/compiler: Javac
* I pledge that I have completed the programming
* assignment independently. I have not copied the code
* from a student or any source. I have not given my code
* to any student.
Print your Name here: Lokesh Sai Dasari
*/

import static org.junit.Assert.*;
import org.junit.Test;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Arrays;

/**
 * JUnit tests for TwoDimRaggedArrayUtility methods.
 * @author Lokesh Sai Dasari
 * @version 1.0
 */
public class TwoDimRaggedArrayUtilityTestStudent {
    // Shared ragged test data
    private static final double[][] DATA = {
            { 1.0,  2.0,  3.0          },   // row 0
            { 4.0,  5.0                 },   // row 1
            { 6.0,  7.0,  8.0,  9.0     }    // row 2
    };

    // Another array including negatives
    private static final double[][] NEG_DATA = {
            { -1.0, -2.0, 3.0 },
            {  0.0,  5.0      },
            { -6.0           }
    };

    @Test
    /**
     * Test for total of all the elements from the two-dimensional array
     */
    public void testGetTotal() {
        double total = TwoDimRaggedArrayUtility.getTotal(DATA);
        assertEquals(45.0, total, 0.0001);
    }

    @Test
    /**
     * Test for the average value for an element
     */
    public void testGetAverage() {
        double avg = TwoDimRaggedArrayUtility.getAverage(DATA);
        assertEquals(5.0, avg, 0.0001);
    }

    @Test
    /**
     * Test for the total from a given row in the array
     */
    public void testGetRowTotal() {
        assertEquals(1.0 + 2.0 + 3.0, TwoDimRaggedArrayUtility.getRowTotal(DATA, 0), 0.0001);
        assertEquals(4.0 + 5.0, TwoDimRaggedArrayUtility.getRowTotal(DATA, 1), 0.0001);
        assertEquals(6.0 + 7.0 + 8.0 + 9.0,TwoDimRaggedArrayUtility.getRowTotal(DATA, 2), 0.0001);
    }

    @Test
    /**
     * Test for the total from a given column in the array
     */
    public void testGetColumnTotal() {
        assertEquals(11.0, TwoDimRaggedArrayUtility.getColumnTotal(DATA, 0), 0.0001);
        assertEquals(14.0, TwoDimRaggedArrayUtility.getColumnTotal(DATA, 1), 0.0001);
        assertEquals(11.0, TwoDimRaggedArrayUtility.getColumnTotal(DATA, 2), 0.0001);
        assertEquals(9.0, TwoDimRaggedArrayUtility.getColumnTotal(DATA, 3), 0.0001);
    }

    @Test
    /**
     * Tests for the highest value in a row and its corresponding index
     */
    public void testGetHighestInRowAndIndex() {
        assertEquals(3.0, TwoDimRaggedArrayUtility.getHighestInRow(DATA, 0), 0.0001);
        assertEquals(2, TwoDimRaggedArrayUtility.getHighestInRowIndex(DATA, 0));

        assertEquals(5.0, TwoDimRaggedArrayUtility.getHighestInRow(DATA, 1), 0.0001);
        assertEquals(1, TwoDimRaggedArrayUtility.getHighestInRowIndex(DATA, 1));

        assertEquals(9.0, TwoDimRaggedArrayUtility.getHighestInRow(DATA, 2), 0.0001);
        assertEquals(3, TwoDimRaggedArrayUtility.getHighestInRowIndex(DATA, 2));
    }

    @Test
    /**
     * Tests for the lowest value in a row and its corresponding index
     */
    public void testGetLowestInRowAndIndex() {
        // tests negatives
        assertEquals(-2.0, TwoDimRaggedArrayUtility.getLowestInRow(NEG_DATA, 0), 0.0001);
        assertEquals(1, TwoDimRaggedArrayUtility.getLowestInRowIndex(NEG_DATA, 0));

        assertEquals(0.0, TwoDimRaggedArrayUtility.getLowestInRow(NEG_DATA, 1), 0.0001);
        assertEquals(0, TwoDimRaggedArrayUtility.getLowestInRowIndex(NEG_DATA, 1));

        assertEquals(-6.0, TwoDimRaggedArrayUtility.getLowestInRow(NEG_DATA, 2), 0.0001);
        assertEquals(0, TwoDimRaggedArrayUtility.getLowestInRowIndex(NEG_DATA, 2));
    }

    @Test
    /**
     * Tests for the highest value in a column and its corresponding index
     */
    public void testGetHighestInColumnAndIndex() {
        assertEquals(6.0, TwoDimRaggedArrayUtility.getHighestInColumn(DATA, 0), 0.0001);
        assertEquals(2, TwoDimRaggedArrayUtility.getHighestInColumnIndex(DATA, 0));

        assertEquals(7.0, TwoDimRaggedArrayUtility.getHighestInColumn(DATA, 1), 0.0001);
        assertEquals(2, TwoDimRaggedArrayUtility.getHighestInColumnIndex(DATA, 1));

        assertEquals(8.0, TwoDimRaggedArrayUtility.getHighestInColumn(DATA, 2), 0.0001);
        assertEquals(2, TwoDimRaggedArrayUtility.getHighestInColumnIndex(DATA, 2));
    }

    @Test
    /**
     * Tests for lowest value in a column and its corresponding index
     */
    public void testGetLowestInColumnAndIndex() {
        assertEquals(-6.0, TwoDimRaggedArrayUtility.getLowestInColumn(NEG_DATA, 0), 0.0001);
        assertEquals(2, TwoDimRaggedArrayUtility.getLowestInColumnIndex(NEG_DATA, 0));

        assertEquals(-2.0, TwoDimRaggedArrayUtility.getLowestInColumn(NEG_DATA, 1), 0.0001);
        assertEquals(0, TwoDimRaggedArrayUtility.getLowestInColumnIndex(NEG_DATA, 1));

        assertEquals(3.0, TwoDimRaggedArrayUtility.getLowestInColumn(NEG_DATA, 2), 0.0001);
        assertEquals(0, TwoDimRaggedArrayUtility.getLowestInColumnIndex(NEG_DATA, 2));
    }

    @Test
    /**
     * Tests for the highest and lowest values in the array
     */
    public void testGetHighestAndLowestInArray() {
        assertEquals(9.0, TwoDimRaggedArrayUtility.getHighestInArray(DATA), 0.0001);
        assertEquals(-6.0, TwoDimRaggedArrayUtility.getLowestInArray(NEG_DATA), 0.0001);
    }

    @Test
    /**
     * Tests for file reading and writing operations
     * @throws FileNotFoundException
     */
    public void testReadFileAndWriteToFileRoundTrip() throws FileNotFoundException {
        // Creates temporary file with known contents
        File temp = new File("testSalesData.txt");
        PrintWriter out = new PrintWriter(temp);
        out.println("1.5 2.5 3.5");
        out.println("4.0 5.0");
        out.println("6.25");
        out.close();

        // Read it back using the utility
        double[][] readData = TwoDimRaggedArrayUtility.readFile(temp);

        assertNotNull(readData);
        assertEquals(3, readData.length);
        assertArrayEquals(new double[] {1.5, 2.5, 3.5}, readData[0], 0.0001);
        assertArrayEquals(new double[] {4.0, 5.0}, readData[1], 0.0001);
        assertArrayEquals(new double[] {6.25}, readData[2], 0.0001);

        // Write it out again to another file and compare
        File copy = new File("testSalesDataCopy.txt");
        TwoDimRaggedArrayUtility.writeToFile(readData, copy);

        double[][] copyData = TwoDimRaggedArrayUtility.readFile(copy);

        assertNotNull(copyData);
        assertEquals(readData.length, copyData.length);
        for (int r = 0; r < readData.length; r++) {
            assertArrayEquals("Row " + r + " differs",
                    readData[r], copyData[r], 0.0001);
        }
        temp.delete();
        copy.delete();
    }
}
