package test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		try {
			List<Record> all = new ArrayList<>();
			all.add(new Record("Alice", 75));
			all.add(new Record("Bob", 40));
			all.add(new Record("Charlie", 60));

			ObjectSerializer.serialize(all, "records.ser");

			List<Record> loaded = ObjectSerializer.deserialize("records.ser");

			System.out.println("\n=== Objets désérialisés ===");
			loaded.forEach(System.out::println);

			if (all.equals(loaded)) {
				System.out.println("\n Les listes sont identiques après désérialisation !");
			} else {
				System.out.println("\n Les listes diffèrent après désérialisation.");
			}

		} catch (IOException | ClassNotFoundException e) {
			System.err.println("Erreur : " + e.getMessage());
		}
	}
}
