package es.upm.dit.aled.lab7;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/baja")
public class Baja extends HttpServlet{
	
    @Override
    public void init() { 
    	//Creación de pacienteRepository si no está creado ya 
    	if(getServletContext().getAttribute("repo") == null )
    		getServletContext().setAttribute("repo", new PacienteRepository(getServletContext()));
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		InputStream file = getServletContext().getResourceAsStream("/baja.html");
	    InputStreamReader reader1 = new InputStreamReader(file);
		BufferedReader html = new BufferedReader(reader1);

		String pagina = ""; 
		String linea; 
		while((linea = html.readLine()) != null) 
			pagina += linea;
		
		//Rellenar las lista pacientes
		PacienteRepository repo = (PacienteRepository)getServletContext().getAttribute("repo");
		//Nos creamos un string vacío donde escribiremos las opciones q vamos a poner s
		String options = ""; 
		//Consulto el repositorio y mientras halla pacientes los vamos añadiendo a las options
		for (Paciente p: repo.getPacientes())
			//Creamos una frase para sustituir la otra (<options></options>)
			options += "<option value ='"+p.getDni()+ "'>"+p.getNombre()+" "+p.getApellido() +"</option>\n";
		pagina = pagina.replace("<option></option>", options);
		
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println(pagina);
		out.close();
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//Recuperar parámetros (saber a quien vamos a borrar)
		String dni = request.getParameter("paciente");
		
		//Leer el HTML
		InputStream file = getServletContext().getResourceAsStream("/baja.html"); 
		InputStreamReader reader1 = new InputStreamReader(file);
		BufferedReader html = new BufferedReader(reader1);
		
		String pagina ="" ;
		String linea;
		while((linea = html.readLine()) != null) 
			pagina += linea;
		
	    //Rellenar el mensaje
		PacienteRepository repo = (PacienteRepository)getServletContext().getAttribute("repo");
		String mensaje = ""; 
		if(repo.findByDni(dni) != null) { //si es diff de null, ya existía ese dni
			repo.removePaciente(dni);
			mensaje = "<h2 style= 'color: green; font:arial 10pt;'>El paciente con DNI " +dni+ "ha sido eliminado</h2>";
		} else {
			mensaje = "<h2 style= 'color: red; font:arial 10pt;'>El paciente con DNI " +dni+ "no está registrado</h2>";
		}
		pagina = pagina.replace("<h2></h2>", mensaje);
		
		//Rellenar la lista de pacientes actualizada
		String options = ""; 
		for (Paciente p: repo.getPacientes())
			options += "<option value ='"+p.getDni()+ "'>"+p.getNombre()+" "+p.getApellido() +"</option>\n";
		pagina = pagina.replace("<option></option>", options);
				
		//Enviar la respuesta 
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		out.println(pagina);
		out.close();
		}
}
