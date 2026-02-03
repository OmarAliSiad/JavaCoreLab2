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
class SolverFactory {
    public static RootStrategy getStrategy(double discriminant) {
        if (discriminant > 0) return new TwoRootsStrategy();
        if (discriminant == 0) return new SingleRootStrategy();
        return new NoRootStrategy();
    }
}