# T04. Doradca kredytowy: która oferta jest naprawdę najtańsza?

Zestaw dla indeksu **04**. Ten sam temat mogą mieć inne osoby: ich dane i problemy w danych są inne.

Firma pośrednictwa kredytowego zbiera dla klientów oferty z kilku banków. Doradcy porównywali je dotąd po wysokości pierwszej raty, co bywało drogie dla klientów. Potrzebny jest program, który dla każdej oferty policzy ratę, odsetki i koszt całkowity oraz wskaże najtańszą ofertę dla każdego klienta.

**Pytanie biznesowe:** Którą ofertę polecić każdemu klientowi i ile klienci zaoszczędzą względem najdroższej?

**Na zajęciach:** wzory finansowe i zaokrąglenia (zaj. 1), reguły odrzucenia (zaj. 2), metody i testy (zaj. 4).

## Dane (katalog `dane/`)

### oferty.csv

| kolumna | znaczenie |
|---|---|
| `id_oferty` | identyfikator oferty |
| `klient` | identyfikator klienta |
| `bank` | nazwa banku |
| `kwota` | kwota kredytu [zł] |
| `oprocentowanie` | oprocentowanie roczne [%] |
| `liczba_rat` | liczba rat miesięcznych |
| `typ_rat` | R = raty równe, M = raty malejące |
| `prowizja_proc` | prowizja banku [% kwoty] |

Opis kolumn podaje znaczenie zamierzone. Prawdziwe dane bywają od niego różne (formaty, jednostki, powtórzenia, wiersze, które nie powinny trafić do rozliczenia). Znalezienie i obsłużenie tego w kodzie jest częścią zadania. Uwaga: program będzie uruchomiony na danych ukrytych z problemami tego samego rodzaju, ale w innych wierszach.

## Reguły biznesowe

1. Oprocentowanie miesięczne r = oprocentowanie roczne / 100 / 12.
2. Raty równe: rata = K · r / (1 − (1 + r)^(−n)), a przy r = 0: K / n; rata zaokrąglona do grosza; suma odsetek = n · rata − K.
3. Raty malejące: pierwsza rata = K / n + K · r; suma odsetek = K · r · (n + 1) / 2; obie zaokrąglone do grosza.
4. Prowizja = K · prowizja_proc / 100 (do grosza). Koszt całkowity = suma odsetek + prowizja.
5. Dla każdego klienta najtańsza oferta (najniższy koszt całkowity) dostaje znacznik najtansza = 1, pozostałe 0.

## Reguły odrzucenia

Identyfikator w `odrzucone.csv`: id_oferty; reguły w kolejności: kwota, raty, oprocentowanie, typ.

| powód (dokładnie ten tekst) | kiedy |
|---|---|
| `kwota` | kwota ≤ 0 |
| `raty` | liczba rat < 1 albo > 360 |
| `oprocentowanie` | oprocentowanie < 0 albo > 25 |
| `typ` | typ rat inny niż R albo M |

Wiersz odrzucony nie wchodzi do obliczeń. Wiersze, które nie są prawdziwymi danymi (np. testowe, powtórzone), pomijamy bez wpisu do `odrzucone.csv`.

## Wymagane metody w `src/Reguly.java`

Sygnatur nie wolno zmieniać. Pieniądze zaokrąglamy do grosza: `Math.round(x * 100) / 100.0`.

| metoda | co zwraca |
|---|---|
| `static double rataRowna(double kwota, double oprRoczne, int n)` | rata równa, zaokrąglona do grosza |
| `static double sumaOdsetekRowne(double kwota, double oprRoczne, int n)` | n · rata − kwota, do grosza |
| `static double sumaOdsetekMalejace(double kwota, double oprRoczne, int n)` | K · r · (n + 1) / 2, do grosza |
| `static double pierwszaRataMalejaca(double kwota, double oprRoczne, int n)` | K / n + K · r, do grosza |

## Wyniki (katalog `wyniki/`)

- `wynik.csv`: nagłówek `id_oferty;klient;rata_pierwsza;suma_odsetek;prowizja;koszt_calkowity;najtansza`; jedna linia na poprawną ofertę; rata_pierwsza dla rat równych = rata. Separator średnik, kwoty z kropką i dwoma miejscami po przecinku.
- `odrzucone.csv`: nagłówek `id;powod`.
- `podsumowanie.txt`: linie `klucz=wartość`:

  - `liczba_ofert`: oferty w wyniku
  - `oferty_odrzucone`: oferty odrzucone
  - `liczba_klientow`: klienci z co najmniej jedną ofertą
  - `koszt_najtanszych`: suma kosztów całkowitych ofert najtańszych [zł]
  - `najtansze_malejace`: ile najtańszych ofert ma raty malejące
  - `najwieksza_roznica`: największa różnica koszt najdroższej − najtańszej oferty jednego klienta [zł]

Uruchomienie: `javac -d out src/*.java` i `java -cp out Projekt dane wyniki`.

## Próbka do rachunku ręcznego

`dane/probka_reczna.csv` zawiera 6 identyfikatorów. Dla każdego w `RACHUNEK.md`: co jest w pliku, co z tym zrobiłeś, wynik policzony ręcznie (kalkulator, bez programu) i porównanie z wynikiem programu.
