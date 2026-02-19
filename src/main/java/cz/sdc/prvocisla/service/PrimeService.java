package cz.sdc.prvocisla.service;

import java.math.BigInteger;

public class PrimeService {
    private static final int CERTAINTY = 50;

    public boolean isPrime(String rawValue){
        if (rawValue == null || rawValue.isEmpty()) {
            return false;
        }
        try {
            BigInteger number = new BigInteger(rawValue.trim());
            if (number.signum() <= 0) {
                return false;
            }

            return number.isProbablePrime(CERTAINTY);

        } catch (NumberFormatException ignored) {
            return false;
        }
    }
}