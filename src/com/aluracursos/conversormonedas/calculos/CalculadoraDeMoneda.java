package com.aluracursos.conversormonedas.calculos;
import com.aluracursos.conversormonedas.consultas.ConsultaMoneda;
import com.aluracursos.conversormonedas.modelo.Moneda;

public class CalculadoraDeMoneda {

    ConsultaMoneda usd = new ConsultaMoneda();
    Moneda monedaPais = usd.buscaMoneda();

    public double conversorDeUSDa(double cantidad, String moneda) {
        return cantidad * monedaPais.conversion_rates().get(moneda);
    }

    public double conversorAUSD(double cantidad, String moneda) {
        return cantidad / monedaPais.conversion_rates().get(moneda);
    }
}
