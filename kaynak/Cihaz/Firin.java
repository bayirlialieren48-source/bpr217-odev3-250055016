package cihaz;

import hata.CihazKapaliException;
import hata.GecersizDegerException;

public class Firin extends Cihaz implements SicaklikAyarlanabilir, Zamanlanabilir {
    private int sicaklik = 180;
    private int kalanDakika = 0;

    public Firin(String seriNo, String ad, String oda, int gucTuketimi) {
        super(seriNo, ad, oda, gucTuketimi);
    }

    @Override
    public void sicaklikAyarla(int hedefSicaklik) throws CihazKapaliException, GecersizDegerException {
        if (!isAcik()) {
            throw new CihazKapaliException(getAd() + " kapalıyken sıcaklık ayarlanamaz.");
        }
        if (hedefSicaklik < 50 || hedefSicaklik > 275) {
            throw new GecersizDegerException("Fırın sıcaklığı 50-275°C arasında olmalıdır.");
        }
        this.sicaklik = hedefSicaklik;
    }

    @Override
    public int getSicaklik() {
        return sicaklik;
    }

    @Override
    public void zamanlayiciKur(int dakika) throws GecersizDegerException {
        if (dakika <= 0 || dakika > 300) {
            throw new GecersizDegerException("Fırın zamanlayıcısı 1-300 dakika arasında olmalıdır.");
        }
        this.kalanDakika = dakika;
    }

    @Override
    public int getKalanDakika() {
        return kalanDakika;
    }

    @Override
    public String cihazTuru() {
        return "Fırın";
    }
}
