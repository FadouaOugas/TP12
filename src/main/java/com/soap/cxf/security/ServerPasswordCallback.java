package com.soap.cxf.security;

import org.apache.wss4j.common.ext.WSPasswordCallback;

import javax.security.auth.callback.Callback;
import javax.security.auth.callback.CallbackHandler;
import javax.security.auth.callback.UnsupportedCallbackException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * Callback handler pour valider les credentials WS-Security (UsernameToken)
 */
public class ServerPasswordCallback implements CallbackHandler {
    
    // Base de données des utilisateurs (en production, utiliser une vraie DB)
    private static final Map<String, String> users = new HashMap<>();
    
    static {
        users.put("admin", "admin123");
        users.put("user", "user123");
        users.put("manager", "manager123");
    }
    
    @Override
    public void handle(Callback[] callbacks) throws IOException, UnsupportedCallbackException {
        for (Callback callback : callbacks) {
            if (callback instanceof WSPasswordCallback) {
                WSPasswordCallback pc = (WSPasswordCallback) callback;
                String username = pc.getIdentifier();
                String password = users.get(username);
                
                if (password != null) {
                    // Définir le mot de passe attendu pour validation
                    pc.setPassword(password);
                } else {
                    throw new IOException("Utilisateur inconnu : " + username);
                }
            } else {
                throw new UnsupportedCallbackException(callback, "Callback non supporté");
            }
        }
    }
}

