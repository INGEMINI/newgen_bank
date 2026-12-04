package com.los.utility;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Enterprise CSV Exporter utilizing standard BufferedWriter with proper field escaping.
 */
// [Hinglish] Ye utility class headers aur rows ke data ko proper CSV escaping (quotes, commas, newlines) ke saath file ya memory string mein export karne ke liye responsible hai.
public class CsvExporter {

    // [Hinglish] Private constructor taaki is utility class ka object instantiate na kiya ja sake.
    private CsvExporter() {
        // Utility
    }

    /**
     * Exports rows to a CSV file on disk.
     */
    // [Hinglish] Ye method targetFile par parent directory banakar UTF-8 BufferedWriter se headers aur sabhi rows ko CSV format mein write karta hai aur targetFile return karta hai.
    public static File exportToFile(File targetFile, String[] headers, List<String[]> rows) throws IOException {
        File parent = targetFile.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(targetFile), StandardCharsets.UTF_8))) {
            // Write Header
            writeLine(writer, headers);

            // Write Rows
            for (String[] row : rows) {
                writeLine(writer, row);
            }
            writer.flush();
        }
        return targetFile;
    }

    /**
     * Exports rows to a CSV string in memory.
     */
    // [Hinglish] Ye method headers aur rows ko StringBuilder ke through ek in-memory CSV string mein convert karke return karta hai.
    public static String exportToString(String[] headers, List<String[]> rows) {
        StringBuilder sb = new StringBuilder();
        appendCsvLine(sb, headers);
        for (String[] row : rows) {
            appendCsvLine(sb, row);
        }
        return sb.toString();
    }

    // [Hinglish] Ye helper method ek string array (values) ko CSV line mein format karke BufferedWriter mein likhta hai.
    private static void writeLine(BufferedWriter writer, String[] values) throws IOException {
        StringBuilder sb = new StringBuilder();
        appendCsvLine(sb, values);
        writer.write(sb.toString());
    }

    // [Hinglish] Ye helper method values array ke har field ko escape karta hai (agar comma, double-quote ya newline ho toh quotes mein wrap karta hai) aur CRLF ke saath StringBuilder mein append karta hai.
    private static void appendCsvLine(StringBuilder sb, String[] values) {
        for (int i = 0; i < values.length; i++) {
            String val = values[i] != null ? values[i] : "";
            // Escape double quotes and enclose in quotes if comma, newline or quote exists
            boolean needsQuotes = val.contains(",") || val.contains("\"") || val.contains("\n") || val.contains("\r");
            if (val.contains("\"")) {
                val = val.replace("\"", "\"\"");
            }
            if (needsQuotes) {
                sb.append("\"").append(val).append("\"");
            } else {
                sb.append(val);
            }
            if (i < values.length - 1) {
                sb.append(",");
            }
        }
        sb.append("\r\n");
    }
}
