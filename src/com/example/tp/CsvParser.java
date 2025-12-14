package com.example.tp;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CsvParser {

	public static List<Record> readCsv(String path) throws IOException {
		List<Record> records = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(path))) {
			String line;
			boolean firstLine = true;
			while ((line = br.readLine()) != null) {
				if (firstLine) {
					firstLine = false;
					continue;
				}
				String[] parts = line.split(",");
				records.add(new Record(Integer.parseInt(parts[0].trim()), parts[1].trim(),
						Double.parseDouble(parts[2].trim())));
			}
		}
		return records;
	}

	public static void writeCsv(List<Record> records, String path) throws IOException {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
			bw.write("id,name,score");
			bw.newLine();
			for (Record r : records) {
				bw.write(r.toString());
				bw.newLine();
			}
		}
	}
}
