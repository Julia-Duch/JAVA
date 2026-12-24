# Plan (kamień 1: zapisz i wyślij PRZED pisaniem programu)

## Zadanie własnymi słowami
(3–4 zdania: kto będzie używał programu, co program liczy, jaka liczba jest odpowiedzią na pytanie biznesowe)

Celem projektu jest stworzenie programu, który pomoże doradcom kredytowym porównywać oferty kredytowe pochodzące z różnych banków. Program będzie wczytywał dane z pliku oferty.csv, a następnie obliczał dla każdej oferty wysokość pierwszej raty, sumę odsetek, prowizję oraz całkowity koszt kredytu. Na podstawie całkowitego kosztu program wskaże najtańszą ofertę dla każdego klienta. Dzięki temu doradca będzie mógł zaproponować klientowi korzystniejszy kredyt i sprawdzić, jaka jest różnica między najtańszą a najdroższą ofertą.

## Reguły, które łatwo pomylić
(granice progów, kolejność zaokrągleń, kolejność reguł odrzucenia; przy każdej: jak to rozumiesz)
- Granice odrzucenia - oferta z dokładnie 360 ratami albo oprocentowaniem dokładnie 25% jest przyjmowana, bo odrzucam dopiero liczbę rat powyżej 360 i oprocentowanie powyżej 25%. Podobnie przyjmuję 1 ratę i oprocentowanie 0.
- Oprocentowanie równe 0 - standardowy wzór na ratę równą ma wtedy w mianowniku zero, więc rata to kwota kredytu podzielona przez liczbę rat, zaokrąglona do grosza.
- Suma odsetek przy ratach równych - liczę ją jako n · rata − K, gdzie rata jest już zaokrąglona do grosza. Wynik też zaokrąglam do grosza, bo mnożenie w double może dać liczbę w rodzaju 794.2799999. Zaokrąglenie raty wpływa więc na sumę odsetek.
- Przypadek 1000 zł, 0%, 3 raty - rata to 333,33 zł, trzy raty dają 999,99 zł, więc suma odsetek według wzoru z karty wynosi −0,01 zł. To znany efekt zaokrąglenia. Trzymam się wzoru z karty i dopiszę ten przypadek do TESTY.md.
- Prowizja - w Reguly.java nie ma na nią metody, więc liczę ją w Projekt.java ze wzoru kwota × prowizja_proc / 100, zaokrąglonej do grosza.
- Remis w koszcie - gdy dwie oferty jednego klienta mają ten sam najniższy koszt całkowity, karta nie mówi, co zrobić. Zapytam prowadzącego, czy obie dostają najtansza=1 (wtedy koszt_najtanszych policzy dwa koszty dla jednego klienta), czy tylko jedna. Do czasu odpowiedzi oznaczam pierwszą z nich w kolejności z pliku. Koszty porównuję po zaokrągleniu do grosza.


## Co może być nie tak z danymi
(co sprawdzisz w plikach: formaty liczb i dat, powtórzenia, jednostki, zapis nazw i kodów, wiersze, które nie są prawdziwymi danymi)
- Brakujące wartości w poszczególnych kolumnach

- Niepoprawne formaty liczb, np. przecinki zamiast kropek dziesiętnych

- Dodatkowe spacje przed lub po wartościach tekstowych

- Niepoprawne lub niejednolite oznaczenia typów rat (R i M)

- Powtarzające się identyfikatory ofert

- Niepoprawne lub puste identyfikatory klientów i ofert

- Nietypowe wartości kwot, oprocentowania, prowizji i liczby rat

- Puste wiersze lub dodatkowe wiersze, które nie zawierają rzeczywistych ofert

- Ewentualne rozbieżności między nagłówkami pliku a oczekiwanym formatem
 

## Plan testów
(przypadki graniczne i brzegowe dla każdej metody z Reguly.java; wynik policzysz ręcznie w TESTY.md)
Poprawność metod z pliku Reguly.java sprawdzę za pomocą co najmniej 12 testów z ręcznie obliczonymi wynikami. Oczekiwane wyniki zapiszę w pliku TESTY.md przed uruchomieniem testów.

