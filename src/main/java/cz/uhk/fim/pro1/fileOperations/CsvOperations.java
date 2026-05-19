package cz.uhk.fim.pro1.fileOperations;

import cz.uhk.fim.pro1.model.Predmet;
import cz.uhk.fim.pro1.model.Student;
import cz.uhk.fim.pro1.model.Ucebna;
import cz.uhk.fim.pro1.model.Ucitel;

import java.io.*;
import java.util.HashMap;

public class CsvOperations {
    private static String[] items(String line, String sep) {
//        return line.trim().replaceAll("\"","").split(";");
        return line.trim().replaceFirst("\"", "").replaceAll("(\")(?=$)", "").split("\""+sep+"\"");
    }

    public static void loadPredmetyMap(String file, HashMap<String, Predmet> predmety) {
//        List<String> fields = new ArrayList<>();
//        List<Predmet.Indexy> lst = Arrays.asList(Predmet.Indexy.values());
//        lst.forEach(index -> fields.add(index.toString()));

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(file))) {
            String line = bufferedReader.readLine();
            String [] keys = items(line, ";");

            while ((line = bufferedReader.readLine()) != null) {
                String[] values = items(line, ";");
                assert (values.length == keys.length);

                HashMap<String, String> mapa = new HashMap<>();
                for (int j = 0; j < values.length; j++)
                    mapa.put(keys[j], values[j]);

                Predmet predmet = new Predmet(mapa);
                predmety.put(predmet.getZkratka(), predmet);
            }
        }
        catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void loadUciteleMap(String file, HashMap<Integer, Ucitel> ucitele) {
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(file))) {
            String line = bufferedReader.readLine();
            String [] keys = items(line, ";");

            while ((line = bufferedReader.readLine()) != null) {
                String [] values = items(line, ";");
                assert (values.length == keys.length);

                HashMap<String, String> mapa = new HashMap<>();
                for (int j = 0; j < values.length; j++)
                    mapa.put(keys[j], values[j]);

                Ucitel ucitel = Ucitel.fromHashMap(mapa);
                ucitele.put(ucitel.getId(), ucitel);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void loadUcebnyMap(String file, HashMap<String, Ucebna> ucebny) {
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(file))) {
            String line = bufferedReader.readLine();
            String [] keys = items(line, ";");

            while ((line = bufferedReader.readLine()) != null) {
                String[] values = items(line, ";");
                assert (values.length == keys.length);

                HashMap<String, String> mapa = new HashMap<>();
                for (int j = 0; j < values.length; j++)
                    mapa.put(keys[j], values[j]);

                Ucebna ucebna = Ucebna.vytvor(mapa);
                ucebny.put(ucebna.getZkratka(), ucebna);
            }
        }
        catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    // jednoduchy format bez uvozovek, oddelovac ;
    // username;jmeno;prijmeni;email;pohlavi;obor;formaStudia;predmety(carkou)
    public static void saveStudenti(String file, HashMap<String, Student> studenti) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            pw.println("username;jmeno;prijmeni;email;pohlavi;obor;formaStudia;zapsanePredmety");
            for (Student s : studenti.values()) {
                pw.println(s.toCsvLine());
            }
        } catch (IOException e) {
            System.out.println("Chyba pri ukladani studentu: " + e.getMessage());
        }
    }

    public static void loadStudenti(String file, HashMap<String, Student> studenti, HashMap<String, Predmet> predmety) {
        File f = new File(file);
        if (!f.exists()) {
            System.out.println("Soubor " + file + " neexistuje, neni co nacist.");
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line = br.readLine(); // prvni radek - hlavicka
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                Student s = Student.fromCsvLine(line, predmety);
                if (s != null) {
                    studenti.put(s.getUsername(), s);
                }
            }
        } catch (IOException e) {
            System.out.println("Chyba pri nacitani studentu: " + e.getMessage());
        }
    }

}
