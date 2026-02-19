package cz.sdc.prvocisla.io;

import java.io.FileInputStream;

import org.dhatim.fastexcel.reader.Cell;
import org.dhatim.fastexcel.reader.ReadableWorkbook;

import java.io.File;
import java.io.IOException;
import java.util.function.Consumer;
import java.util.logging.Logger;

public class FastExcelRowReader implements RowReader {
    private static final int DATA_COLUMN_INDEX = 1;
    private final File file;

    public FastExcelRowReader(File file) {
        this.file = file;
    }

    @Override
    public void readRows(Consumer<String> consumer) {
        try (FileInputStream data = new FileInputStream(file);
             ReadableWorkbook workbook = new ReadableWorkbook(data)) {

            workbook.getFirstSheet().openStream().forEach(row -> {
                Cell cell = row.getCell(DATA_COLUMN_INDEX);
                if (cell != null && cell.getRawValue() != null) {
                    consumer.accept(cell.getRawValue());
                }
            });
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (IndexOutOfBoundsException ignored){
        }

    }
}
