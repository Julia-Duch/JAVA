# Rejestr użycia AI

Każde użycie narzędzia AI (czat, asystent w edytorze, podpowiedzi kodu) zapisz jako osobny wpis. Wpis bez pola
„Jak sprawdziłem” się nie liczy. Wymagane: co najmniej 8 kompletnych wpisów, w tym co najmniej 2 z decyzją
„zmienione” albo „odrzucone”. Prompty kopiuj dosłownie. Na obronie możesz zostać poproszony o pokazanie rozmowy.


## Wpis 1 — 2026-12-24
**Cel:** przygotowałam chata AI do wsparcia mnie w projekcie
**Prompt:** „Będziesz moim konsultantem i nauczycielem podczas realizacji projektu zaliczeniowego z programowania w Javie.

Mam do wykonania projekt – „Doradca kredytowy: która oferta jest naprawdę najtańsza?”. Mam wyłącznie podstawową wiedzę z programowania, dlatego potrzebuję wyjaśnień od absolutnych podstaw.

Będę korzystać z Twojej pomocy, ale nie chcę, żebyś wykonywał projekt za mnie.

Proszę, przestrzegaj następujących zasad:
1. Nie generuj całego gotowego projektu ani kompletnych plików na podstawie jednego polecenia.
2. Dziel zadania na małe etapy i pomagaj mi realizować je stopniowo.
3. Wyjaśniaj pojęcia programistyczne prostym językiem, zakładając, że nie znam Javy.
4. Jeżeli pokazujesz kod, wyjaśnij mi każdą ważną instrukcję i powiedz, gdzie powinna się znaleźć.
5. Nie zakładaj, że rozumiem składnię Javy.
6. Pomagaj mi analizować błędy i komunikaty z terminala lub IDE.
7. Zachęcaj mnie do samodzielnego sprawdzania wyników, wykonywania obliczeń ręcznych i pisania testów.
8. Nie zmieniaj wymagań określonych w karcie tematu.
9. Nie wymyślaj danych ani wyników. Pracuj na plikach, które Ci udostępnię.
10. Zwracaj uwagę na sytuacje brzegowe i potencjalne błędy logiczne.
11. Pomagaj mi dokumentować wykorzystanie AI zgodnie z regulaminem.
Jeżeli czegoś nie rozumiem, tłumacz to jeszcze prościej i na przykładach.

Chcę, żebyś pomagał mi podczas projektu, ale nie podejmował za mnie wszystkich decyzji programistycznych.

Na początek potwierdź, że rozumiesz te zasady i poczekaj na moje kolejne polecenie.”
**Odpowiedź AI (skrót):** AI potwierdziło, że rozumie i będzie pełnić rolę mojego konsultanta, nauczyciela i przewodnika technicznego.
**Jak sprawdziłem:** poprosiłam go o napisanie kawałka kodu, ale odmówił i przywołał moje zasady wypisane powyżej.
**Decyzja:** przyjęte: od teraz w tym czacie pracuję według tych zasad. AI ma tłumaczyć i sprawdzać moje próby, a kod piszę najpierw sama. Zasady dopiszę do każdego nowego czatu, bo AI ich nie pamięta między rozmowami.

## Wpis 2 — 2026-12-26 
**Cel:** chciałam wiedzieć, jak zapisać metodę obliczania (rataRowna()), jakich elementów będę potrzebować
**Prompt:** „Chciałabym przejść do samodzielnego zapisania metody obliczania raty w języku Java. 
Znam już wzór matematyczny i policzyłam kilka przykładów ręcznie. Wiem, że metoda powinna:
- obliczyć oprocentowanie miesięczne na podstawie oprocentowania rocznego,
- sprawdzić, czy oprocentowanie wynosi 0,
- jeśli wynosi 0, obliczyć ratę jako kwotę kredytu podzieloną przez liczbę rat,
- jeśli jest większe od 0, zastosować wzór na ratę równą z wykorzystaniem potęgowania,
- zaokrąglić wynik do dwóch miejsc po przecinku
Nie chcę, żebyś napisał za mnie gotową metodę. Chcę, żebyś pomógł mi zrozumieć, jak samodzielnie zapisać te działania w Javie.”
**Odpowiedź AI (skrót):** Stworzył tabelkę, gdzie rozpisał mi działania matematyczne i ich zapis w JAVA np. potęgowanie Math.pow(podstawa, wykładnik), warunek if(...) 
**Jak sprawdziłem:** zapisałam matematycznie r (oprocentowanie miesięczne) i ratę, porównałam zapis z zapisem reguły w TEMAT.md. Policzyłam wynik dla raty równej: 12000 zl, op. roczne = 12%, 12 rat. Test z wynikiem BLAD (oczekiwana: 1066.19, a wyszło mi 119.11)
**Decyzja:** przyjęte: z tabelki wzięłam zapis potęgi Math.pow(podstawa, wykładnik) i składnię if. Mój własny zapis wzoru na ratę okazał się błędny: rata = kwota * r / 1 - Math.pow(1 + r, -n).

## Wpis 3 — 2026-12-26 
**Cel:** niepoprawnie użyłam zapisu Math.pow() oraz potrzebowałam do zapisu matematycznego dodać warunek dla przypadku kiedy r będzie równe 0 i kiedy będzie różne od 0
**Prompt:** „1. Wyjaśnij, jak działa instrukcja if/else i jak zapisać warunek sprawdzający oprocentowanie równe 0. 2. Pokaż, jak w Javie zapisać wzór matematyczny na ratę równą. Wyjaśnij szczególnie działanie Math.pow() i sposób zapisania ujemnego wykładnika.”
**Odpowiedź AI (skrót):** Przy instrukcji warunkowej wytłumaczył mi jak powinnam użyć warunku if/else. Najpierw powinnam obliczyć ratę dla oprocentowania 0%, a po else oprocentowanie powyżej 0%. Na przykładzie pokazał mi poprawny zapis Math.pow().
**Jak sprawdziłem:** dodałam test 3 (rataRowna(12000, 12, 12), wartosc oczekiwana: 1066.19) i uruchomiłam testy: Testow: 3, bledow: 0.
**Decyzja:** zmienione: w mojej pierwszej wersji mianownik był zapisany bez nawiasów (/ 1 - Math.pow()), więc wynik był błędny. Zapisałam go jako / (1 - Math.pow(1 + r, -n)) i dodałam if (r == 0) z wynikiem kwota / n.


