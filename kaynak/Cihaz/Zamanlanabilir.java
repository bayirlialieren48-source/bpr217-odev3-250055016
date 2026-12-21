package cihaz;

import hata.GecersizDegerException;

public interface Zamanlanabilir {
    void zamanlayiciKur(int dakika) throws GecersizDegerException;
    int getKalanDakika();
}
