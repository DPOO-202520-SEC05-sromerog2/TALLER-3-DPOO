package uniandes.dpoo.aerolinea.modelo;

import java.util.Map;

import uniandes.dpoo.aerolinea.tiquetes.GeneradorTiquetes;
import uniandes.dpoo.aerolinea.tiquetes.Tiquete;
import uniandes.dpoo.aerolinea.exceptions.VueloSobrevendidoException;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;
import uniandes.dpoo.aerolinea.modelo.tarifas.CalculadoraTarifas;

public class Vuelo
{
	private String fecha;
	private Ruta ruta;
	private Avion avion;
	private Map<String, Tiquete> tiquetes;
	
	public Vuelo(Ruta ruta, String fecha, Avion avion)
	{
		this.ruta = ruta;
		this.fecha = fecha;
		this.avion = avion;
	}
	
	public Map<String, Tiquete> getTiquetes()
	{
		return tiquetes;
	}
	
	public Ruta getRuta()
	{
		return ruta;
	}
	
	public String getFecha()
	{
		return fecha;
	}
	
	public Avion getAvion()
	{
		return avion;
	}
	
	public int venderTiquetes(Cliente cliente, CalculadoraTarifas calculadora, int cantidad) throws VueloSobrevendidoException
	{
		int valorx1 = calculadora.calcularTarifa(this, cliente);
		int tot = cantidad*calculadora.calcularTarifa(this, cliente);
		if(this.getAvion().getCapacidad()>=tiquetes.size()+cantidad)
		{
			for(int i = 0; i>cantidad; i++)
			{
				Tiquete tiquete = GeneradorTiquetes.generarTiquete(this, cliente, valorx1);
				tiquetes.put(tiquete.getCodigo(), tiquete);
			}
			return tot;
		}
		else
		{
			throw new VueloSobrevendidoException(this);
		}
	}
	
	
}