## Wpis 4 — 2026-12-27
**Cel:** chciałam dowiedzieć się jak odpowiednio przygotować dane jeśli chodzi o usuwanie zbędnych spacji, wykrywanie duplikatów i pomijanie nieprawidłowych lub powtarzających się wierszy
**Prompt:** "Chciałabym, żebyś pomógł mi wykonać kolejny etap projektu. Moim zadaniem jest odpowiednie przygotowanie danych wczytanych z pliku CSV, m.in. usuwanie zbędnych spacji, wykrywanie duplikatów i pomijanie nieprawidłowych lub powtarzających się wierszy. Wytłumacz mi jakich metod, funkcji mogę użyć? Następnie pomóż mi stopniowo stworzyć kod. Nie pisz od razu gotowego rozwiązania. Wyjaśniaj składnię i pokazuj krótkie przykład.

dla odniesienia dodaje ci kod:
import java.util.ArrayList;
import java.util.List;

/**
 * T04. Doradca kredytowy: która oferta jest naprawdę najtańsza?
 * Uruchomienie: java -cp out Projekt dane wyniki
 * Program MUSI przyjmować dwa argumenty: katalog z danymi i katalog na wyniki.
 * Prowadzący uruchomi go na innych danych w tym samym formacie (dane ukryte).
 */
public class Projekt {

    public static void main(String[] args) {
        String dane = args.length > 0 ? args[0] : "dane";
        String wyniki = args.length > 1 ? args[1] : "wyniki";

        List<String[]> oferty = Csv.wczytaj(dane + "/oferty.csv");
        System.out.println("Wczytano wierszy z oferty.csv: " + oferty.size());

        for (String[] w : oferty) {
        System.out.println(w[0]);
        }
        
        List<String> wynik = new ArrayList<>();        // wiersze pliku wynik.csv (bez nagłówka)
        List<String> odrzucone = new ArrayList<>();    // wiersze "id;powod"
        // TODO: czyszczenie danych, reguły odrzucenia, obliczenia z użyciem metod z Reguly.java

        Csv.zapisz(wyniki + "/wynik.csv", "id_oferty;klient;rata_pierwsza;suma_odsetek;prowizja;koszt_calkowity;najtansza", wynik);
        Csv.zapisz(wyniki + "/odrzucone.csv", "id;powod", odrzucone);

        List<String> podsumowanie = new ArrayList<>();
        podsumowanie.add("liczba_ofert=" + 0);   // TODO: oferty w wyniku
        podsumowanie.add("oferty_odrzucone=" + 0);   // TODO: oferty odrzucone
        podsumowanie.add("liczba_klientow=" + 0);   // TODO: klienci z co najmniej jedną ofertą
        podsumowanie.add("koszt_najtanszych=" + 0);   // TODO: suma kosztów całkowitych ofert najtańszych [zł]
        podsumowanie.add("najtansze_malejace=" + 0);   // TODO: ile najtańszych ofert ma raty malejące
        podsumowanie.add("najwieksza_roznica=" + 0);   // TODO: największa różnica koszt najdroższej − najtańszej oferty jednego klienta [zł]
        Csv.zapisz(wyniki + "/podsumowanie.txt", "# podsumowanie", podsumowanie);
    }
}"
**Odpowiedź AI (skrót):** przybliżył mi działanie wklejonego kodu, a następnie opisał mi działanie funkcji trim, isEmpty, isBlank, try/catch, HashSet oraz jak wykorzystać nowy zbiór Set<String> wykorzystaneId = new HashSet<>(); na koniec wytłumaczył jak odrzucać wiersze
**Jak sprawdziłem:** sprawdziłam czy kod się skompiluje i poprawnie uruchomi w terminalu; kod się nie kompilował, zmienna id w wykorzystane.add(id) była podkreślana 
**Decyzja:** zmienione: napisanie pierwszej wersji kodu usuwającego spacje oraz duplikaty

## Wpis 5 — 2026-12-27
**Cel:** chciałam zrozumieć, dlaczego kod z wykorzystane.add(id) się nie kompiluje
**Prompt:** "Na podstawie twojej odpowiedzi stworzyłam taki kod:
         Set<String> wykorzystane = new HashSet<>();

        for (String[] w : oferty) {

            if (w == null || w.length != 8) {

            continue;

            }

            for (int i = 0; i < w.length; i++) {

                w[i] = w[i].trim();

            }

            if (!wykorzystane.add(id)) {

            continue;

            }

        }


 niestety, ale kod się nie skompiluje (podkreśla mi błąd w id). Czy możesz mi wyjaśnić na czym polega błąd i jak go poprawić? Standardowo, nie poprawiaj błędu sam, przedstaw mi pomysł, tak abym mogła poprawić go samodzielnie."
**Odpowiedź AI (skrót):** chat wytłumaczył mi dlaczego zmienna id powodowała błąd w kodzie; wytłumaczył, że powinnam stworzyć zmienną id odwołując się do odpowiedniej kolumny danych za pomocą indeksu
**Jak sprawdziłem:** ponownie sprawdziłam czy kod się skompiluje i poprawnie uruchomi w terminalu; tym razem udało się bez problemów i terminal pokazał: Wczytano wierszy: 109, Unikalne oferty: 105
**Decyzja:** przyjęte: dodałam do kodu zmienną id -> String id = w[0]

