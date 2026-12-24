# Projekt zaliczeniowy: Programowanie w Javie dla ekonomistów

1. Utwórz na GitHubie **prywatne** repozytorium i wgraj do niego zawartość tego szablonu.
2. Z paczki `<indeks>_<temat>.zip` skopiuj: katalog `dane/`, pliki `TEMAT.md` i `projekt.properties` (do głównego katalogu)
   oraz pliki z `src_startowe/` do katalogu `src/`.
3. Dodaj prowadzącego jako współpracownika (Settings → Collaborators).
4. Pracuj w dowolnym środowisku z JDK 21 (IntelliJ IDEA, VS Code, GitHub Codespaces).
5. Kompilacja i uruchomienie (w głównym katalogu repozytorium):

   ```
   javac -d out src/*.java
   java -cp out Testy
   java -cp out Projekt dane wyniki
   ```

6. Zapisuj pracę często: `git add -A && git commit -m "co zrobiłem" && git push`.
7. Przed każdym kamieniem milowym: `java SprawdzRepo.java` (sprawdza warunki dopuszczenia do obrony).

| plik | co zawiera | kiedy |
|---|---|---|
| `PLAN.md` | zadanie własnymi słowami, podejrzenia wobec danych, plan testów | kamień 1, przed kodem |
| `src/Reguly.java` | reguły biznesowe: metody z karty tematu | kamień 1–2 |
| `src/Testy.java` i `TESTY.md` | co najmniej 12 testów z wynikiem policzonym ręcznie | kamień 1–2 |
| `src/Projekt.java` | wczytanie, czyszczenie, odrzucenia, obliczenia, zapis wyników | kamień 2–3 |
| `RACHUNEK.md` | 6 identyfikatorów z `dane/probka_reczna.csv` policzonych ręcznie | kamień 2 |
| `wyniki/` | `wynik.csv`, `odrzucone.csv`, `podsumowanie.txt` z Twojego programu | kamień 3 |
| `DZIENNIK.md`, `REJESTR_AI.md` | wpisy na bieżąco | cały czas |

Plik `src/Csv.java` jest gotowy: wczytuje i zapisuje pliki CSV, ale niczego nie poprawia w danych.
