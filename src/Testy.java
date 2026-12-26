/**
 * Testy reguł z pliku Reguly.java. Każdy test: opis, wynik policzony RĘCZNIE (rachunek w TESTY.md) i wywołanie metody.
 * Uruchomienie: java -cp out Testy. Program kończy się kodem 1, jeśli którykolwiek test nie przejdzie.
 * Wymaganie: co najmniej 12 testów; testy granic progów, przypadków brzegowych i reguł odrzucenia.
 */
public class Testy {

    static int liczba = 0;
    static int bledy = 0;

    public static void main(String[] args) {
        // ===== TWOJE TESTY (przykład formatu; zastąp własnymi) =====
        // sprawdz("rabat: dokladnie 100 szt.", 5.0, Reguly.rabatProc(100));
        sprawdz("malejaca: 12000 zl, 12%, 12 rat", 1120.00,
        Reguly.pierwszaRataMalejaca(12000, 12, 12));

        sprawdz("odsetki malejace: 12000 zl, 12%, 12 rat", 780.00,
        Reguly.sumaOdsetekMalejace(12000, 12, 12));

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