## Wpis 6 — 2026-12-27
**Cel:** potrzebowałam dowiedzieć się jak zamienić przecinek na kropkę w liczbie dziesiętnej oraz jak zamienić tekst na liczbę 
**Prompt:** "Teraz wyjaśnij mi jak w Javie mogę zamienić przecinek w liczbie dziesiętnej na kropkę. Wyjaśnij mi krok po kroku, w jaki sposób mogę zamienić przecinek na kropkę w liczbach zapisanych jako tekst, a następnie wykorzystać taką wartość w obliczeniach matematycznych. Nie podawaj mi gotowego kodu do skopiowania. Najpierw wytłumacz, na czym polega rozwiązanie, pokaż proste przykłady i pozwól mi samodzielnie napisać kod."
**Odpowiedź AI (skrót):** przybliżył mi działanie funkcji replace oraz Double.parseDouble
**Jak sprawdziłem:** za pomocą System.out.println("ID: " + id + " | Kwota: " + kwota + " | Oprocentowanie: " + oprocentowanie + " | Prowizja: " + prowizjaProc) sprawdziłam co pojawi się w terminalu
**Decyzja:** przyjęte: zastosowanie funkcji replace(",", ".") i Double.parseDouble dla kwoty, oprocentowania i prowizji, w terminalu wyświetlał się wynik: ID: OF675 | Kwota: 253000.0 | Oprocentowanie: 9.72 | Prowizja: 3.0 

## Wpis 7 — 2026-12-27
**Cel:** potrzebowałam się dowiedzieć jak można zamienić zapis np "15 lat" na liczbę miesięcy tak, aby dane były spójne w kolumnie liczba_rat
**Prompt:** "Zauważyłam, że w kolumnie liczba rat jest zapisana na różne sposoby. Czasami jest to sama liczba np. „180”, a czasami liczba wraz z określeniem czasu np. „15 lat”, „3 lata” lub „1 lata”.

Chciałabym, żeby wszystkie te zapisy były przekształcane na liczbę miesięcy, ponieważ w dalszej części programu potrzebuję liczby rat wyrażonej w miesiącach. Wyjaśnij mi krok po kroku jak mogę wprowadzić taką zmianę w moim kodzie Javy. Pokaż, jak rozpoznać zapis zawierający lata i przeliczyć go na miesiące, a jak pozostawić bez zmian zapis, który już jest podany w miesiącach."
**Odpowiedź AI (skrót):** przybliżył mi działanie funkcji contains(), split(), Integer.parseInt() oraz logikę matematyczną kodu
**Jak sprawdziłem:** dodałam zmienną String raty = w[5] i wykonałam polecenie System.out.println(id + " " + raty + " -> " + liczbaRat)
**Decyzja:** przyjęte: zastosowane funckje contains(), split(), Integer.parseInt() dla liczba_rat; wyniki prawidłowo wyświetliły się w terminalu: OF675 15 lat -> 180
OF682 180 -> 180

## Wpis 8 - 2026-12-28
**Cel:** Potrzebowałam dowiedzieć się jak zapisać warunek, aby program akceptował wyłącznie oferty z typem R lub M, a pozostałe odrzucał i zapisywał przyczynę odrzucenia.
**Prompt:** "Mam kolumnę określającą typ rat. W moim projekcie dozwolone są tylko dwa rodzaje: „R” oraz „M”. Chciałabym dodać do programu warunek, który sprawdzi, czy dana oferta ma jeden z tych dwóch typów. Jeżeli pojawi się inna wartość, oferta powinna zostać odrzucona, a jej identyfikator i powód odrzucenia powinny zostać zapisane na liście odrzuconych. Nie wiem jeszcze, jak poprawnie zapisać taki warunek w Javie. Wyjaśnij mi krok po kroku, jak mogę to zrobić. Pokaż proste przykłady i wytłumacz, jak program powinien rozpoznawać dozwolone wartości. Nie podawaj mi od razu gotowego kodu do skopiowania. Chciałabym najpierw zrozumieć zasadę, a następnie samodzielnie napisać odpowiedni fragment kodu."
**Odpowiedź AI (skrót):** wytłumaczył mi działanie operatora ! oraz &&; ! odwraca wynik warunku, && wymaga spełnienia obu warunków naraz, a teksty porównuje się przez equals, nie przez ==
**Jak sprawdziłem:** za pomocą System.out.println("ID: " + id + ", typ: " + typ) sprawdziłam, czy zostały tylko oferty z typem "R" i "M" oraz otworzyłam plik wyniki/odrzucone.csv i zobaczyłam, czy znajdują się tam wiersze odrzucone ze względu na typ
**Decyzja:** przyjęte: wykorzystałam oba operatory i zapisałam odrzucone oferty na liście odrzucone


## Wpis 9 - 2026-12-28
**Cel:** potrzebowałam upewnić się jak zapisać wszystkie obliczone wcześniej wartości do listy 
**Prompt:** "Dla każdej poprawnej oferty chcę zapisać w osobnej liście List<String[]> wyliczone = new ArrayList<>();

wszystkie obliczone wcześniej wartości: identyfikator oferty, klienta, pierwszą ratę, sumę odsetek, prowizję, koszt całkowity oraz typ rat. Wyjaśnij mi, jak mogę to zrobić w Javie, krok po kroku. Nie podawaj mi gotowego kodu do skopiowania. Chciałabym najpierw zrozumieć zasadę, a następnie samodzielnie napisać odpowiedni fragment kodu."
**Odpowiedź AI (skrót):** wytłumaczyło mi, że najpierw powinnam stworzyć tablicę, a dopiero potem umieścić ją na liście
**Jak sprawdziłem:** za pomocą poleceń: System.out.println("Wyliczone: " + wyliczone.size()); System.out.println(String.join("; ", wyliczone.get(0))); sprawdziłam ile i jakie wiersze zostały wypisane; następnie pierwszy wiersz porównałam z rachunkami na kartce; ostatni wydruk pokazał Wyliczone: 101, a pierwszy wiersz to OF675; K753400; 2675.58; 228604.40; 7590.00; 236194.40; R, co zgadza się z moim rachunkiem
**Decyzja:** przyjęte: wykorzystałam informacje o stworzeniu tablicy, zapisaniu w niej elementów, a następnie dodałam tablicę do listy


