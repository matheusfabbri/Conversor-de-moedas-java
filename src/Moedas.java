import java.util.Map;

public class Moedas {
    private Map<String, Double> conversion_rates;

    public Map<String, Double> getConversion_rates() {
        return conversion_rates;
    }

    public void setConversion_rates(Map<String, Double> conversion_rates) {
        this.conversion_rates = conversion_rates;
    }

    public double getTaxa(String moedaAlvo) {
        return conversion_rates.get(moedaAlvo);
    }
}
