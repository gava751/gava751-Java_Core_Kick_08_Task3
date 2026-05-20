package com.gava.multithreads.util;

import com.gava.multithreads.exception.AirportException;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataReader {
    public static Map<String, Integer> readConfig(String filePath) throws AirportException {
        Map<String, Integer> config = new HashMap<>();
        try {
            List<String> lines = Files.readAllLines(Path.of(filePath));
            for (String line : lines) {
                if (line.contains("=")) {
                    String[] parts = line.split("=");
                    config.put(parts[0].trim(), Integer.parseInt(parts[1].trim()));
                }
            }
        } catch (Exception e) {
            throw new AirportException("Ошибка чтения файла", e);
        }
        return Map.copyOf(config);
    }
}