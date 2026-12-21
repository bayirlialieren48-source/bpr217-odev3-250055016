package cihaz;

import hata.AsiriYukException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EvYoneticisi {
    public static final int AZAMI_TOPLAM_GUC = 3500;
    private final List<Cihaz> cihazlar = new ArrayList<>();

    public void cihazEkle(Cihaz cihaz) {
        if (cihazlar.contains(cihaz)) {
            throw new IllegalArgumentException("Bu seri numarası zaten kayıtlı: " + cihaz.getSeriNo());
        }
        cihazlar.add(cihaz);
    }

    public void cihazAc(String seriNo) {
        Cihaz hedef = cihazBul(seriNo);
        if (hedef == null) {
            throw new IllegalArgumentException("Cihaz bulunamadı: " + seriNo);
        }
        int yeniToplam = acikCihazlarinToplamGucu() + (hedef.isAcik() ? 0 : hedef.getGucTuketimi());
        if (yeniToplam > AZAMI_TOPLAM_GUC) {
            throw new AsiriYukException("Azami güç sınırı (" + AZAMI_TOPLAM_GUC + "W) aşılacak.");
        }
        hedef.ac();
    }

    public int acikCihazlarinToplamGucu() {
        int toplam = 0;
        for (Cihaz c : cihazlar) {
            if (c.isAcik()) {
                toplam += c.getGucTuketimi();
            }
        }
        return toplam;
    }

    public void gucuneGoreSiraliYazdir() {
        List<Cihaz> kopya = new ArrayList<>(cihazlar);
        Collections.sort(kopya);
        System.out.println("--- Gücüne Göre Sıralı Cihazlar ---");
        for (Cihaz c : kopya) {
            System.out.println(c);
        }
    }

    public void sicaklikAyarlanabilenleriYazdir() {
        System.out.println("--- Sıcaklık Ayarlanabilir Cihazlar ---");
        for (Cihaz c : cihazlar) {
            if (c instanceof SicaklikAyarlanabilir sa) {
                System.out.println(c.getAd() + " -> " + sa.sicaklikBilgisi());
            }
        }
    }

    private Cihaz cihazBul(String seriNo) {
        for (Cihaz c : cihazlar) {
            if (c.getSeriNo().equals(seriNo)) {
                return c;
            }
        }
        return null;
    }
}
