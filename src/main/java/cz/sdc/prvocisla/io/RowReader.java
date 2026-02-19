package cz.sdc.prvocisla.io;

import java.util.function.Consumer;

public interface RowReader {
    void readRows(Consumer<String> consumer);
}
