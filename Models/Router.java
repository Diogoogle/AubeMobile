package Models;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Helper class para abrir rotas no Google Maps.
 *
 * Uso simples: Router.openRoute("Rua A, Cidade", "Rua B, Cidade");
 * Ou: Router.openRoute(lat1, lng1, lat2, lng2);
 *
 * Implementação usa a URL de rotas do Google Maps (sem necessidade de API key):
 * https://www.google.com/maps/dir/?api=1&origin=...&destination=...&travelmode=driving
 */
public class Router {

    public Router() {}

	/**
	 * Abre a rota entre dois endereços ou coordenadas (origin e destination podem ser endereço legível ou "lat,lng").
	 */
	public void openRoute(String origin, String destination) {
        System.out.println("Olá mundo !!!");
		try {
			String base = "https://www.google.com/maps/dir/?api=1";
			String o = URLEncoder.encode(origin, StandardCharsets.UTF_8.toString());
			String d = URLEncoder.encode(destination, StandardCharsets.UTF_8.toString());
			String url = base + "&origin=" + o + "&destination=" + d + "&travelmode=driving";
			System.out.println("Abra este link no navegador para ver a rota:\n" + url);
			
		} catch (UnsupportedEncodingException e) {
			// Não deverá ocorrer com UTF-8
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Versão que recebe coordenadas (lat/lng) e reutiliza o método de strings.
	 */
	public void openRoute(double latOrigin, double lngOrigin, double latDest, double lngDest) {
		String origin = latOrigin + "," + lngOrigin;
		String destination = latDest + "," + lngDest;
		openRoute(origin, destination);
	}

	

}
