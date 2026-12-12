package week14.Assignment;

import java.util.Scanner;

public class CubePyramid16 {
    static int squareArea (int s) {
        return s * s;
    }

    static int cubeVolume(int s) {
        return s * s * s;
    }

    static int cubeSurfaceArea(int s) {
        return 6 * squareArea(s);
    }

    static double squarePyramidVolume(int s, int h) {
        return squareArea(s) * h / 3.0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int choice;

        do {
            System.out.println();
            System.out.println("===== MENU CUBE CALCULATION =====");
            System.out.println("1. The area of a square");
            System.out.println("2. The volume of a cube");
            System.out.println("3. The surface area of a cube");
            System.out.println("4. The volume of a square pyramid");
            System.out.println("0. Exit");
            System.out.println("=================================");
            System.out.print("Enter menu number: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: {
                    System.out.println("Enter the side length: ");
                    int s = sc.nextInt();
                    System.out.println("---------------------------------");
                    System.out.println("Area of the square = " + squareArea(s));
                    System.out.println("---------------------------------");
                    break;
                }
                case 2: {
                    System.out.println("Enter the side length: ");
                    int s = sc.nextInt();
                    System.out.println("---------------------------------");
                    System.out.println("The volume of the cube = " + cubeVolume(s));
                    System.out.println("----------------------------------");
                    break;
                }
                case 3: {
                    System.out.println("Enter the side length: ");
                    int s = sc.nextInt();
                    System.out.println("---------------------------------");
                    System.out.println("The surface area of the cube = " + cubeSurfaceArea(s));
                    System.out.println("---------------------------------");
                    break;
                }
                case 4: {
                    System.out.println("Enter the side length: ");
                    int s = sc.nextInt();
                    System.out.println("Enter the height: ");
                    int h = sc.nextInt();
                    System.out.println("---------------------------------");
                    System.out.println("The volume of the square pyramid = " + squarePyramidVolume(s, h));
                    System.out.println("---------------------------------");
                    break;
                }
                case 0:
                    System.out.println("---------------------------------");
                    System.out.println("Exiting.. Goodbye!");
                    System.out.println("---------------------------------");
            }
        } while (choice != 0);

    }
}
