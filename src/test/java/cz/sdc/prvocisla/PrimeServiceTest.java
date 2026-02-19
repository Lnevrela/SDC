package cz.sdc.prvocisla;

import cz.sdc.prvocisla.service.PrimeService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PrimeServiceTest {

    private final PrimeService primeService = new PrimeService();

    @Test
    void shouldReturnTrueForPrimeNumbers() {
        assertTrue(primeService.isPrime("2"));
        assertTrue(primeService.isPrime("3"));
        assertTrue(primeService.isPrime("13"));
        assertTrue(primeService.isPrime("  211   "));
        assertTrue(primeService.isPrime("2147483647"));
    }

    @Test
    void shouldReturnFalseForNonPrimeNumbers() {
        assertFalse(primeService.isPrime("1"));
        assertFalse(primeService.isPrime("4"));
        assertFalse(primeService.isPrime("100"));
        assertFalse(primeService.isPrime("21474836478"));
    }

    @Test
    void shouldReturnFalseForNegativeNumbers() {
        assertFalse(primeService.isPrime("-2"));
    }

    @Test
    void shouldReturnFalseForInvalidInput() {
        assertFalse(primeService.isPrime("abc"));
        assertFalse(primeService.isPrime(""));
        assertFalse(primeService.isPrime(null));
        assertFalse(primeService.isPrime("12.5"));
    }
}
