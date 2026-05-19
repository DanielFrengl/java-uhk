package cz.uhk.fim.pro1.model;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Rozvrh {
    private final int N_DAYS = 7;
    private final int N_SLOTS = 16;
    static List<LocalTime> casy;
    static final int DELKA_LEKCE = 50;

    List<RozvrhovaAkce>[] data;

    @SuppressWarnings("unchecked")
    public Rozvrh() {
        data = new List[N_DAYS];
        for (int i = 0; i < N_DAYS; i++) {
            data[i] = new ArrayList<>();
        }
    }

    public boolean pridejAkci(RozvrhovaAkce akce) {
        int den = akce.den.ordinal();
        int index = 0;
        while (index < data[den].size() && data[den].get(index).casDo.isBefore(akce.casOd))
             index++;
        if (index == data[den].size() || akce.casDo.isBefore(data[den].get(index).casOd))
        {
            data[den].add(index,akce);
            return true;
        }
        else
        {
            System.err.println("Vkladana akce " + akce + " koliduje s akci " + data[den].get(index));
            return false;
        }
    }

    public List<RozvrhovaAkce> akceVDni(Den den) {
        return data[den.ordinal()];
    }
}
