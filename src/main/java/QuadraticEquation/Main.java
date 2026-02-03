/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
    */
package QuadraticEquation;
import com.mycompany.day3lab2.common.RootStrategy;
import java.util.Scanner;

/**
 *
 * @author legion
 */
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a, b, c: ");
        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();
        double discriminant = (b * b) - (4 * a * c);

        RootStrategy strategy = SolverFactory.getStrategy(discriminant);
        strategy.solve(a, b, discriminant);
    }
}
