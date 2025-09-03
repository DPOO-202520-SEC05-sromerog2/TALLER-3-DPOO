package uniandes.dpoo.aerolinea.modelo.tarifas;

import uniandes.dpoo.aerolinea.modelo.Aeropuerto;
import uniandes.dpoo.aerolinea.modelo.Ruta;
import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;

public class CalculadoraTarifasTemporadaAlta extends CalculadoraTarifas
{
	protected int COSTO_POR_KM = 1000;
	
	public int calcularCostoBase(Vuelo vuelo, Cliente cliente)
	{
		Ruta ruta_vuelo = vuelo.getRuta();
		Aeropuerto origen = ruta_vuelo.getOrigen();
		Aeropuerto destino = ruta_vuelo.getDestino();
		
		int distancia = Aeropuerto.calcularDistancia(origen, destino);
		
        return COSTO_POR_KM * distancia;
		
	}
	
	public double calcularPorcentajeDescuento(Cliente cliente)
	{
		return 0;
	}
}