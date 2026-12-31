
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

        Map<String, String[]> najdrozsze = new HashMap<>();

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

            double kosztNajtanszych = 0;

            for (String [] oferta : najtansze.values()) {
                String koszta = oferta[5].replace(",",".");
                double tanieKoszta = Double.parseDouble(koszta);

                kosztNajtanszych += tanieKoszta;
            }

            kosztNajtanszych = Csv.grosze(kosztNajtanszych);

            String kosztNajtanszychTekst = Csv.kwota(kosztNajtanszych);

            
            int malejace = 0;

            for (String [] oferta : najtansze.values()) {
                String typRaty = oferta[6];

                if (typRaty.equals("M")) {
                    malejace++;
                }
            } 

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

            double najwiekszaRoznica = 0;

            for (String klient : najtansze.keySet()) {
                String [] taniaOferta = najtansze.get(klient);
                String [] drogaOferta = najdrozsze.get(klient);
                
                String taniKosztTekst = taniaOferta[5].replace(",", ".");
                double taniKoszt = Double.parseDouble(taniKosztTekst);

                String drogiKosztTekst = drogaOferta[5].replace(",", ".");
                double drogiKoszt = Double.parseDouble(drogiKosztTekst);

                double roznica = drogiKoszt - taniKoszt;

                if(roznica > najwiekszaRoznica) {
                    najwiekszaRoznica = roznica;
                }

            }

            najwiekszaRoznica = Csv.grosze(najwiekszaRoznica);
            String najwiekszaRoznicaTekst = Csv.kwota(najwiekszaRoznica);

            
            

        System.out.println("Unikalne oferty: " + unikalne);

        Csv.zapisz(wyniki + "/wynik.csv", "id_oferty;klient;rata_pierwsza;suma_odsetek;prowizja;koszt_calkowity;najtansza", wynik);
        Csv.zapisz(wyniki + "/odrzucone.csv", "id;powod", odrzucone);

        List<String> podsumowanie = new ArrayList<>();
        podsumowanie.add("liczba_ofert=" + wynik.size());   // TODO: oferty w wyniku
        podsumowanie.add("oferty_odrzucone=" + odrzucone.size());   // TODO: oferty odrzucone
        podsumowanie.add("liczba_klientow=" + najtansze.size());   // TODO: klienci z co najmniej jedną ofertą
        podsumowanie.add("koszt_najtanszych=" + kosztNajtanszychTekst);   // TODO: suma kosztów całkowitych ofert najtańszych [zł]
        podsumowanie.add("najtansze_malejace=" + malejace);   // TODO: ile najtańszych ofert ma raty malejące
        podsumowanie.add("najwieksza_roznica=" + najwiekszaRoznicaTekst);   // TODO: największa różnica koszt najdroższej − najtańszej oferty jednego klienta [zł]
        Csv.zapisz(wyniki + "/podsumowanie.txt", "# podsumowanie", podsumowanie);
    }
}