## Wpis 10 - 2026-12-29
**Cel:** chciałam dowiedzieć się jakich metod mogę użyć, aby dla każdego klienta znaleźć ofertę z najniższym kosztem całkowitym.
**Prompt:** "Teraz muszę wykonać kolejny krok: dla każdego klienta znaleźć ofertę z najniższym kosztem całkowitym. Ważne, żeby porównywać oferty tylko tego samego klienta, a nie wszystkie oferty razem. Chciałabym poznać różne sposoby rozwiązania tego problemu w Javie. Pokaż mi kilka możliwości, np. z wykorzystaniem zwykłych pętli, dodatkowych list, map lub innych prostych mechanizmów, jeśli mają tutaj zastosowanie.
Dla każdego sposobu:
* wyjaśnij, na czym polega jego działanie
* pokaż prosty przykład kodu
* opisz jego zalety i wady
Szukam metody, która będzie najbardziej uniwersalna. Nie wybieraj za mnie rozwiązania. Najpierw pokaż mi dostępne możliwości, żebym mogła zdecydować, którą z nich chcę zastosować.

Wysyłam również dotychczasowy kod jako punkt odniesienia: 
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * T04. Doradca kredytowy: która oferta jest naprawdę najtańsza? Uruchomienie:
 * java -cp out Projekt dane wyniki Program MUSI przyjmować dwa argumenty:
 * katalog z danymi i katalog na wyniki. Prowadzący uruchomi go na innych danych
 * w tym samym formacie (dane ukryte).
 */
public class Projekt {

    public static void main(String[] args) {
        String dane = args.length > 0 ? args[0] : "dane";
        String wyniki = args.length > 1 ? args[1] : "wyniki";

        List<String[]> oferty = Csv.wczytaj(dane + "/oferty.csv");
        System.out.println("Wczytano wierszy z oferty.csv: " + oferty.size());

        List<String> wynik = new ArrayList<>();        // wiersze pliku wynik.csv (bez nagłówka)
        List<String> odrzucone = new ArrayList<>();    // wiersze "id;powod"

        List<String[]> wyliczone = new ArrayList<>();

        Set<String> wykorzystane = new HashSet<>();
        int unikalne = 0;
        int poprawne = 0;

        for (String[] w : oferty) {
            if (w == null || w.length != 8) {
                continue;
            }

            for (int i = 0; i < w.length; i++) {
                w[i] = w[i].trim();
            }

            String id = w[0];

            if (!wykorzystane.add(id)) {
                continue;
            }

            unikalne++;

            String kwotaTekst = w[3].replace(",", ".");
            double kwota = Double.parseDouble(kwotaTekst);

            String oprocentowanieTekst = w[4].replace(",", ".");
            double oprocentowanie = Double.parseDouble(oprocentowanieTekst);

            String prowizjaTekst = w[7].replace(",", ".");
            double prowizjaProc = Double.parseDouble(prowizjaTekst);

            int liczbaRat;

            if (w[5].contains("lat")) {
                String[] elementy = w[5].split(" ");
                int lata = Integer.parseInt(elementy[0]);
                liczbaRat = lata * 12;
            } else {
                liczbaRat = Integer.parseInt(w[5]);
            }

            if (kwota <= 0) {
                odrzucone.add(id + ";kwota");
                continue;
            }

            if (liczbaRat < 1 || liczbaRat > 360) {
                odrzucone.add(id + ";raty");
                continue;
            }

            if (oprocentowanie < 0 || oprocentowanie > 25) {
                odrzucone.add(id + ";oprocentowanie");
                continue;
            }

            String typ = w[6];

            if (!typ.equals("R") && !typ.equals("M")) {
                odrzucone.add(id + ";typ");
                continue;
            }

            poprawne++;

            double rataPierwsza;
            double sumaOdsetek;

            if (typ.equals("R")) {
                rataPierwsza = Reguly.rataRowna(kwota, oprocentowanie, liczbaRat);
                sumaOdsetek = Reguly.sumaOdsetekRowne(kwota, oprocentowanie, liczbaRat);
            } else {
                rataPierwsza = Reguly.pierwszaRataMalejaca(kwota, oprocentowanie, liczbaRat);
                sumaOdsetek = Reguly.sumaOdsetekMalejace(kwota, oprocentowanie, liczbaRat);
            }

            double prowizja = Csv.grosze(kwota * prowizjaProc / 100);
            double kosztCalkowity = Csv.grosze(sumaOdsetek + prowizja);

            String[] ofertaPrzyjeta = {
                id,
                w[1],
                Csv.kwota(rataPierwsza),
                Csv.kwota(sumaOdsetek),
                Csv.kwota(prowizja),
                Csv.kwota(kosztCalkowity),
                typ
            };
            wyliczone.add(ofertaPrzyjeta);

        }

        System.out.println("Unikalne oferty: " + unikalne);

        System.out.println("Odrzucone: " + odrzucone.size());
        System.out.println("Poprawne: " + poprawne);

        Csv.zapisz(wyniki + "/wynik.csv", "id_oferty;klient;rata_pierwsza;suma_odsetek;prowizja;koszt_calkowity;najtansza", wynik);
        Csv.zapisz(wyniki + "/odrzucone.csv", "id;powod", odrzucone);

        List<String> podsumowanie = new ArrayList<>();
        podsumowanie.add("liczba_ofert=" + 0);   // TODO: oferty w wyniku
        podsumowanie.add("oferty_odrzucone=" + 0);   // TODO: oferty odrzucone
        podsumowanie.add("liczba_klientow=" + 0);   // TODO: klienci z co najmniej jedną ofertą
        podsumowanie.add("koszt_najtanszych=" + 0);   // TODO: suma kosztów całkowitych ofert najtańszych [zł]
        podsumowanie.add("najtansze_malejace=" + 0);   // TODO: ile najtańszych ofert ma raty malejące
        podsumowanie.add("najwieksza_roznica=" + 0);   // TODO: największa różnica koszt najdroższej − najtańszej oferty jednego klienta [zł]
        Csv.zapisz(wyniki + "/podsumowanie.txt", "# podsumowanie", podsumowanie);
    }
}"
**Odpowiedź AI (skrót):** wytłumaczyło mi metody: zwykłych pętli (porównywanie każdej oferty z pozostałymi), stworzenia dodatkowych list klientów i najtańszych ofert, map (Map<String, String[]> najtansze = new HashMap<>();), sortowania ofert według klienta i kosztu
**Jak sprawdziłem:** uruchomiłam program po zbudowaniu mapy. kod się nie skompilował, ale wynikało to z mojego błędu, a nie złej odpowiedzi AI
**Decyzja:** częściowo przyjęte: z pośród przedstawionych metod wybrałam mapę, ponieważ pozwala ona przejrzeć listę ofert raz; wzorując się na wskazówkach stworzyłam pierwszą wersję kodu


