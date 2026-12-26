/**
 * Reguły biznesowe tematu T04. Sygnatury metod są ustalone w karcie tematu: NIE zmieniaj nazw,
 * typów parametrów ani typów wyników. Możesz dodać własne metody prywatne (private static ...).
 * Prowadzący uruchamia na tych metodach własne testy i podmienia ten plik na wersje z błędami,
 * żeby sprawdzić, czy Twoje testy (Testy.java) te błędy wykrywają.
 */
public class Reguly {

    static double rataRowna(double kwota, double oprRoczne, int n) {
        // TODO: rata równa, zaokrąglona do grosza
        double r = oprRoczne / 100.0 / 12.0;
        double rata;
        if (r == 0) {
            rata = kwota / n;
        } else {
            rata = kwota * r / (1 - Math.pow(1 + r, -n));
        }
        return Math.round(rata * 100.0) / 100.0;
    }

    static double sumaOdsetekRowne(double kwota, double oprRoczne, int n) {
        // TODO: n · rata − kwota, do grosza
        throw new UnsupportedOperationException("do napisania");
    }

    static double sumaOdsetekMalejace(double kwota, double oprRoczne, int n) {

        double r = oprRoczne / 100.0 / 12.0;
        double suma = kwota * r * (n + 1) / 2.0;
        return Math.round(suma * 100.0) / 100.0;

    }

    static double pierwszaRataMalejaca(double kwota, double oprRoczne, int n) {

        double r = oprRoczne / 100.0 / 12.0;
        double rata = kwota/ n + kwota * r;
        return Math.round(rata * 100.0) / 100.0;
    }
}
