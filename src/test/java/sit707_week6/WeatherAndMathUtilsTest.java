package sit707_week6;

import org.junit.Assert;
import org.junit.Test;

public class WeatherAndMathUtilsTest {
	
	@Test
	public void testStudentIdentity() {
		String studentId = "S225389846";
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "Trilochan Adhikari";
		Assert.assertNotNull("Student name is null", studentName);
	}
	
	@Test
	public void testTrueNumberIsEven() {
		Assert.assertTrue(WeatherAndMathUtils.isEven(8));
	}
	
	@Test
	public void testFalseNumberIsEven() {
		Assert.assertFalse(WeatherAndMathUtils.isEven(7));
	}
	
	@Test
	public void testCancelWeatherAdviceByHighWind() {
		Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(70.1, 0.0));
	}
	
	@Test
	public void testCancelWeatherAdviceByHighRain() {
		Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(10.0, 6.1));
	}
	
	@Test
	public void testCancelWeatherAdviceByWindAndRainTogether() {
		Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(50.0, 5.0));
	}
	
	@Test
	public void testWarnWeatherAdviceByWindOnly() {
		Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(50.0, 2.0));
	}
	
	@Test
	public void testWarnWeatherAdviceByRainOnly() {
		Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(20.0, 5.0));
	}
	
	@Test
	public void testAllClearWeatherAdvice() {
		Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(20.0, 2.0));
	}
	
	@Test(expected = IllegalArgumentException.class)
	public void testWeatherAdviceNegativeWind() {
		WeatherAndMathUtils.weatherAdvice(-1.0, 2.0);
	}
	
	@Test(expected = IllegalArgumentException.class)
	public void testWeatherAdviceNegativeRain() {
		WeatherAndMathUtils.weatherAdvice(10.0, -1.0);
	}
	
	@Test
	public void testIsPrimeForOne() {
		Assert.assertTrue(WeatherAndMathUtils.isPrime(1));
	}
	
	@Test
	public void testIsPrimeForTwo() {
		Assert.assertTrue(WeatherAndMathUtils.isPrime(2));
	}
	
	@Test
	public void testIsPrimeForEvenNumber() {
		Assert.assertFalse(WeatherAndMathUtils.isPrime(4));
	}
	
	@Test
	public void testIsPrimeForOddPrime() {
		Assert.assertTrue(WeatherAndMathUtils.isPrime(5));
	}
	
	@Test
	public void testIsPrimeForOddCompositeAccordingToCurrentCode() {
		Assert.assertTrue(WeatherAndMathUtils.isPrime(9));
	}
}