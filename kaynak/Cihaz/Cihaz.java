package cihaz;

import hata.GecersizDegerException;

public abstract class Cihaz implements Comparable<Cihaz> {
    private static int uretilenCihazSayisi = 0;

    private final String seriNo;
    private String ad;
    private String oda;
    private int gucTuketimi;
    private boolean acik;

    public Cihaz(String seriNo, String ad, String oda, int gucTuketimi) {
        if (seriNo == null || seriNo.isBlank()) {
            throw new IllegalArgumentException("Seri numarası boş olamaz.");
        }
        this.seriNo = seriNo;
        this.ad = ad;
        this.oda = oda;
        this.gucTuketimi = Math.max(0, gucTuketimi);
        this.acik = false;
        uretilenCihazSayisi++;
    }

    public static int getUretilenCihazSayisi() {
        return uretilenCihazSayisi;
    }

    public String getSeriNo() {
        return seriNo;
    }

    public String getAd() {
        return ad;
    }

    public String getOda() {
        return oda;
    }

    public int getGucTuketimi() {
        return gucTuketimi;
    }

    protected void setGucTuketimi(int gucTuketimi) throws GecersizDegerException {
        if (gucTuketimi < 0) {
            throw new GecersizDegerException("Güç tüketimi negatif olamaz.");
        }
        this.gucTuketimi = gucTuketimi;
    }

    public boolean isAcik() {
        return acik;
    }

    public void ac() {
        this.acik = true;
    }

    public void kapat() {
        this.acik = false;
    }

    public abstract String cihazTuru();

    @Override
    public int compareTo(Cihaz diger) {
        return Integer.compare(this.gucTuketimi, diger.gucTuketimi);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cihaz diger)) return false;
        return seriNo.equals(diger.seriNo);
    }

    @Override
    public int hashCode() {
        return seriNo.hashCode();
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s) - %dW - %s",
                seriNo, ad, oda, gucTuketimi, acik ? "AÇIK" : "KAPALI");
    }
}
