package com.ezequiel.smartlifesuscripcionmensual;

// Importamos las herramientas de JUnit 5
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FacturaMensualTest {

    @Test
    public void testCalcularMontoHogarCobraFijoEIgnoraDispositivos() {
        // 1. Preparación (Arrange)
        Plan planHogar = new Hogar(10000); // Tarifa base de 10k
        Cliente cliente = new Cliente(planHogar);
        cliente.agregarDispositivos(5); // Le agregamos 5 dispositivos a propósito para ver que no los cobre
        FacturaMensual factura = new FacturaMensual(cliente);

        // 2. Ejecución (Act)
        double montoCalculado = factura.calcularMonto();

        // 3. Verificación (Assert)
        // Parámetros: (Valor Esperado, Valor Real, Mensaje de error opcional)
        assertEquals(10000, montoCalculado, "El hogar debe pagar solo la tarifa base, sin importar sus dispositivos");
    }

    @Test
    public void testCalcularMontoComercioSumaAdicionalPorCadaDispositivo() {
        // 1. Preparación
        Plan planComercio = new Comercio(15000, 2000); // 15k base + 2k por dispositivo
        Cliente cliente = new Cliente(planComercio);
        cliente.agregarDispositivos(4); // 4 dispositivos = 8k extra
        FacturaMensual factura = new FacturaMensual(cliente);

        // 2. Ejecución
        double montoCalculado = factura.calcularMonto();

        // 3. Verificación
        assertEquals(23000, montoCalculado, "El comercio debe pagar la base más el adicional por sus 4 dispositivos");
    }

    @Test
    public void testCalcularMontoCorporativoAplicaDescuentoSobreBase() {
        // 1. Preparación
        Plan planCorporativo = new Corporativo(50000, 0.15); // 50k base con 15% de descuento
        Cliente cliente = new Cliente(planCorporativo);
        FacturaMensual factura = new FacturaMensual(cliente);

        // 2. Ejecución
        double montoCalculado = factura.calcularMonto();

        // 3. Verificación
        // 15% de 50.000 es 7.500. 50.000 - 7.500 = 42.500
        assertEquals(42500, montoCalculado, "El corporativo debe pagar la tarifa base menos el 15% de descuento");
    }
}