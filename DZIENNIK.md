# Dziennik pracy

Po każdej sesji pracy dopisz wpis (3–6 zdań): co zrobiłeś, co odkryłeś, jaki problem napotkałeś, co dalej.
Nagłówek wpisu to data w formacie RRRR-MM-DD. Wymagane: wpisy z co najmniej 6 różnych dni.


## 2026-12-24 
- Zrobiłem: wypełniłam Plan. Zdecydowałam, że będę wykonywać projekt lokalnie na komputerze
- Odkryłem: karta tematu nie rozstrzyga, co zrobić, gdy dwie oferty tego samego klienta mają ten sam najniższy koszt. Przy oprocentowaniu 0% i małej liczbie rat zaokrąglenie raty wpływa na sumę odsetek. Prowizji nie ma wśród metod z Reguly.java, więc policzę ją w Projekt.java.
- Problem / pytanie: Nie mam jeszcze pewności, jak należy postąpić w przypadku dwóch ofert o takim samym najniższym koszcie. Pliku oferty.csv jeszcze nie oglądałam, więc podejrzenia wobec danych z planu nie są sprawdzone.
- Następny krok: Sprawdzę dane i zapiszę, jakie problemy się pojawiają (zapis liczb, typ rat, powtórzenia, wiersze testowe, puste pola).


## 2026-12-25
- Zrobiłem: sprawdziłam dane. Przygotowałam plan jak program miałby sobie z tym poradzić.
- Odkryłem: Przed rozpoczęciem analizy zidentyfikowałam w zbiorze danych kilka problemów, które wymagają poprawy. Najważniejszym z nich jest niespójny zapis liczb w kolumnach z oprocentowaniem i prowizją. Znalazłam również duplikaty całych wierszy. Spore rozbieżności występują też w kolumnie liczba_rat, gdzie obok wartości liczbowych pojawiają się zapisy tekstowe. Niektóre wiersze zostaną odrzucone z powodu kwoty równej 0.
- Problem / pytanie: nie wiem jeszcze, jak w Javie zamienić tekst z przecinkiem na liczbę.
- Następny krok: Przechodzę do pisania kodu. Zacznę od przygotowania struktury projektu i implementacji metod obliczeniowych w pliku Reguly.java. Następnie będę stopniowo dodawać kolejne elementy programu i sprawdzać ich poprawność za pomocą testów.


## 2026-12-26
- Zrobiłem: Zapisałam w pliku Reguly.java cztery metody obliczeniowe opisane w pliku TEMAT.md: rataRowna(), sumaOdsetekRowne(), pierwszaRataMalejaca() oraz sumaOdsetekMalejace(). W sumaOdsetekRowne() wspomagałam się AI (wpis w REJESTR_AI). Dokonałam obliczeń na kartce dla 11 przykładów (dla jednego obliczenia wykonałam w excel), aby ustalić oczekiwane wyniki. Następnie wykorzystałam je do przygotowania przypadków testowych, które pozwoliły sprawdzić poprawność metod (java -cp out Testy). Terminal wykazał Testow: 12, bledow: 0.
- Odkryłem: Podczas pracy nad metodami zauważyłam, jak ważne jest prawidłowe zapisywanie wzorów matematycznych w Javie. Przekonałam się, że brak odpowiednich nawiasów w mianowniku może całkowicie zmienić wynik obliczeń. Podczas sprawdzania testów zauważyłam również, że dwa oczekiwane wyniki były niepoprawne. Po ponownym sprawdzeniu obliczeń ręcznych poprawiłam je w TESTY.md. auważyłam, że przy oprocentowaniu 0% suma odsetek może wynieść -0,01 zł ze względu na wcześniejsze zaokrąglenie raty.
- Problem / pytanie: nie wiem jeszcze, jak w Javie zamienić tekst „9,54” na liczbę i „10 lat” na 120 rat.
- Następny krok: Przejdę do kolejnego etapu projektu, czyli przygotowania głównej części programu w pliku Projekt.java, odpowiedzialnej za wczytywanie i przetwarzanie danych z pliku CSV.


## 2026-12-27
- Zrobiłem: Zajęłam się przygotowaniem danych do dalszych obliczeń. Dodałam zamianę przecinków na kropki w kolumnach zawierających kwotę, oprocentowanie i prowizję, a następnie konwersję tych wartości na typ double. Zajęłam się również kolumną z liczbą rat, w której część wartości była zapisana w latach, np. „15 lat”, a część bezpośrednio w miesiącach, np. „180”. Dodałam przeliczanie lat na miesiące i zapis wyniku jako liczby całkowitej. Sprawdziłam poprawność odczytywanych wartości za pomocą tymczasowych wydruków w konsoli.
- Odkryłem: Zapoznałam się z nowymi metodami w JAVA np. trim() oraz jak wykorzystywać zbiór do przechowywania unikalnych wartości. Dowiedziałam się, jak zamieniać tekst zawierający liczby na wartości liczbowe oraz jak rozpoznawać zapisy określające okres w latach.
- Problem / pytanie: Nie wiem jeszcze, jak poprawnie zapisać w kodzie reguły odrzucania ofert.
- Następny krok: Zaimplementuję reguły odrzucania ofert. Następnie przejdę do wykonywania obliczeń dla poprawnych ofert.


