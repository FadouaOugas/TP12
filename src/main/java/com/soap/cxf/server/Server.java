package com.soap.cxf.server;

import com.soap.cxf.api.UserService;
import com.soap.cxf.impl.UserServiceImpl;
import com.soap.cxf.security.ServerPasswordCallback;
import org.apache.cxf.Bus;
import org.apache.cxf.BusFactory;
import org.apache.cxf.jaxws.JaxWsServerFactoryBean;
import org.apache.cxf.interceptor.LoggingInInterceptor;
import org.apache.cxf.interceptor.LoggingOutInterceptor;
import org.apache.cxf.ws.security.wss4j.WSS4JInInterceptor;
import org.apache.cxf.ws.security.wss4j.WSS4JOutInterceptor;

import javax.xml.ws.Endpoint;
import java.util.HashMap;
import java.util.Map;

/**
 * Classe principale pour démarrer le serveur SOAP avec WS-Security
 */
public class Server {
    
    private static final String ADDRESS = "http://localhost:8080/UserService";
    
    public static void main(String[] args) {
        try {
            System.out.println("Démarrage du serveur SOAP...");
            
            // Créer le bus CXF par défaut
            Bus bus = BusFactory.getDefaultBus();
            
            // Créer le service
            UserService service = new UserServiceImpl();
            
            // Créer le serveur JAX-WS
            JaxWsServerFactoryBean svrFactory = new JaxWsServerFactoryBean();
            svrFactory.setServiceClass(UserService.class);
            svrFactory.setAddress(ADDRESS);
            svrFactory.setServiceBean(service);
            svrFactory.setBus(bus);
            
            // Ajouter les intercepteurs de logging
            svrFactory.getInInterceptors().add(new LoggingInInterceptor());
            svrFactory.getOutInterceptors().add(new LoggingOutInterceptor());
            
            // Configurer WS-Security avec UsernameToken (côté serveur - validation)
            Map<String, Object> inProps = new HashMap<>();
            inProps.put("action", "UsernameToken");
            inProps.put("passwordType", "PasswordText");
            inProps.put("passwordCallbackRef", new ServerPasswordCallback());
            WSS4JInInterceptor wssIn = new WSS4JInInterceptor(inProps);
            svrFactory.getInInterceptors().add(wssIn);
            
            // Créer et démarrer l'endpoint
            svrFactory.create();
            
            System.out.println("Serveur SOAP démarré avec succès!");
            System.out.println("WSDL disponible à: " + ADDRESS + "?wsdl");
            System.out.println("Appuyez sur Ctrl+C pour arrêter le serveur...");
            
            // Attendre indéfiniment
            Thread.sleep(Long.MAX_VALUE);
            
        } catch (Exception e) {
            System.err.println("Erreur lors du démarrage du serveur: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}

