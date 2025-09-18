import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class Calculator implements iCalculator {

    private static final Logger log = LogManager.getLogger(Calculator.class);

    @Override
    public double add(int x, int y) {
        double result = x+y;
        log.info("The sum of " + x + " and " + y + " is: " + result);
        return result;
    }

    @Override
    public double subtract(int x, int y) {
        double result = x-y;
        log.info("The subtraction of " + x + " and " + y + " is: " + result);
        return result;
    }

    @Override
    public double multiply(int x, int y) {
        double result = x*y;
        log.info("The multiplication of " + x + " and " + y + " is: " + result);
        return result;
    }

    @Override
    public double divide(int x, int y) {
        if (y == 0) {
            log.error("Division by zero attempted: " + x + " / " + y);
            throw new ArithmeticException("Cannot divide by zero");
        }
        double result = (double)x / y;
        log.info("The division of " + x + " and " + y + " is: " + result);
        return result;
    }
}
