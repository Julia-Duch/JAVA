import java.io.File;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.tools.JavaCompiler;
import javax.tools.ToolProvider;

/**
 * Sprawdzenie repozytorium projektu zaliczeniowego (Programowanie w Javie dla ekonomistów).
 * Uruchom w głównym katalogu repozytorium:  java SprawdzRepo.java
 * Skrypt NIE ocenia poprawności wyników. Sprawdza warunki dopuszczenia do obrony:
 * pliki, kompilację, sygnatury metod, testy, uruchomienie programu, historię pracy, dziennik i rejestr AI.
 */
public class SprawdzRepo {

    static final int MIN_COMMITOW = 12, MIN_DNI = 4, MIN_TESTOW = 12, MIN_DZIENNIK = 6, MIN_AI = 8, MIN_AI_ODRZ = 2;
    static int bledy = 0, ostrzezenia = 0;

    public static void main(String[] args) throws Exception {
        System.out.println("=== Sprawdzenie repozytorium ===");
        String[] wymagane = {"projekt.properties", "TEMAT.md", "PLAN.md", "DZIENNIK.md", "REJESTR_AI.md", "TESTY.md", "RACHUNEK.md",
                "src/Projekt.java", "src/Reguly.java", "src/Testy.java", "src/Csv.java"};
        for (String p : wymagane) {
            wynik(Files.exists(Path.of(p)), "plik " + p);
        }
        if (!Files.isDirectory(Path.of("dane"))) {
            wynik(false, "katalog dane/ z Twoja paczka");
        }
        Properties pr = new Properties();
        if (Files.exists(Path.of("projekt.properties"))) {
            pr.load(Files.newBufferedReader(Path.of("projekt.properties"), StandardCharsets.UTF_8));
            System.out.println("Indeks " + pr.getProperty("indeks") + ", temat " + pr.getProperty("temat"));
        }
        boolean skompilowane = kompiluj();
        if (skompilowane) {
            sygnatury(pr.getProperty("metody", ""));
            testy();
            program(pr);
        }
        git();
        dziennik();
        rejestrAi();
        dokumenty(pr);
        System.out.println();
        System.out.println(bledy == 0 ? "WYNIK: warunki formalne spelnione" + (ostrzezenia > 0 ? " (ostrzezenia: " + ostrzezenia + ")" : "")
                : "WYNIK: bledy: " + bledy + ". Repozytorium nie spelnia warunkow dopuszczenia.");
        System.exit(bledy == 0 ? 0 : 1);
    }

    static void wynik(boolean ok, String opis) {
        System.out.println((ok ? "[OK]    " : "[BLAD]  ") + opis);
        if (!ok) {
            bledy++;
        }
    }

    static void uwaga(String opis) {
        System.out.println("[UWAGA] " + opis);
        ostrzezenia++;
    }

    static boolean kompiluj() throws Exception {
        JavaCompiler c = ToolProvider.getSystemJavaCompiler();
        File[] pliki = new File("src").listFiles((d, n) -> n.endsWith(".java"));
        if (c == null || pliki == null) {
            wynik(false, "kompilacja (brak kompilatora albo katalogu src)");
            return false;
        }
        Files.createDirectories(Path.of("out"));
        List<String> a = new ArrayList<>(List.of("-encoding", "UTF-8", "-nowarn", "-d", "out"));
        for (File f : pliki) {
            a.add(f.getPath());
        }
        int r = c.run(null, null, null, a.toArray(new String[0]));
        wynik(r == 0, "kompilacja src/*.java");
        return r == 0;
    }

    static Class<?> typ(String t) throws ClassNotFoundException {
        switch (t) {
            case "int": return int.class;
            case "double": return double.class;
            case "boolean": return boolean.class;
            case "long": return long.class;
            case "String": return String.class;
            case "int[]": return int[].class;
            case "double[]": return double[].class;
            default: return Class.forName(t);
        }
    }

    static void sygnatury(String metody) throws Exception {
        if (metody.isBlank()) {
            uwaga("brak listy metod w projekt.properties: nie sprawdzam sygnatur");
            return;
        }
        try (URLClassLoader cl = new URLClassLoader(new URL[]{new File("out").toURI().toURL()})) {
            Class<?> r = Class.forName("Reguly", false, cl);
            Set<String> wymagane = new HashSet<>();
            Pattern p = Pattern.compile("static\\s+(\\S+)\\s+(\\w+)\\((.*)\\)");
            for (String s : metody.split(";")) {
                Matcher m = p.matcher(s.trim());
                if (!m.matches()) {
                    continue;
                }
                List<Class<?>> par = new ArrayList<>();
                for (String x : m.group(3).split(",")) {
                    if (!x.isBlank()) {
                        par.add(typ(x.trim().split("\\s+")[0]));
                    }
                }
                wymagane.add(m.group(2));
                try {
                    Method met = r.getDeclaredMethod(m.group(2), par.toArray(new Class<?>[0]));
                    boolean ok = Modifier.isStatic(met.getModifiers()) && met.getReturnType().equals(typ(m.group(1)));
                    wynik(ok, "metoda " + s.trim());
                } catch (NoSuchMethodException e) {
                    wynik(false, "metoda " + s.trim() + " (brak albo inne typy parametrow)");
                }
            }
            for (Method met : r.getDeclaredMethods()) {
                if (!Modifier.isPrivate(met.getModifiers()) && !wymagane.contains(met.getName()) && !met.isSynthetic()) {
                    wynik(false, "Reguly." + met.getName() + ": dodatkowe metody w Reguly.java musza byc prywatne (private static)");
                }
            }
        }
    }

