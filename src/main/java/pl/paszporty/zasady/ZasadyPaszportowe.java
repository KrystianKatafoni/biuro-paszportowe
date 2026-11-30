package pl.paszporty.zasady;

import java.time.LocalDate;
import java.time.Period;

/**
 * Zasady wydawania paszportów.
 * Źródło zasad: specyfikacja/zasady-paszportowe.md.
 */
public class ZasadyPaszportowe {

    static final int GRANICA_WIEKU_DZIECKA = 12;
    static final Period WAZNOSC_TYMCZASOWEGO = Period.ofMonths(12);
    static final int DNI_NA_WYDANIE = 30;

    /** Okres ważności zwykłego paszportu dla wnioskodawcy w podanym wieku. */
    public Period waznosc(int wiek) {
        return wiek < GRANICA_WIEKU_DZIECKA ? Period.ofYears(5) : Period.ofYears(10);
    }

    /** Okres ważności paszportu tymczasowego. */
    public Period waznoscTymczasowego() {
        return WAZNOSC_TYMCZASOWEGO;
    }

    /** Data, do której urząd musi wydać paszport. */
    public LocalDate terminWydania(LocalDate dataZlozenia) {
        return dataZlozenia.plusDays(DNI_NA_WYDANIE);
    }
}
