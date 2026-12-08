package es.upm.dit.aled.lab7;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;



/**
 * Servlet implementation class Alta
 */
@WebServlet("/alta")
public class Alta extends HttpServlet {

    @Override
    public void init() { //aquí se crea la única instancia de PatientRepository 
    	//si no existe una pareja así (da null), creamos una q tenga "repo" como nombre y 
    	//esté asociado a una colección de pacientes
    	if(getServletContext().getAttribute("repo") == null )
    		getServletContext().setAttribute("repo", new PacienteRepository(getServletContext()));
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//Preparo al ordenador para leer el fichero html
		//Crea un flujo de entrada (file) para leer el contenido de "alta.html"
	    InputStream file = getServletContext().getResourceAsStream("/alta.html"); 
	    //Crea un flujo de texto para leer q contenga los datos guardado en file (lo q ponga en alta.html)
	    InputStreamReader reader1 = new InputStreamReader(file);
		//Para facilitar la lectura se utiliza un buffer, q lee líneas en vez de caracteres uno a uno
	    BufferedReader html = new BufferedReader(reader1);

	    //Guarda el contenido del fichero en un string 
		String pagina = "", linea; //Crea un string e inicializa para q quede vacío, esto es la páginca q responde 
	 	                           //Crea string q se va a rellenar (linea)
		// lee fichero y lo guarda en línea, mientras q esto sea diff a null, se añade al final de página
		while((linea = html.readLine()) != null) 
			pagina += linea;
		//Al salir del bucle tendremos toda la pagina web guardada en pagina

		//Devuelve respuesta al cliente
		//Crea un flujo de texto de salida y se avisa de q quiere escribir en la respuesta
		PrintWriter out = response.getWriter();
		//Indica q el contenido q va en la respuesta es html
		response.setContentType("text/html");
		//Envía respuesta al navegador q será quien muestre la páginca web
		out.println(pagina);
		//Cerramos el print writer 
		out.close();
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//Recuperar parámetros
		String nombre = request.getParameter("nombre");
		String apellidos = request.getParameter("apellidos"); 
		String dni = request.getParameter("dni");
		
		//Leer el HTML
		InputStream file = getServletContext().getResourceAsStream("/alta.html"); 
		InputStreamReader reader1 = new InputStreamReader(file);
		BufferedReader html = new BufferedReader(reader1);
		
		String pagina ="", linea;
		while((linea = html.readLine()) != null) 
			pagina += linea;
		
	    //Creamos un obj de pacienteRepository 
		PacienteRepository repo = (PacienteRepository)getServletContext().getAttribute("repo");
		if(repo.findByDni(dni) != null) //si es diff de null, ya existía ese dni
			pagina = pagina.replace("<h2></h2>","<h2>Error, el paciente con DNI "+dni+" ya existe.</h2>");
		else { //si no existía, me creo el obj paciente, lo añado al repository
			Paciente paciente = new Paciente(nombre, apellidos, dni);
			repo.addPaciente(paciente);
			pagina = pagina.replace("<h2></h2>","<h2>El paciente con DNI "+dni+" se ha dado de alta.</h2>");
			}
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println(pagina);
		out.close();
		}
}
