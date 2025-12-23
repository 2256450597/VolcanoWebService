package uk.ac.mmu.advprog.hackathon;

import static spark.Spark.get;
import static spark.Spark.port;

import spark.Request;
import spark.Response;
import spark.Route;

/**
 * Handles the setting up and starting of the web service
 * You will be adding additional routes to this class, and it might get quite large
 * Feel free to distribute some of the work to additional child classes, like I did with DB
 * @author You, Mainly!
 */
public class VolcanoWebService {

	/**
	 * Main program entry point, starts the web service
	 * @param args not used
	 */
	public static void main(String[] args) {
		port(8088);	
		
		//You can check the web service is working by loading http://localhost:8088/test in your browser
		get("/test", new Route() {
			@Override
			public Object handle(Request request, Response response) throws Exception {
				try (DB db = new DB()) {
					return 	"Number of volcanoes: " + db.getNumberOfVolcanoes() + 
							"<br>" +
							"Number of eruptions: " + db.getNumberOfEruptions();
				}
			}
		});
		
		System.out.println("Web Service Started. Don't forget to kill it when done testing!");
	}
	
}
