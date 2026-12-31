# Rachunek ręczny: próbka z dane/probka_reczna.csv

Dla każdego z 6 identyfikatorów: co jest w pliku (dosłownie), co z tym zrobił program i dlaczego, wynik policzony ręcznie,
wynik programu, czy się zgadzają. Część identyfikatorów dotyczy wierszy z problemami w danych.

## OF709
- W pliku: OF709;K493101;Bank Beta;58000;6,1;24;R;0.25
- Co zrobił program i dlaczego: Program zamienił 6,1 na liczbę dziesiętną oddzieloną "." (6.1), zaakceptował ofertę ponieważ ma ona 24 raty (mniej niż 360) oraz typ R. Potem policzył ratę, odsetki, prowizję i koszt całkowity.
- Rachunek ręczny: 
oprocentowanie miesięczne = 6,1 / 100 / 12 = 0,00508333
rata = 58000 · 0,00508333 / (1 − 1,00508333^(−24)) = 2573,21
suma odsetek = 24 · 2573,21 − 58000 = 3757,04
prowizja = 58000 · 0,25 / 100 = 145,00
koszt całkowity = 3757,04 + 145,00 = 3902,04
- Wynik programu: OF709;K493101;2573.21;3757.04;145.00;3902.04;1
- Zgodne: tak

## OF925
- W pliku: OF925;K652712;Bank Sigma;404000;9.64;10 lat;R;2
- Co zrobił program i dlaczego: Program zamienił 9.64 na liczbę dziesiętną, zaakceptował ofertę ponieważ ma ona 120 rat (mniej niż 360), zamienił zapis 10 lat na 120 oraz zaakceptował typ R. Potem policzył ratę, odsetki, prowizję i koszt całkowity.
- Rachunek ręczny:
oprocentowanie miesięczne = 9,64 / 100 / 12 = 0,00803333
rata = 404000 · 0,00803333 / (1 − 1,00803333^(−120)) = 5258,68
suma odsetek = 120 · 5258,68 − 404000 = 227041,60
prowizja = 404000 · 2 / 100 = 8080,00
koszt całkowity = 227041,60 + 8080,00 = 235121,60
- Wynik programu: OF925;K652712;5258.68;227041.60;8080.00;235121.60;0
- Zgodne: tak

## OF838
- W pliku: OF838;K868608;Bank Beta;433000;0;30 lat;R;1.25
- Co zrobił program i dlaczego: program zamienił 0 na liczbę dziesiętną, przepisał liczbę lat z 30 lat na 360 (nie odrzucił bo reguła zezwala na 360 rat). Zaakceptował ją też ze względu na typ R. Potem policzył ratę, odsetki, prowizję i koszt całkowity.
- Rachunek ręczny: 
r = 0 / 100 / 12 = 0
rata = 433000 / 360 = 1202,78
suma odsetek = 360 · 1202,78 − 433000 = 0,80
prowizja = 433000 · 1,25 / 100 = 5412,50
koszt całkowity = 0,80 + 5412,50 = 5413,30
- Wynik programu: OF838;K868608;1202.78;0.80;5412.50;5413.30;1
- Zgodne: tak

## OF777
- W pliku: OF777;K468104;Bank Alfa;172000;7.91;240;M;1
- Co zrobił program i dlaczego: program zamienił 7.91 na liczbę dziesiętną, zaakceptował liczbę rat 240 (bo mniej niż 360) oraz typ M. Potem policzył ratę, odsetki, prowizję i koszt całkowity.
- Rachunek ręczny: 
oprocentowanie miesięczne = 7,91 / 100 / 12 = 0,00659166667
pierwsza rata = 172000 / 240 + 172000 · 0,00659166667 = 1850,43
suma odsetek = 172000 · 0,00659166667 · (240 + 1) / 2 = 136618,88
prowizja = 172000 · 1 / 100 = 1720,00
koszt całkowity = 136618,88 + 1720,00 = 138338,88
- Wynik programu: OF777;K468104;1850.43;136618.88;1720.00;138338.88;0
- Zgodne: tak

## OF1041
- W pliku: OF1041;K522016;Bank Beta;337000;9.38;300;R;4.25
- Co zrobił program i dlaczego: program zamienił 9.38 na liczbę dziesiętną, zaakceptował liczbę rat 300 (bo mniej niż 360) oraz typ R. Potem policzył ratę, odsetki, prowizję i koszt całkowity.
- Rachunek ręczny: 
miesięczne oprocentowanie = 9,38 / 100 / 12 = 0,00781667
rata = 337000 · 0,00781667 / (1 − 1,00781667^(−300)) = 2916,30
suma odsetek = 300 · 2916,30 − 337000 = 537890,00
prowizja = 337000 · 4,25 / 100 = 14322,50
koszt całkowity = 537890,00 + 14322,50 = 552212,50
- Wynik programu: OF1041;K522016;2916.30;537890.00;14322.50;552212.50;0
- Zgodne: tak

## OF1024
- W pliku: OF1024;K521515;Bank Sigma;97000;8.86;12;R;3
- Co zrobił program i dlaczego: program zamienił 8.86 na liczbę dziesiętną, zaakceptował liczbę rat 12 (bo mniej niż 360) oraz typ R. Potem policzył ratę, odsetki, prowizję i koszt całkowity.
- Rachunek ręczny: 
oprocentowanie miesięczne = 8,86 / 100 / 12 = 0,00738333
rata = 97000 · 0,00738333 / (1 − 1,00738333^(−12)) = 8476,50
suma odsetek = 12 · 8476,50 − 97000 = 4718,00
prowizja = 97000 · 3 / 100 = 2910,00
koszt całkowity = 4718,00 + 2910,00 = 7628,00
- Wynik programu: OF1024;K521515;8476.50;4718.00;2910.00;7628.00;0
- Zgodne: tak