## Wpis 11 - 2026-12-29
**Cel:** chciałam poprawić błąd w napisanym kodzie. kod się nie kompilował, program zgłaszał błąd:
 src/Projekt.java:123: error: incompatible types: String cannot be converted to double
                double koszt = oferta[5];
                                     ^
src/Projekt.java:129: error: incompatible types: String cannot be converted to double
                    double poprzedniKoszt = poprzednia[5];
                                                      ^
2 errors 
**Prompt:** "Zdecydowałam się na wykorzystanie mapy w swoim projekcie. Jednak po próbie napisania kodu, stosując się do wskazówek z poprzedniej odpowiedzi, program zwraca błąd: src/Projekt.java:123: error: incompatible types: String cannot be converted to double
                double koszt = oferta[5];
                                     ^
src/Projekt.java:129: error: incompatible types: String cannot be converted to double
                    double poprzedniKoszt = poprzednia[5];
                                                      ^
2 errors 
Czy możesz mi wyjaśnić, dlaczego pojawiają się te błędy i jak mogę je naprawić?
 
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Map;
import java.util.HashMap;

/**
 * T04. Doradca kredytowy: która oferta jest naprawdę najtańsza? Uruchomienie:
 * java -cp out Projekt dane wyniki Program MUSI przyjmować dwa argumenty:
 * katalog z danymi i katalog na wyniki. Prowadzący uruchomi go na innych danych
 * w tym samym formacie (dane ukryte).
 */
public class Projekt {

    public static void main(String[] args) {
        String dane = args.length > 0 ? args[0] : "dane";
        String wyniki = args.length > 1 ? args[1] : "wyniki";

        List<String[]> oferty = Csv.wczytaj(dane + "/oferty.csv");
        System.out.println("Wczytano wierszy z oferty.csv: " + oferty.size());

        List<String> wynik = new ArrayList<>();        // wiersze pliku wynik.csv (bez nagłówka)
        List<String> odrzucone = new ArrayList<>();    // wiersze "id;powod"

        List<String[]> wyliczone = new ArrayList<>();

        Set<String> wykorzystane = new HashSet<>();

        Map<String, String[]> najtansze = new HashMap<>();

        int unikalne = 0;
        int poprawne = 0;

        for (String[] w : oferty) {
            if (w == null || w.length != 8) {
                continue;
            }

            for (int i = 0; i < w.length; i++) {
                w[i] = w[i].trim();
            }

            String id = w[0];

            if (!wykorzystane.add(id)) {
                continue;
            }

            unikalne++;

            String kwotaTekst = w[3].replace(",", ".");
            double kwota = Double.parseDouble(kwotaTekst);

            String oprocentowanieTekst = w[4].replace(",", ".");
            double oprocentowanie = Double.parseDouble(oprocentowanieTekst);

            String prowizjaTekst = w[7].replace(",", ".");
            double prowizjaProc = Double.parseDouble(prowizjaTekst);

            int liczbaRat;

            if (w[5].contains("lat")) {
                String[] elementy = w[5].split(" ");
                int lata = Integer.parseInt(elementy[0]);
                liczbaRat = lata * 12;
            } else {
                liczbaRat = Integer.parseInt(w[5]);
            }

            if (kwota <= 0) {
                odrzucone.add(id + ";kwota");
                continue;
            }

            if (liczbaRat < 1 || liczbaRat > 360) {
                odrzucone.add(id + ";raty");
                continue;
            }

            if (oprocentowanie < 0 || oprocentowanie > 25) {
                odrzucone.add(id + ";oprocentowanie");
                continue;
            }

            String typ = w[6];

            if (!typ.equals("R") && !typ.equals("M")) {
                odrzucone.add(id + ";typ");
                continue;
            }

            poprawne++;

            double rataPierwsza;
            double sumaOdsetek;

            if (typ.equals("R")) {
                rataPierwsza = Reguly.rataRowna(kwota, oprocentowanie, liczbaRat);
                sumaOdsetek = Reguly.sumaOdsetekRowne(kwota, oprocentowanie, liczbaRat);
            } else {
                rataPierwsza = Reguly.pierwszaRataMalejaca(kwota, oprocentowanie, liczbaRat);
                sumaOdsetek = Reguly.sumaOdsetekMalejace(kwota, oprocentowanie, liczbaRat);
            }

            double prowizja = Csv.grosze(kwota * prowizjaProc / 100);
            double kosztCalkowity = Csv.grosze(sumaOdsetek + prowizja);

            String[] ofertaPrzyjeta = {
                id,
                w[1],
                Csv.kwota(rataPierwsza),
                Csv.kwota(sumaOdsetek),
                Csv.kwota(prowizja),
                Csv.kwota(kosztCalkowity),
                typ
            };
            wyliczone.add(ofertaPrzyjeta);

            for (String[] oferta : wyliczone) {
                String klient = oferta[1];
                double koszt = oferta[5];

                if(!najtansze.containsKey(klient)) {
                    najtansze.put(klient, oferta);
                } else {
                    String[] poprzednia = najtansze.get(klient);
                    double poprzedniKoszt = poprzednia[5];

                    if (koszt < poprzedniKoszt) {
                    najtansze.put(klient, oferta);
                    }
                }

            }

        }

        System.out.println("Unikalne oferty: " + unikalne);

        System.out.println("Odrzucone: " + odrzucone.size());
        System.out.println("Poprawne: " + poprawne);

        Csv.zapisz(wyniki + "/wynik.csv", "id_oferty;klient;rata_pierwsza;suma_odsetek;prowizja;koszt_calkowity;najtansza", wynik);
        Csv.zapisz(wyniki + "/odrzucone.csv", "id;powod", odrzucone);

        List<String> podsumowanie = new ArrayList<>();
        podsumowanie.add("liczba_ofert=" + 0);   // TODO: oferty w wyniku
        podsumowanie.add("oferty_odrzucone=" + 0);   // TODO: oferty odrzucone
        podsumowanie.add("liczba_klientow=" + 0);   // TODO: klienci z co najmniej jedną ofertą
        podsumowanie.add("koszt_najtanszych=" + 0);   // TODO: suma kosztów całkowitych ofert najtańszych [zł]
        podsumowanie.add("najtansze_malejace=" + 0);   // TODO: ile najtańszych ofert ma raty malejące
        podsumowanie.add("najwieksza_roznica=" + 0);   // TODO: największa różnica koszt najdroższej − najtańszej oferty jednego klienta [zł]
        Csv.zapisz(wyniki + "/podsumowanie.txt", "# podsumowanie", podsumowanie);
    }
}

