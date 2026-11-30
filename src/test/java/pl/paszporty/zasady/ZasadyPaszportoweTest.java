package pl.paszporty.zasady;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.time.Period;
import org.junit.jupiter.api.Test;

class ZasadyPaszportoweTest {

    private final ZasadyPaszportowe zasady = new ZasadyPaszportowe();

    @Test
    void paszportDoroslegoWaznyDziesiecLat() {
        assertEquals(Period.ofYears(10), zasady.waznosc(35));
    }

    @Test
    void paszportDzieckaWaznyPiecLat() {
        assertEquals(Period.ofYears(5), zasady.waznosc(8));
    }

    @Test
    void dwunastolatekDostajePaszportDziecka() {
        // zasady-paszportowe.md: paszport na 5 lat do ukończenia 13 lat
        assertEquals(Period.ofYears(5), zasady.waznosc(12));
    }

    @Test
    void paszportTymczasowyWaznyDwanascieMiesiecy() {
        assertEquals(Period.ofMonths(12), zasady.waznoscTymczasowego());
    }

    @Test
    void paszportWydanyWTrzydziesciDni() {
        assertEquals(LocalDate.of(2026, 12, 3), zasady.terminWydania(LocalDate.of(2026, 11, 3)));
    }
}
