import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Pomocnicze wczytywanie i zapis plików CSV (separator: średnik). Klasa jest gotowa: nie trzeba jej zmieniać.
 * Uwaga: Csv NIE poprawia danych. Każde pole wraca jako tekst dokładnie taki, jaki jest w pliku.
 */
public class Csv {

    /** Wiersze pliku bez nagłówka; każdy wiersz to tablica pól (tekst). Puste wiersze są pomijane. */
    public static List<String[]> wczytaj(String plik) {
        List<String> linie = linie(plik);
        List<String[]> wiersze = new ArrayList<>();
        for (int i = 1; i < linie.size(); i++) {
            String linia = linie.get(i);
            if (!linia.isBlank()) {
                wiersze.add(linia.split(";", -1));
            }
        }
        return wiersze;
    }

    /** Nazwy kolumn z pierwszego wiersza pliku. */
    public static String[] naglowek(String plik) {
        return linie(plik).get(0).split(";", -1);
    }

    /** Zapisuje plik: najpierw nagłówek, potem wiersze (każdy wiersz to gotowy tekst z polami rozdzielonymi średnikiem). */
    public static void zapisz(String plik, String naglowek, List<String> wiersze) {
        try {
            Path p = Path.of(plik);
            if (p.getParent() != null) {
                Files.createDirectories(p.getParent());
            }
            List<String> wszystko = new ArrayList<>();
            wszystko.add(naglowek);
            wszystko.addAll(wiersze);
            Files.write(p, wszystko, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Nie mogę zapisać pliku " + plik + ": " + e.getMessage());
        }
    }

    /** Kwota jako tekst z dwoma miejscami po kropce, np. 1234.50 (format plików wyników). */
    public static String kwota(double x) {
        return String.format(Locale.ROOT, "%.2f", x);
    }

    /** Zaokrąglenie do grosza: Math.round(x * 100) / 100.0. */
    public static double grosze(double x) {
        return Math.round(x * 100) / 100.0;
    }

    private static List<String> linie(String plik) {
        try {
            String tekst = Files.readString(Path.of(plik), StandardCharsets.UTF_8);
            if (tekst.startsWith("﻿")) {
                tekst = tekst.substring(1);
            }
            return List.of(tekst.split("\r?\n"));
        } catch (IOException e) {
            throw new RuntimeException("Nie mogę wczytać pliku " + plik + ": " + e.getMessage());
        }
    }
}
