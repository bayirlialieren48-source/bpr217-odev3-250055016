package cihaz;

import hata.CihazKapaliException;
import hata.GecersizDegerException;

public class Klima extends Cihaz implements SicaklikAyarlanabilir {
    private int sicaklik = 24;

    public Klima(String seriNo, String ad, String oda, int gucTuketimi) {
        super(seriNo, ad, oda, gucTuketimi);
    }

    @Override
    public void sicaklikAyarla(int hedefSicaklik) throws CihazKapaliException, GecersizDegerException {
        if (!isAcik()) {
            throw new CihazKapaliException(getAd() + " kapalıyken sıcaklık ayarlanamaz.");
        }
        if (hedefSicaklik < 16 || hedefSicaklik > 30) {
            throw new GecersizDegerException("Klima sıcaklığı 16-30°C arasında olmalıdır.");
        }
        this.sicaklik = hedefSicaklik;
    }

    @Override
    public int getSicaklik() {
        return sicaklik;
    }

    @Override
    public String cihazTuru() {
        return "Klima";
    }
}
