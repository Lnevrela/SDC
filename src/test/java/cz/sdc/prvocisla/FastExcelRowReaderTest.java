package cz.sdc.prvocisla;

import cz.sdc.prvocisla.io.FastExcelRowReader;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FastExcelRowReaderTest {

    @Test
    void shouldReadValuesFromColumnB() {
        File testFile = null;
        try {
            testFile = new File(    getClass().getClassLoader()
                    .getResource("vzorek.xlsx")
                    .toURI());
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
        FastExcelRowReader reader = new FastExcelRowReader(testFile);

        List<String> values = new ArrayList<>();
        reader.readRows(values::add);

        assertEquals(29, values.size());
        assertEquals("Data", values.get(0));
        assertEquals("5645641", values.get(1));
        assertEquals(" 211", values.get(8));
        assertEquals("x", values.get(18));
        assertEquals("5", values.get(23));
        assertEquals("65132114", values.get(24));
        assertEquals("11", values.get(28));
    }
}