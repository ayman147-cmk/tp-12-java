package com.example.tp;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FillCsv {
	public static void main(String[] args) {
		String fileName = "data.csv";

		String[] lines = { "id,name,score", "1,Ali,45", "2,Hamid,78", "3,Sara,90", "4,Amine,33", "5,Laila,55" };

		try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
			for (String line : lines) {
				bw.write(line);
				bw.newLine();
			}
			System.out.println(fileName + " rempli avec succès !");
		} catch (IOException e) {
			System.err.println("Erreur : " + e.getMessage());
		}
	}
}
