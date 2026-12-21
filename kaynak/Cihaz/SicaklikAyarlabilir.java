package cihaz;

import hata.CihazKapaliException;
import hata.GecersizDegerException;

public interface SicaklikAyarlanabilir {
    void sicaklikAyarla(int hedefSicaklik) throws CihazKapaliException, GecersizDegerException;
    int getSicaklik();

    default String sicaklikBilgisi() {
        return "Hedef sıcaklık: " + getSicaklik() + "°C";
    }
}
