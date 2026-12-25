package org.nsvformat;

import java.io.IOException;

public class Writer {
    private final java.io.Writer writer;

    public Writer(java.io.Writer writer) {
        this.writer = writer;
    }

    public void writeRow(Iterable<String> row) throws IOException {
        for (String cell : row) {
            writer.write(Nsv.escape(cell));
            writer.write('\n');
        }
        writer.write('\n');
    }

    public void writeRows(Iterable<? extends Iterable<String>> rows) throws IOException {
        for (Iterable<String> row : rows) {
            writeRow(row);
        }
    }
}
