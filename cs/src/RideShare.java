//replace with a file header comment following the Style Guide

import java.lang.Math;
import java.util.Scanner;

//replace with a class header comment following the Style Guide
public class RideShare {


    // All x, y, coordinates are in miles from the origin 0, 0.
    public static int pickupTimeInMinutes(int userX, int userY, int d1X, int d1Y, int d2X, int d2Y, int d3X, int d3Y) {
        int time1 = 2 * (Math.abs(userX - d1X) + Math.abs(userY - d1Y));
        int time2 = 2 * (Math.abs(userX - d2X) + Math.abs(userY - d2Y));
        int time3 = 2 * (Math.abs(userX - d3X) + Math.abs(userY - d3Y));

        if (time1 < time2 && time1 < time3) {
            return time1;
        }
        if (time2 < time3 && time2 < time1) {
            return time2;
        } else return time3;

    }

    /**
     * Reads in the coordinates for a customer and 3 drivers and prints out the time necessary
     * for the closest driver to reach the customer.
     *
     * @param args unused
     */
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        int customerX;
        int customerY;
        int driver1X;
        int driver1Y;
        int driver2X;
        int driver2Y;
        int driver3X;
        int driver3Y;

        customerX = scnr.nextInt();
        customerY = scnr.nextInt();
        driver1X = scnr.nextInt();
        driver1Y = scnr.nextInt();
        driver2X = scnr.nextInt();
        driver2Y = scnr.nextInt();
        driver3X = scnr.nextInt();
        driver3Y = scnr.nextInt();

        System.out.println(pickupTimeInMinutes(customerX, customerY, driver1X, driver1Y, driver2X,
                driver2Y, driver3X, driver3Y));
    }
}
