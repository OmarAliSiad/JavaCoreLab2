/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package QuadraticEquation;

import com.mycompany.day3lab2.common.RootStrategy;

/**
 *
 * @author legion
 */
class SingleRootStrategy implements RootStrategy {
    @Override
    public void solve(double a, double b, double D) {
        double r = -b / (2 * a);
        System.out.println("One real root: " + r);
    }
}