Planuję uwzględnić następujące przypadki:

- Metoda rataRowna():
- Standardowy przypadek z dodatnim oprocentowaniem.
- Kredyt z oprocentowaniem równym 0%.
- Kredyt z krótkim okresem spłaty.
- Kredyt z długim okresem spłaty.

- Metoda sumaOdsetekRowne():
- Standardowy przypadek z dodatnim oprocentowaniem.
- Przypadek z oprocentowaniem równym 0%.
- Przypadek, w którym zaokrąglenie raty wpływa na sumę odsetek.

- Metoda sumaOdsetekMalejace():
- Standardowy przypadek z dodatnim oprocentowaniem.
- Przypadek z oprocentowaniem równym 0%.
- Przypadek z inną liczbą rat, aby sprawdzić poprawność wzoru.

- Metoda pierwszaRataMalejaca():
- Standardowy przypadek z dodatnim oprocentowaniem.
- Przypadek z oprocentowaniem równym 0%.
- Przypadek, w którym wynik wymaga zaokrąglenia do grosza.

Dodatkowo zwrócę uwagę na poprawność działania metod dla wartości granicznych i sprawdzę, czy testy wykrywają typowe błędy we wzorach i zaokrągleniach.

Wyniki testów porównam z obliczeniami wykonanymi ręcznie. 

## Plan programu
(kroki w Projekt.java: wczytanie → czyszczenie → odrzucenia → obliczenia → zapis; które metody z Reguly.java gdzie)
1. Wczytanie danych

Odczytanie ofert kredytowych z pliku oferty.csv za pomocą klasy Csv.java. Program będzie pobierał dane z katalogu przekazanego jako argument podczas uruchamiania.

2. Sprawdzenie i przygotowanie danych

Sprawdzenie poprawności odczytanych wartości, usunięcie niepotrzebnych spacji i obsługa wykrytych problemów z formatem danych. Przygotowanie rekordów do dalszej analizy.

3. Odrzucenie niepoprawnych ofert

Sprawdzenie każdej oferty według reguł z karty tematu w określonej kolejności:
kwota ≤ 0,
liczba rat < 1 lub > 360,
oprocentowanie < 0 lub > 25,
typ rat inny niż R lub M.
Odrzucone oferty zostaną zapisane w osobnym pliku wraz z identyfikatorem i dokładnym powodem odrzucenia.

4. Obliczenie kosztów poprawnych ofert

Dla każdej poprawnej oferty program obliczy:
pierwszą ratę,
sumę odsetek,
prowizję banku,
całkowity koszt kredytu
Do obliczeń zostaną wykorzystane metody z klasy Reguly.java:
rataRowna(),
sumaOdsetekRowne(),
sumaOdsetekMalejace(),
pierwszaRataMalejaca().

5. Wybór najtańszej oferty

Program porówna całkowite koszty ofert każdego klienta. Najtańsza oferta otrzyma oznaczenie najtansza = 1, a pozostałe oferty najtansza = 0

6. Zapis wyników

Program zapisze wyniki w trzech plikach:
wynik.csv – obliczone koszty wszystkich poprawnych ofert;
odrzucone.csv – oferty odrzucone wraz z powodami;
podsumowanie.txt – najważniejsze informacje o wynikach, w tym łączny koszt najtańszych ofert i największą różnicę między najdroższą a najtańszą ofertą jednego klienta.
Program będzie korzystał z katalogu wynikowego przekazanego jako argument podczas uruchamiania.

7. Kontrola poprawności

Na końcu porównam wyniki programu z obliczeniami ręcznymi dla sześciu identyfikatorów z pliku probka_reczna.csv. Sprawdzę również, czy program poprawnie działa na danych zawierających problemy i czy nie jest uzależniony od konkretnych rekordów z mojego pliku.