Nie przepisuj całego programu i nie podawaj od razu gotowego rozwiązania do skopiowania. Chciałabym samodzielnie poprawić swój kod, rozumiejąc, co zmieniam i dlaczego."
**Odpowiedź AI (skrót):** wytłumaczyło mi, że mam zły format zmiennych. zmienne koszt i poprzedniKoszt były typu tekstowego (String), więc musiałam przekonwertować je na typ double używając Double.parseDouble(). jednocześnie przypomniał mi, że muszę zamienić "," na "." w liczbach dziesiętnych (replace())
**Jak sprawdziłem:** wprowadziłam wskazane poprawki i sprawdziłam, czy kod się kompiluje, błędy String cannot be converted to double zniknęły
**Decyzja:** przyjęte: wprowadziłam poprawki w kodzie, kod się kompilował, jednak jeden z } był podkreślony; postanowiłam ponownie zadać pytanie

## Wpis 12 - 2026-12-29
**Cel:** kod się kompilował, ale jeden z } był podkreślany, więc zapytałam dlaczego
**Prompt:** "Nadal jest błąd w kodzie: 
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Map;
import java.util.HashMap;

/**
 * T04. Doradca kredytowy: która oferta jest naprawdę najtańsza? Uruchomienie:
 * java -cp out Projekt dane wyniki Program MUSI przyjmować dwa argumenty:
 * katalog z danymi i katalog na wyniki. Prowadzący uruchomi go na innych danych
 * w tym samym formacie (dane ukryte).
 */
public class Projekt {

