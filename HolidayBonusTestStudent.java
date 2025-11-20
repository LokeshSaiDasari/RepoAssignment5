package application;
/*
* Class: CMSC203
* Instructor: Ahmed Tarek
* Description: Student JUnit tests for HolidayBonus.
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

/**
 * Student JUnit tests for HolidayBonus.
 * @author Lokesh Sai Dasari
 * @version 1.0
 */
public class HolidayBonusTestStudent {

    @Test
    /**
     * Tests for holiday bonuses for each store
     */
    public void testCalculateHolidayBonusSimple() {
        double[][] sales = {
                {  1.0,  2.0,  3.0 },  // store 0
                {  4.0,  0.0,  6.0 },  // store 1
                { -1.0,  5.0,  0.0 }   // store 2
        };
        double[] bonuses = HolidayBonus.calculateHolidayBonus(sales);

        assertEquals(3, bonuses.length);
        assertEquals(6000.0, bonuses[0], 0.0001);
        assertEquals(10000.0, bonuses[1], 0.0001);
        assertEquals(5000.0, bonuses[2], 0.0001);
    }

    @Test
    /**
     * Tests for the holiday bonus for each store when there is a ragged array
     */
    public void testCalculateHolidayBonusWithRaggedRows() {
        // Ragged structure and some negative values
        double[][] sales = {
                { 10.0, -5.0        },   // store 0
                {  0.0             },    // store 1
                { 20.0, 15.0,  5.0  },   // store 2
                { 30.0             }     // store 3
        };
        double[] bonuses = HolidayBonus.calculateHolidayBonus(sales);

        assertEquals(4, bonuses.length);
        assertEquals(2000.0, bonuses[0], 0.0001);
        assertEquals(0.0, bonuses[1], 0.0001);
        assertEquals(12000.0, bonuses[2], 0.0001);
        assertEquals(5000.0, bonuses[3], 0.0001);
    }
    @Test
    /**
     * Tests for the total holiday bonus across all stores
     */
    public void testCalculateTotalHolidayBonus() {
        double[][] sales = {
                {  1.0,  2.0,  3.0 },
                {  4.0,  0.0,  6.0 },
                { -1.0,  5.0,  0.0 }
        };

        double total = HolidayBonus.calculateTotalHolidayBonus(sales);
        assertEquals(21000.0, total, 0.0001);
    }

    @Test
    /**
     * Tests for handling null or empty arrays
     */
    public void testEmptyOrNullData() {
        double totalNull = HolidayBonus.calculateTotalHolidayBonus(null);
        assertEquals(0.0, totalNull, 0.0001);

        double[][] empty = new double[0][0];
        double totalEmpty = HolidayBonus.calculateTotalHolidayBonus(empty);
        assertEquals(0.0, totalEmpty, 0.0001);
    }
}
