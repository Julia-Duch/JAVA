# Testy z rachunkiem ręcznym

Każdy test z `src/Testy.java` ma tu wiersz z rachunkiem zrobionym ręcznie (kalkulator, kartka), ZANIM uruchomisz program.
Wymagane: co najmniej 12 testów, w tym granice każdego progu (wartość na progu, tuż pod i tuż nad nim) i przypadki brzegowe.

| nr | metoda i dane wejściowe | rachunek ręczny | oczekiwane | co sprawdza |
|---|---|---|---|---|
| 1 | pierwszaRataMalejaca(12000, 12, 12) | r = 12/100/12 = 0,01; 12000/12 + 12000·0,01 = 1000 + 120 | 1120.00 | zwykły przypadek, dzielenie oprocentowania przez 12 |
| 2 | sumaOdsetekMalejace(12000, 12, 12) | 12000·0,01·(12+1)/2 = 120·13/2 | 780.00 | zwykły przypadek, wzór z (n+1)/2 |