    public static void main(String[] args) {
        String dane = args.length > 0 ? args[0] : "dane";
        String wyniki = args.length > 1 ? args[1] : "wyniki";

        List<String[]> oferty = Csv.wczytaj(dane + "/oferty.csv");
        System.out.println("Wczytano wierszy z oferty.csv: " + oferty.size());

        List<String> wynik = new ArrayList<>();        // wiersze pliku wynik.csv (bez nagłówka)
        List<String> odrzucone = new ArrayList<>();    // wiersze "id;powod"

        List<String[]> wyliczone = new ArrayList<>();

        Set<String> wykorzystane = new HashSet<>();

        Map<String, String[]> najtansze = new HashMap<>();

        int unikalne = 0;
        int poprawne = 0;

        for (String[] w : oferty) {
            if (w == null || w.length != 8) {
                continue;
            }

            for (int i = 0; i < w.length; i++) {
                w[i] = w[i].trim();
            }

            String id = w[0];

            if (!wykorzystane.add(id)) {
                continue;
            }

            unikalne++;

            String kwotaTekst = w[3].replace(",", ".");
            double kwota = Double.parseDouble(kwotaTekst);

            String oprocentowanieTekst = w[4].replace(",", ".");
            double oprocentowanie = Double.parseDouble(oprocentowanieTekst);

            String prowizjaTekst = w[7].replace(",", ".");
            double prowizjaProc = Double.parseDouble(prowizjaTekst);

            int liczbaRat;

            if (w[5].contains("lat")) {
                String[] elementy = w[5].split(" ");
                int lata = Integer.parseInt(elementy[0]);
                liczbaRat = lata * 12;
            } else {
                liczbaRat = Integer.parseInt(w[5]);
            }

            if (kwota <= 0) {
                odrzucone.add(id + ";kwota");
                continue;
            }

            if (liczbaRat < 1 || liczbaRat > 360) {
                odrzucone.add(id + ";raty");
                continue;
            }

            if (oprocentowanie < 0 || oprocentowanie > 25) {
                odrzucone.add(id + ";oprocentowanie");
                continue;
            }

            String typ = w[6];

            if (!typ.equals("R") && !typ.equals("M")) {
                odrzucone.add(id + ";typ");
                continue;
            }

            poprawne++;

            double rataPierwsza;
            double sumaOdsetek;

            if (typ.equals("R")) {
                rataPierwsza = Reguly.rataRowna(kwota, oprocentowanie, liczbaRat);
                sumaOdsetek = Reguly.sumaOdsetekRowne(kwota, oprocentowanie, liczbaRat);
            } else {
                rataPierwsza = Reguly.pierwszaRataMalejaca(kwota, oprocentowanie, liczbaRat);
                sumaOdsetek = Reguly.sumaOdsetekMalejace(kwota, oprocentowanie, liczbaRat);
            }

            double prowizja = Csv.grosze(kwota * prowizjaProc / 100);
            double kosztCalkowity = Csv.grosze(sumaOdsetek + prowizja);

            String[] ofertaPrzyjeta = {
                id,
                w[1],
                Csv.kwota(rataPierwsza),
                Csv.kwota(sumaOdsetek),
                Csv.kwota(prowizja),
                Csv.kwota(kosztCalkowity),
                typ
            };
            wyliczone.add(ofertaPrzyjeta);

            for (String[] oferta : wyliczone) {
                String klient = oferta[1];
                String kosztTekst = oferta[5].replace(",", ".");
                double koszt = Double.parseDouble(kosztTekst);

                if(!najtansze.containsKey(klient)) {
                    najtansze.put(klient, oferta);
                } else {
                    String[] poprzednia = najtansze.get(klient);
                    String poprzedniKosztTekst = poprzednia[5].replace(",", ".");
                    double poprzedniKoszt = Double.parseDouble(poprzedniKosztTekst);

                    if (koszt < poprzedniKoszt) {
                    najtansze.put(klient, oferta);
                    }
                }

            }

        }

        System.out.println("Unikalne oferty: " + unikalne);

        System.out.println("Odrzucone: " + odrzucone.size());
        System.out.println("Poprawne: " + poprawne);

        Csv.zapisz(wyniki + "/wynik.csv", "id_oferty;klient;rata_pierwsza;suma_odsetek;prowizja;koszt_calkowity;najtansza", wynik);
        Csv.zapisz(wyniki + "/odrzucone.csv", "id;powod", odrzucone);

        List<String> podsumowanie = new ArrayList<>();
        podsumowanie.add("liczba_ofert=" + 0);   // TODO: oferty w wyniku
        podsumowanie.add("oferty_odrzucone=" + 0);   // TODO: oferty odrzucone
        podsumowanie.add("liczba_klientow=" + 0);   // TODO: klienci z co najmniej jedną ofertą
        podsumowanie.add("koszt_najtanszych=" + 0);   // TODO: suma kosztów całkowitych ofert najtańszych [zł]
        podsumowanie.add("najtansze_malejace=" + 0);   // TODO: ile najtańszych ofert ma raty malejące
        podsumowanie.add("najwieksza_roznica=" + 0);   // TODO: największa różnica koszt najdroższej − najtańszej oferty jednego klienta [zł]
        Csv.zapisz(wyniki + "/podsumowanie.txt", "# podsumowanie", podsumowanie);
    }
}


Program podkreśla mi przedostatni } w pętli for (String[] w : oferty). Jak to naprawić, czy napewno każda część kodu znajduje się we właściwym miejscu? Nie przepisuj całego programu i nie podawaj od razu gotowego rozwiązania do skopiowania. Chciałabym samodzielnie poprawić swój kod, rozumiejąc, co zmieniam i dlaczego.
"
**Odpowiedź AI (skrót):** zwróciło uwagę, że pętle for (String[] oferta : wyliczone) umieściłam w środku pętli for (String[] w : oferty), stąd wynikał błąd
**Jak sprawdziłem:** przeniosłam pętle for (String[] oferta : wyliczone) poza pierwszą pętle i sprawdziłam, czy kod się kompiluje. dodałam linijkę: System.out.println("Klienci: " + najtansze.size()) i uzyskałam odpowiedź Klienci: 25
**Decyzja:** przyjęte: nowy kod się kompilował i uzyskałam prawidłową odpowiedź, że klientów jest 25

## Wpis 13 - 2026-12-30
**Cel:** chciałam się dowiedzieć jak obliczyć łączny koszt wszystkich ofert
**Prompt:** „Mam już przygotowaną mapę najtansze, w której dla każdego klienta znajduje się jego najtańsza oferta. Chcę teraz obliczyć łączny koszt wszystkich tych ofert. Wyjaśnij mi krok po kroku, jak mogę to zrobić w Javie.


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Map;
import java.util.HashMap;

/**
 * T04. Doradca kredytowy: która oferta jest naprawdę najtańsza? Uruchomienie:
 * java -cp out Projekt dane wyniki Program MUSI przyjmować dwa argumenty:
 * katalog z danymi i katalog na wyniki. Prowadzący uruchomi go na innych danych
 * w tym samym formacie (dane ukryte).
 */
public class Projekt {

