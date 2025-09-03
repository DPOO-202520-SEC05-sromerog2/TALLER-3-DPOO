package uniandes.dpoo.aerolinea.modelo.tarifas;

import uniandes.dpoo.aerolinea.modelo.Aeropuerto;
import uniandes.dpoo.aerolinea.modelo.Ruta;
import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;
import uniandes.dpoo.aerolinea.modelo.cliente.ClienteCorporativo;

public class CalculadoraTarifasTemporadaBaja extends CalculadoraTarifas
{
	protected int COSTO_POR_KM_CORPORATIVO = 900;
	protected int COSTO_POR_KM_NATURAL = 600;
	protected double DESCUENTO_PEQ = 0.02;
	protected double DESCUENTO_MEDIANAS = 0.1;
	protected double DESCUENTO_GRANDES = 0.2;
	
	public int calcularCostoBase(Vuelo vuelo, Cliente cliente)
	{
		Ruta ruta_vuelo = vuelo.getRuta();
		Aeropuerto origen = ruta_vuelo.getOrigen();
		Aeropuerto destino = ruta_vuelo.getDestino();
		
		int distancia = Aeropuerto.calcularDistancia(origen, destino);
		
		if(cliente.getTipoCliente().equals("NATURAL"))
		{
			return COSTO_POR_KM_NATURAL * distancia;
		}
		
		else
		{
			return COSTO_POR_KM_CORPORATIVO * distancia;
		}
		
	}
	
	public double calcularPorcentajeDescuento(Cliente cliente)
	{
		double rst = 0;
		if(cliente.getTipoCliente().equals("CORPORATIVO"))
		{
			ClienteCorporativo co = (ClienteCorporativo) cliente;
			if(co.getTamanoEmpresa() == 3)
			{
				rst = 0.02;
			}
			if(co.getTamanoEmpresa() == 2)
			{
				rst = 0.1;
			}
			else if(co.getTamanoEmpresa() == 1)
			{
				rst = 0.02;
			}
		}
		return rst;
	}
}