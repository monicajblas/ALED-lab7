package es.upm.dit.aled.lab7;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.Enumeration;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;



/**
 * Servlet implementation class Alta
 */
@WebServlet("/alta")
public class Alta extends HttpServlet {

    @Override
    public void init() { //aquí se crea la única instancia de `PatientRepository 
    	if(getServletContext().getAttribute("repo") == null )
    		getServletContext().setAttribute("repo", new PacienteRepository(getServletContext()));
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//Crea un flujo de entrada (file) para leer el contenido de "alta.html"
	    InputStream file = getServletContext().getResourceAsStream("/alta.html"); 
	    //Crea un flujo de texto para leer q contenga los datos guardado en file (lo q ponga en alta.html)
	    InputStreamReader reader1 = new InputStreamReader(file);
		//Para facilitar la lectura se utiliza un buffer, q lee líneas en vez de caracteres uno a uno
	    BufferedReader html = new BufferedReader(reader1);

	    //Guarda el contenido del fichero en un string 
		String pagina = ""; //Crea un string e inicializa para q quede vacío
		String linea; //Crea string q se va a rellenar 
		// lee fichero y lo guarda en línea, mientras q esto sea diff a null, se añade al final de página
		while((linea = html.readLine()) != null) 
			pagina += linea;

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
		InputStream file = getServletContext().getResourceAsStream("/alta.html"); 
		InputStreamReader reader1 = new InputStreamReader(file);
		BufferedReader html = new BufferedReader(reader1);
		
		String pagina ="" ;
		String linea;
		while((linea = html.readLine()) != null) 
			pagina += linea;
		
		String nombre = request.getParameter("nombre");
		String apellidos = request.getParameter("apellidos"); 
		String dni = request.getParameter("dni");
		Paciente paciente = new Paciente(nombre, apellidos, dni);
		
		HttpSession sesion = request.getSession();
		Enumeration<String> e = sesion.getAttributeNames();
		
		while(e.hasMoreElements()) {
			if(nombre == sesion.getAttribute(nombre))
				pagina.replace(null,null);
			else {
				sesion.setAttribute(nombre,dni);
				pagina.replace(null, null);
			}
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println(pagina);
		out.close();
		}
			
		
		
	
		
		
	}
}
