package uniandes.dpoo.aerolinea.persistencia;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import org.json.JSONObject;

import uniandes.dpoo.aerolinea.exceptions.InformacionInconsistenteException;
import uniandes.dpoo.aerolinea.modelo.Aerolinea;

public class PersistenciaAerolineaJson implements IPersistenciaAerolinea
{
	public void cargarAerolinea(String archivo, Aerolinea aerolinea) throws InformacionInconsistenteException
    {
		//TODO
    }

	public void salvarAerolinea(String archivo, Aerolinea aerolinea) throws IOException 
	{
		// TODO Auto-generated method stub
	}
}
