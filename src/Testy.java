/**
 * Testy reguł z pliku Reguly.java. Każdy test: opis, wynik policzony RĘCZNIE (rachunek w TESTY.md) i wywołanie metody.
 * Uruchomienie: java -cp out Testy. Program kończy się kodem 1, jeśli którykolwiek test nie przejdzie.
 * Wymaganie: co najmniej 12 testów; testy granic progów, przypadków brzegowych i reguł odrzucenia.
 */
public class Testy {

    static int liczba = 0;
    static int bledy = 0;

    public static void main(String[] args) {
        sprawdz("malejaca: 12000 zl, 12%, 12 rat", 1120.00,
        Reguly.pierwszaRataMalejaca(12000, 12, 12));

        sprawdz("odsetki malejace: 12000 zl, 12%, 12 rat", 780.00,
        Reguly.sumaOdsetekMalejace(12000, 12, 12));
        
        sprawdz("rata rowna: 12000 zl, 12%, 12 rat", 1066.19,
        Reguly.rataRowna(12000, 12, 12));

        sprawdz("rata rowna: 0%, 12000 zl, 12 rat", 1000.00,
        Reguly.rataRowna(12000, 0, 12));

        sprawdz("rata rowna: 12000 zl, 12%, 1 rata", 12120.00,
        Reguly.rataRowna(12000, 12, 1));

        sprawdz("rata rowna: 300000 zl, 6%, 360 rat", 1798.65,
        Reguly.rataRowna(300000, 6, 360));

        sprawdz("odsetki rowne: 12000 zl, 12%, 12 rat", 794.28,
        Reguly.sumaOdsetekRowne(12000, 12, 12));

        sprawdz("odsetki rowne: 1000 zl, 0%, 3 raty", -0.01,
        Reguly.sumaOdsetekRowne(1000, 0, 3));

        sprawdz("malejaca: 12000 zl, 0%, 12 raty", 1000,
        Reguly.pierwszaRataMalejaca(12000, 0, 12));

        sprawdz("malejaca: 1000 zl, 7%, 7 raty", 148.69,
        Reguly.pierwszaRataMalejaca(1000, 7, 7));

        sprawdz("odsetki malejace: 12000 zl, 12%, 1 raty", 120,
        Reguly.sumaOdsetekMalejace(12000, 12, 1));

        sprawdz("odsetki malejaca: 1000 zl, 7%, 7 raty", 23.33,
        Reguly.sumaOdsetekMalejace(1000, 7, 7));

        podsumuj();
    }

    // ===== Narzędzia: nie trzeba zmieniać =====
    static void sprawdz(String opis, double oczekiwane, double wynik) {
        wypisz(opis, Math.abs(oczekiwane - wynik) < 0.000001, oczekiwane, wynik);
    }

    static void sprawdz(String opis, int oczekiwane, int wynik) {
        wypisz(opis, oczekiwane == wynik, oczekiwane, wynik);
    }

    static void sprawdz(String opis, boolean oczekiwane, boolean wynik) {
        wypisz(opis, oczekiwane == wynik, oczekiwane, wynik);
    }

    static void sprawdz(String opis, String oczekiwane, String wynik) {
        wypisz(opis, oczekiwane.equals(wynik), oczekiwane, wynik);
    }

    static void wypisz(String opis, boolean ok, Object oczekiwane, Object wynik) {
        liczba++;
        if (ok) {
            System.out.println("OK    " + opis);
        } else {
            bledy++;
            System.out.println("BLAD  " + opis + ": oczekiwane " + oczekiwane + ", jest " + wynik);
        }
    }

    static void podsumuj() {
        System.out.println("Testow: " + liczba + ", bledow: " + bledy);
        if (bledy > 0) {
            System.exit(1);
        }
    }
}