    static String uruchom(List<String> polecenie, int sekundy, int[] kod) throws Exception {
        ProcessBuilder pb = new ProcessBuilder(polecenie).redirectErrorStream(true);
        Process pr = pb.start();
        byte[] b = pr.getInputStream().readAllBytes();
        if (!pr.waitFor(sekundy, TimeUnit.SECONDS)) {
            pr.destroyForcibly();
            kod[0] = -1;
        } else {
            kod[0] = pr.exitValue();
        }
        return new String(b, StandardCharsets.UTF_8);
    }

    static String java() {
        return Path.of(System.getProperty("java.home"), "bin", "java").toString();
    }

    static void testy() throws Exception {
        int[] k = new int[1];
        String out = uruchom(List.of(java(), "-cp", "out", "Testy"), 60, k);
        int n = 0;
        for (String l : out.split("\\R")) {
            if (l.startsWith("OK ") || l.startsWith("BLAD")) {
                n++;
            }
        }
        wynik(k[0] == 0, "Testy: wszystkie przechodza (java -cp out Testy)");
        wynik(n >= MIN_TESTOW, "Testy: co najmniej " + MIN_TESTOW + " sprawdzen (jest " + n + ")");
    }

    static void program(Properties pr) throws Exception {
        int[] k = new int[1];
        String out = uruchom(List.of(java(), "-cp", "out", "Projekt", "dane", "wyniki"), 120, k);
        wynik(k[0] == 0, "Projekt uruchamia sie: java -cp out Projekt dane wyniki" + (k[0] == 0 ? "" : "\n        " + out.trim().replace("\n", "\n        ")));
        if (k[0] != 0) {
            return;
        }
        String w = pr.getProperty("wynik", "");
        Path pw = Path.of("wyniki", "wynik.csv"), po = Path.of("wyniki", "odrzucone.csv"), ps = Path.of("wyniki", "podsumowanie.txt");
        wynik(Files.exists(pw) && Files.readAllLines(pw).get(0).trim().equals(w), "wyniki/wynik.csv z naglowkiem " + w);
        wynik(Files.exists(po) && Files.readAllLines(po).get(0).trim().equals("id;powod"), "wyniki/odrzucone.csv z naglowkiem id;powod");
        if (Files.exists(ps)) {
            String t = Files.readString(ps);
            for (String klucz : pr.getProperty("podsumowanie", "").split(",")) {
                if (!klucz.isBlank()) {
                    wynik(t.contains(klucz.trim() + "="), "podsumowanie.txt zawiera " + klucz.trim());
                }
            }
        } else {
            wynik(false, "wyniki/podsumowanie.txt");
        }
    }

    static List<String[]> log() throws Exception {
        int[] k = new int[1];
        String out = uruchom(List.of("git", "log", "--reverse", "--format=%H|%ad", "--date=short"), 30, k);
        List<String[]> c = new ArrayList<>();
        if (k[0] != 0) {
            return c;
        }
        for (String l : out.split("\\R")) {
            if (l.contains("|")) {
                c.add(l.split("\\|"));
            }
        }
        return c;
    }

    static int pierwszy(List<String[]> c, String plik) throws Exception {
        for (int i = 0; i < c.size(); i++) {
            int[] k = new int[1];
            String out = uruchom(List.of("git", "show", "--name-only", "--format=", c.get(i)[0]), 30, k);
            for (String l : out.split("\\R")) {
                if (l.trim().equals(plik)) {
                    return i;
                }
            }
        }
        return -1;
    }

