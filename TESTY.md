# Testy z rachunkiem ręcznym

Każdy test z `src/Testy.java` ma tu wiersz z rachunkiem zrobionym ręcznie (kalkulator, kartka), ZANIM uruchomisz program.
Wymagane: co najmniej 12 testów, w tym granice każdego progu (wartość na progu, tuż pod i tuż nad nim) i przypadki brzegowe.

| nr | metoda i dane wejściowe | rachunek ręczny | oczekiwane | co sprawdza |
|---|---|---|---|---|
| 1 | pierwszaRataMalejaca(12000, 12, 12) | r = 12/100/12 = 0,01; 12000/12 + 12000·0,01 = 1000 + 120 | 1120.00 | zwykły przypadek, dzielenie oprocentowania przez 12 |
| 2 | sumaOdsetekMalejace(12000, 12, 12) | 12000·0,01·(12+1)/2 = 120·13/2 | 780.00 | zwykły przypadek, wzór z (n+1)/2 |
| 3 | rataRowna(12000, 12, 12) | 12000*0,01/(1-(1+0,01)^-12) | 1066.19 | zwykły przypadek, standardowe liczenie raty |
| 4 | rataRowna(12000, 0, 12) | r = 0, więc rata = K / n = 12000 / 12 | 1000.00 | oprocentowanie 0%, brak dzielenia przez zero |
| 5 | rataRowna(12000, 12, 1) | r = 0,01; przy n = 1 spłacam kapitał i odsetki za jeden miesiąc: 12000 + 12000·0,01 | 12120.00 | jedna rata, cały kapitał i miesięczne odsetki naraz |
| 6 | rataRowna(300000, 6, 360) | r = 0,005; 1798.65 : PMT(0,5%; 360; −300000) | 1798.65 | długi okres kredytowania, 360 rat |