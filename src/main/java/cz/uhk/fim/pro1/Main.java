package cz.uhk.fim.pro1;

import cz.uhk.fim.pro1.model.Fakulta;
import cz.uhk.fim.pro1.model.Osoba;
import cz.uhk.fim.pro1.model.Student;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Vitejte na FIM!");

//        List<String> list = new ArrayList<>();
//        Arrays.asList(Semestr.values()).forEach((s) -> { list.add(s.toString()); });

        Fakulta f = new Fakulta("Fakulta informatiky a managementu", "FIM");
        f.load();
        f.pridejStudenty();
        System.out.println(f);
    }
}