    public static void main(String[] args) {
        String dane = args.length > 0 ? args[0] : "dane";
        String wyniki = args.length > 1 ? args[1] : "wyniki";

        List<String[]> oferty = Csv.wczytaj(dane + "/oferty.csv");
        System.out.println("Wczytano wierszy z oferty.csv: " + oferty.size());

        List<String> wynik = new ArrayList<>();        // wiersze pliku wynik.csv (bez nagłówka)
        List<String> odrzucone = new ArrayList<>();    // wiersze "id;powod"

        List<String[]> wyliczone = new ArrayList<>();

        Set<String> wykorzystane = new HashSet<>();

        Map<String, String[]> najtansze = new HashMap<>();

        int unikalne = 0;
        int poprawne = 0;

        for (String[] w : oferty) {
            if (w == null || w.length != 8) {
                continue;
            }

            for (int i = 0; i < w.length; i++) {
                w[i] = w[i].trim();
            }

            String id = w[0];

            if (!wykorzystane.add(id)) {
                continue;
            }

            unikalne++;

            String kwotaTekst = w[3].replace(",", ".");
            double kwota = Double.parseDouble(kwotaTekst);

            String oprocentowanieTekst = w[4].replace(",", ".");
            double oprocentowanie = Double.parseDouble(oprocentowanieTekst);

            String prowizjaTekst = w[7].replace(",", ".");
            double prowizjaProc = Double.parseDouble(prowizjaTekst);

            int liczbaRat;

            if (w[5].contains("lat")) {
                String[] elementy = w[5].split(" ");
                int lata = Integer.parseInt(elementy[0]);
                liczbaRat = lata * 12;
            } else {
                liczbaRat = Integer.parseInt(w[5]);
            }

            if (kwota <= 0) {
                odrzucone.add(id + ";kwota");
                continue;
            }

            if (liczbaRat < 1 || liczbaRat > 360) {
                odrzucone.add(id + ";raty");
                continue;
            }

            if (oprocentowanie < 0 || oprocentowanie > 25) {
                odrzucone.add(id + ";oprocentowanie");
                continue;
            }

            String typ = w[6];

            if (!typ.equals("R") && !typ.equals("M")) {
                odrzucone.add(id + ";typ");
                continue;
            }

            poprawne++;

            double rataPierwsza;
            double sumaOdsetek;

            if (typ.equals("R")) {
                rataPierwsza = Reguly.rataRowna(kwota, oprocentowanie, liczbaRat);
                sumaOdsetek = Reguly.sumaOdsetekRowne(kwota, oprocentowanie, liczbaRat);
            } else {
                rataPierwsza = Reguly.pierwszaRataMalejaca(kwota, oprocentowanie, liczbaRat);
                sumaOdsetek = Reguly.sumaOdsetekMalejace(kwota, oprocentowanie, liczbaRat);
            }

            double prowizja = Csv.grosze(kwota * prowizjaProc / 100);
            double kosztCalkowity = Csv.grosze(sumaOdsetek + prowizja);

            String[] ofertaPrzyjeta = {
                id,
                w[1],
                Csv.kwota(rataPierwsza),
                Csv.kwota(sumaOdsetek),
                Csv.kwota(prowizja),
                Csv.kwota(kosztCalkowity),
                typ
            };
            wyliczone.add(ofertaPrzyjeta);

        }

        for (String[] oferta : wyliczone) {
                String klient = oferta[1];
                String kosztTekst = oferta[5].replace(",", ".");
                double koszt = Double.parseDouble(kosztTekst);

                if(!najtansze.containsKey(klient)) {
                    najtansze.put(klient, oferta);
                } else {
                    String[] poprzednia = najtansze.get(klient);
                    String poprzedniKosztTekst = poprzednia[5].replace(",", ".");
                    double poprzedniKoszt = Double.parseDouble(poprzedniKosztTekst);

                    if (koszt < poprzedniKoszt) {
                    najtansze.put(klient, oferta);
                    }
                }

            }

            for (String [] oferta : wyliczone) {
                String klient = oferta[1];
                String [] najtansza = najtansze.get(klient);
                String znacznik = "0";

                if(oferta[0].equals(najtansza[0])) {
                    znacznik = "1";
                }

                String wynikKoncowy = oferta[0] + ";" + 
                oferta[1] + ";" + oferta[2] + ";" +
                oferta[3] + ";" + oferta[4] + ";" +
                oferta[5] + ";" + znacznik;

                wynik.add(wynikKoncowy);
            }
”
**Odpowiedź AI (skrót):** przedstawił mi kroki napisania kodu:
Krok 1. Przygotuj zmienną na sumę
Krok 2. Przejdź po ofertach zapisanych w mapie
Krok 3. Pobierz koszt z tablicy oferty
Krok 4. Zamień tekst na liczbę
Krok 5. Dodaj koszt do sumy
i krótko objaśnił każdy krok
**Jak sprawdziłem:** napisałam kod według wytycznych i sprawdzilam, czy się kompiluje.
**Decyzja:** przyjęte: kod z zastosowaną logiką się kompiluje i działa.

## Wpis 14 - 2026-12-30
**Cel:** chciałam się dowiedzieć jak obliczyć różnicę między najdroższą i najtańszą ofertą.
**Prompt:** „Dobrze. Teraz chciałabym obliczyć dla każdego klienta różnicę między między najdroższą i najtańszą ofertą. Następnie chciałabym zapisać tylko największą z otrzymanych różnic. Stworzyłam już mapę dla najdroższych ofert: 
            for (String[] oferta : wyliczone) {
                String klient2 = oferta[1];
                String kosztTekst2 = oferta[5].replace(",", ".");
                double koszt2 = Double.parseDouble(kosztTekst2);

                if(!najdrozsze.containsKey(klient2)) {
                        najdrozsze.put(klient2, oferta);
                } else {
                    String[] poprzednia2 = najdrozsze.get(klient2);
                    String poprzedniKosztTekst2 = poprzednia2[5].replace(",", ".");
                    double poprzedniKoszt2 = Double.parseDouble(poprzedniKosztTekst2);

                    if (koszt2 > poprzedniKoszt2) {
                    najdrozsze.put(klient2, oferta);
                    }
                }

            }

wytłumacz mi krok po kroku jak mogłabym napisać taką różnicę w Javie. Nie twórz samodzielnie kodu. Wytłumacz logikę, kod chcę napisać sama. ”
**Odpowiedź AI (skrót):** przedstawił mi kroki napisania kodu:
Krok 1. Przygotuj zmienną na największą różnicę
Krok 2. Przejdź po klientach
Krok 3. Pobierz koszty obu ofert
Krok 4. Zamień koszty na liczby
Krok 5. Oblicz różnicę
Krok 6. Sprawdź, czy różnica jest największa
Krok 7. Zapisz wynik
i krótko objaśnił każdy krok
**Jak sprawdziłem:** napisałam kod według wytycznych i sprawdzilam, czy się kompiluje.
**Decyzja:** przyjęte: kod z zastosowaną logiką się kompiluje i działa.