## 2026-12-28
- Zrobiłem: dopisałam w Projekt.java reguły odrzucenia w kolejności z karty (kwota, raty, oprocentowanie, typ). Po uruchomieniu program odrzucił 4 oferty (3 z powodem typ i 1 z powodem kwota), a 101 przeszło dalej. Dopisałam wybór metod z Reguly.java zależnie od typu (R albo M) oraz obliczenie prowizji i kosztu całkowitego. Wyniki dla trzech ofert (OF675, OF733, OF779) policzyłam na kartce i porównałam z programem i zgadzały się. Zapisałam wszystkie 101 obliczonych ofert na liście. 
- Odkryłem: oferta z kwotą 0 ma też zapis „10 lat" w liczbie rat, ale dostała powód kwota, bo kwotę sprawdzam jako pierwszą. 
- Problem / pytanie: pierwsza wersja tekstów odrzuceń miała dodatkowe słowa i nie miała średnika między id a powodem, więc odrzucone.csv miałoby jedną kolumnę zamiast dwóch. Zauważyłam to po sprawdzeniu, jak ma wyglądać plik.
- Następny krok: zbuduję kod znajdujący najtańszą ofertę, następnie przejdę do zapisu wyników


## 2026-12-29
- Zrobiłem: zbudowałam mapę najtańszych ofert (klucz to klient, wartość to jego najtańsza oferta). Najpierw musiałam zrozumieć, jak działa mapa. Pętla budująca mapę przechodzi po liście wyliczone i zostawia ofertę z niższym kosztem. Po uruchomieniu program wypisał 25 klientów, co zgadza się z moim oglądaniem danych (101 poprawnych ofert od 25 klientów).
- Odkryłem: mapa pozwala znaleźć najniższy koszt dla każdego klienta w jednej pętli, bez przeszukiwania całej listy dla każdej oferty. Pętla z mapą ma stać po zamknięciu głównej pętli, a nie w jej środku, bo dopiero wtedy mam wszystkie oferty.
- Problem / pytanie: Przy pisaniu miałam problem z typami dwóch zmiennych, kod się nie skompilował. Musiałam przekonwertować zmienne. Następnie umieściłam pętle w pętli i program wskazywał błąd. Dopiero po umieszczeniu drugiej pętli (for (String[] oferta : wyliczone)) poniżej pierwszej (for (String[] w : oferty)), kod zadziałał.
- Następny krok: zapiszę oznaczenie dla najtansza (1 dla oferty z mapy, 0 dla pozostałych), wypełnię listę wynik i sprawdzę, że w wynik.csv jest 101 wierszy, w tym 25 z jedynką. Potem podsumowanie.txt i zapis plików.


## 2026-12-30
- Zrobiłem: zapisałam oznaczenie dla najtansza (1 dla oferty z mapy, 0 dla pozostałych), wypełniłam listę wynik. Sprawdziłam i w wynik.csv znajdowało się 101 wierszy, w tym 25 z oznaczeniem 1 (tyle ile jest klientów). Przystąpiłam do podsumowania. Obliczyłam sumę kosztów całkowitych najtańszych ofert i ile najtańszych ofert ma raty malejące. Stworzyłam drugą mapę dla najdroższych ofert.
- Odkryłem: Jak obliczyć sumę kosztów całkowitych najtańszych ofert.
- Problem / pytanie: nie wiem jeszcze jak obliczyć różnice kosztu najdroższej − najtańszej oferty jednego klienta.
- Następny krok: uzupełnić podsumowanie i rozpisać RACHUNEK.md


## 2026-12-31
- Zrobiłem: Przeszłam do podsumowania. Napisałam kod dla największej różnicy kosztu najdroższej − najtańszej oferty jednego klienta. Uzupełniłam podsumowanie. Na koniec wypełniłam plik RACHUNEK.md. Porównałam wyniki obliczeń ręcznych z wynikami programu dla probka_reczna.csv
- Odkryłem: jak poprawnie obliczyć największą różnicę dla ofert.
- Problem / pytanie: na początku źle określiłam typ zmiennej najwiekszaRoznica, zamaist double nadałam jej typ int
- Następny krok: sprawdzenie czy wszystkie pliki zostały dodane na github 