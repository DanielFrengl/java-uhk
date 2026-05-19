package cz.uhk.fim.pro1.model;

import java.util.ArrayList;
import java.util.List;
import static cz.uhk.fim.pro1.stringOperations.stringOperations.removeDiacritics;

public class Student extends Osoba {

    String obor;
    int rok;

    List<Predmet> zapsanePredmety;
    Rozvrh rozvrh;

    //vysledky studia

    public Student(String jmeno, String prijmeni, Pohlavi pohlavi, String email, Fakulta.Obor obor, Fakulta.FormaStudia formaStudia) {
        super(jmeno, prijmeni, pohlavi, email);
        this.username = generateUsername(this);

        Rozvrh rozvrh = new Rozvrh();
        zapsanePredmety = new ArrayList<>();
    }

    public Student (String jmeno, String prijmeni, Pohlavi pohlavi) {
        super(jmeno,prijmeni,pohlavi);
        this.username = generateUsername(this);
        Rozvrh rozvrh = new Rozvrh();
        zapsanePredmety = new ArrayList<>();
    }

    public String getUsername() {
        return username;
    }

    // Daniel Frengl

    //frengda1
    //0123401



    private String generateUsername(Student student) {
        String username = student.prijmeni.substring(0,5) + student.jmeno.substring(0,2) + 1;
        username = username.toLowerCase();
        removeDiacritics(username);
        return username;
    }




}
