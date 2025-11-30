package com.soap.cxf.client;

import com.soap.cxf.api.UserService;
import org.apache.cxf.jaxws.JaxWsProxyFactoryBean;
import org.apache.cxf.interceptor.LoggingInInterceptor;
import org.apache.cxf.interceptor.LoggingOutInterceptor;
import org.apache.cxf.ws.security.wss4j.WSS4JOutInterceptor;

import java.util.HashMap;
import java.util.Map;

/**
 * Client pour tester le service SOAP sécurisé
 */
public class Client {
    
    private static final String SERVICE_URL = "http://localhost:8080/UserService";
    
    public static void main(String[] args) {
        try {
            System.out.println("Connexion au service SOAP...");
            
            // Créer le proxy client
            JaxWsProxyFactoryBean factory = new JaxWsProxyFactoryBean();
            factory.setServiceClass(UserService.class);
            factory.setAddress(SERVICE_URL);
            
            // Ajouter les intercepteurs de logging
            factory.getInInterceptors().add(new LoggingInInterceptor());
            factory.getOutInterceptors().add(new LoggingOutInterceptor());
            
            // Configurer WS-Security côté client (envoi UsernameToken)
            Map<String, Object> outProps = new HashMap<>();
            outProps.put("action", "UsernameToken");
            outProps.put("passwordType", "PasswordText");
            outProps.put("user", "admin");
            outProps.put("passwordCallbackRef", new ClientPasswordCallback());
            WSS4JOutInterceptor wssOut = new WSS4JOutInterceptor(outProps);
            factory.getOutInterceptors().add(wssOut);
            
            // Créer le proxy
            UserService service = (UserService) factory.create();
            
            // Tester les méthodes
            System.out.println("\n=== Test sayHello ===");
            String response1 = service.sayHello("TestUser");
            System.out.println("Réponse: " + response1);
            
            System.out.println("\n=== Test getUserInfo ===");
            String response2 = service.getUserInfo("admin");
            System.out.println("Réponse: " + response2);
            
            System.out.println("\nTests terminés avec succès!");
            
        } catch (Exception e) {
            System.err.println("Erreur lors de l'appel au service: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}

