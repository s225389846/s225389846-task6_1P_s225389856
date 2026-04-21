package sit707_week6;

import org.junit.Assert;
import org.junit.Test;

public class LoopFunctionsTest {

    @Test
    public void testSumNumbers() {
        Assert.assertEquals(6, LoopFunctions.sumNumbers(3));
        Assert.assertEquals(0, LoopFunctions.sumNumbers(0));
    }

    @Test
    public void testSumNumbersNegative() {
        Assert.assertEquals(0, LoopFunctions.sumNumbers(-1));
    }

    @Test
    public void testCountEvenNumbers() {
        Assert.assertEquals(2, LoopFunctions.countEvenNumbers(4));
        Assert.assertEquals(0, LoopFunctions.countEvenNumbers(1));
    }

    @Test
    public void testCountEvenNumbersZero() {
        Assert.assertEquals(0, LoopFunctions.countEvenNumbers(0));
    }
}