    static void git() throws Exception {
        List<String[]> c = log();
        if (c.isEmpty()) {
            wynik(false, "historia git (to nie jest repozytorium albo brak commitow)");
            return;
        }
        Set<String> dni = new HashSet<>();
        for (String[] x : c) {
            dni.add(x[1]);
        }
        wynik(c.size() >= MIN_COMMITOW, "commity: " + c.size() + " (wymagane >= " + MIN_COMMITOW + ")");
        wynik(dni.size() >= MIN_DNI, "dni z commitami: " + dni.size() + " (wymagane >= " + MIN_DNI + ")");
        int plan = pierwszy(c, "PLAN.md"), wyn = pierwszy(c, "wyniki/wynik.csv");
        wynik(plan >= 0 && (wyn < 0 || plan < wyn), "PLAN.md w historii przed pierwszym wyniki/wynik.csv");
        int[] k = new int[1];
        String ns = uruchom(List.of("git", "log", "--format=@%H", "--numstat", "--", "src"), 30, k);
        Map<String, Integer> dod = new HashMap<>();
        String h = "";
        int razem = 0;
        for (String l : ns.split("\\R")) {
            if (l.startsWith("@")) {
                h = l.substring(1);
            } else if (!l.isBlank()) {
                String[] p = l.split("\t");
                if (p[0].matches("\\d+")) {
                    dod.merge(h, Integer.parseInt(p[0]), Integer::sum);
                    razem += Integer.parseInt(p[0]);
                }
            }
        }
        int max = dod.values().stream().max(Integer::compare).orElse(0);
        if (razem > 0 && max > 0.6 * razem) {
            uwaga("jeden commit wnosi " + Math.round(100.0 * max / razem) + "% kodu w src/: na obronie trzeba pokazac, jak ten kod powstal");
        }
    }

    static void dziennik() throws Exception {
        if (!Files.exists(Path.of("DZIENNIK.md"))) {
            return;
        }
        Set<String> daty = new HashSet<>();
        Matcher m = Pattern.compile("(?m)^##\\s+(\\d{4}-\\d{2}-\\d{2})").matcher(Files.readString(Path.of("DZIENNIK.md")));
        while (m.find()) {
            daty.add(m.group(1));
        }
        wynik(daty.size() >= MIN_DZIENNIK, "dziennik: wpisy z " + daty.size() + " roznych dni (wymagane >= " + MIN_DZIENNIK + ")");
    }

    static void rejestrAi() throws Exception {
        if (!Files.exists(Path.of("REJESTR_AI.md"))) {
            return;
        }
        String t = Files.readString(Path.of("REJESTR_AI.md"));
        String[] wpisy = t.split("(?m)^##\\s+Wpis");
        int kompletne = 0, odrz = 0;
        String[] pola = {"Cel", "Prompt", "Odpowiedź AI", "Jak sprawdziłem", "Decyzja"};
        for (int i = 1; i < wpisy.length; i++) {
            if (wpisy[i].split("\\R", 2)[0].contains("przykład")) {
                continue;                                       // wpis-przykład z szablonu się nie liczy
            }
            boolean ok = true;
            String dec = "";
            for (String p : pola) {
                Matcher m = Pattern.compile("\\*\\*" + Pattern.quote(p) + "[^*]*\\*\\*:?\\s*(.*?)(?=\\n\\*\\*|\\z)", Pattern.DOTALL).matcher(wpisy[i]);
                String v = m.find() ? m.group(1).trim() : "";
                if (!p.equals("Decyzja") && v.length() < 10) {
                    ok = false;
                }
                if (p.equals("Decyzja")) {
                    dec = v.toLowerCase();
                }
            }
            boolean d = dec.contains("przyję") || dec.contains("zmien") || dec.contains("odrzuc");
            if (ok && d) {
                kompletne++;
                if (dec.contains("zmien") || dec.contains("odrzuc")) {
                    odrz++;
                }
            }
        }
        wynik(kompletne >= MIN_AI, "rejestr AI: kompletne wpisy " + kompletne + " (wymagane >= " + MIN_AI + ")");
        wynik(odrz >= MIN_AI_ODRZ, "rejestr AI: wpisy zmienione albo odrzucone " + odrz + " (wymagane >= " + MIN_AI_ODRZ + ")");
    }

    static void dokumenty(Properties pr) throws Exception {
        if (Files.exists(Path.of("TESTY.md"))) {
            long n = Files.readAllLines(Path.of("TESTY.md")).stream().filter(l -> l.trim().startsWith("|") && !l.contains("---") && !l.contains("(przykład)")).count() - 1;
            wynik(n >= MIN_TESTOW, "TESTY.md: tabela z rachunkiem recznym dla co najmniej " + MIN_TESTOW + " testow (jest " + Math.max(0, n) + ")");
        }
        if (Files.exists(Path.of("RACHUNEK.md"))) {
            String t = Files.readString(Path.of("RACHUNEK.md"));
            int brak = 0;
            for (String id : pr.getProperty("probka", "").split(",")) {
                if (!id.isBlank() && !t.contains(id.trim())) {
                    brak++;
                }
            }
            wynik(brak == 0, "RACHUNEK.md: wszystkie 6 identyfikatorow z dane/probka_reczna.csv" + (brak > 0 ? " (brakuje " + brak + ")" : ""));
        }
        if (Files.exists(Path.of("PLAN.md"))) {
            long hip = Files.readAllLines(Path.of("PLAN.md")).stream().filter(l -> l.trim().matches("^[-*]\\s+.{15,}")).count();
            wynik(hip >= 3, "PLAN.md: co najmniej 3 punkty listy (podejrzenia wobec danych, przypadki testowe)");
        }
    }
}
