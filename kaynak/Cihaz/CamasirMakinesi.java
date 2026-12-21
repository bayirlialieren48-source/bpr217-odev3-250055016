package cihaz;

import hata.GecersizDegerException;

public class CamasirMakinesi extends Cihaz implements Zamanlanabilir {
    private int kalanDakika = 0;

    public CamasirMakinesi(String seriNo, String ad, String oda, int gucTuketimi) {
        super(seriNo, ad, oda, gucTuketimi);
    }

    @Override
    public void zamanlayiciKur(int dakika) throws GecersizDegerException {
        if (dakika <= 0 || dakika > 240) {
            throw new GecersizDegerException("Zamanlayıcı 1-240 dakika arasında olmalıdır.");
        }
        this.kalanDakika = dakika;
    }

    @Override
    public int getKalanDakika() {
        return kalanDakika;
    }

    @Override
    public String cihazTuru() {
        return "Çamaşır Makinesi";
    }
}
