package QuadraticEquation;

import com.mycompany.day3lab2.common.RootStrategy;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

class TwoRootsStrategy implements RootStrategy {
    @Override
    public void solve(double a, double b, double D) {
        double r1 = (-b + Math.sqrt(D)) / (2 * a);
        double r2 = (-b - Math.sqrt(D)) / (2 * a);
        System.out.println("Two real roots: " + r1 + " and " + r2);
    }
}




