package cz.sdc.prvocisla;

import cz.sdc.prvocisla.io.FastExcelRowReader;
import cz.sdc.prvocisla.io.RowReader;
import cz.sdc.prvocisla.service.PrimeService;

import java.io.File;
import java.util.logging.Logger;

public class App {

    private static final Logger LOGGER = Logger.getLogger(App.class.getName());

    public static void main(String[] args) {
        if (args.length != 1) {
            LOGGER.severe("Aplikace potřebuje jediný argument. Cestu k souboru a jeho název.");
            return;
        }

        if (!args[0].toLowerCase().endsWith(".xlsx")) {
            LOGGER.severe("Aplikace pracuje pouze s xlsx soubory.");
            return;
        }

        File file = new File(args[0]);
        if (!file.exists()) {
            LOGGER.severe("Soubor se nevyskytuje na zadane cestě: " + args[0]);
            return;
        }

        PrimeService primeService = new PrimeService();
        RowReader rowReader = new FastExcelRowReader(file);
        rowReader.readRows(value -> {
            if (primeService.isPrime(value)) {
                LOGGER.info(value);
            }
        });
    }
}
