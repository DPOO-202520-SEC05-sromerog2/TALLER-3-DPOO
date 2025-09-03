package uniandes.dpoo.aerolinea.modelo.tarifas;
import uniandes.dpoo.aerolinea.modelo.Aeropuerto;
import uniandes.dpoo.aerolinea.modelo.Ruta;
import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;

public abstract class CalculadoraTarifas
{
	static double IMPUESTO = 0.28;
	
	public int calcularTarifa(Vuelo vuelo, Cliente cliente)
	{
		int costoBase = (int) (calcularCostoBase(vuelo, cliente) - (calcularPorcentajeDescuento(cliente)*calcularCostoBase(vuelo, cliente)));
		int total = costoBase + calcularValorImpuestos(costoBase);
		return total;
	}
	
	protected abstract int calcularCostoBase(Vuelo vuelo, Cliente cliente);
	protected abstract double calcularPorcentajeDescuento(Cliente cliente);
	
	protected int calcularDistanciaVuelo(Ruta ruta)
	{
		Aeropuerto origen = ruta.getOrigen();
		Aeropuerto destino = ruta.getDestino();
		
		return Aeropuerto.calcularDistancia(origen, destino);
	}
	protected int calcularValorImpuestos(int costoBase)
	{
		double impuestoTotal = costoBase*IMPUESTO;
		return (int) impuestoTotal;
	}
}