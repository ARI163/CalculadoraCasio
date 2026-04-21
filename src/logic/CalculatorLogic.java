package logic;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class CalculatorLogic {

    public static double evaluar(String expr) {
        try {
            Expression e = new ExpressionBuilder(expr).build();
            return e.evaluate();
        } catch (Exception ex) {
            return Double.NaN;
        }
    }
}