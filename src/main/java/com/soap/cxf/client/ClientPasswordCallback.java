package com.soap.cxf.client;

import org.apache.wss4j.common.ext.WSPasswordCallback;

import javax.security.auth.callback.Callback;
import javax.security.auth.callback.CallbackHandler;
import javax.security.auth.callback.UnsupportedCallbackException;
import java.io.IOException;

/**
 * Callback handler côté client pour fournir le mot de passe WS-Security
 */
public class ClientPasswordCallback implements CallbackHandler {
    
    private static final String USERNAME = "admin";
    private static final String PASSWORD = "admin123";
    
    @Override
    public void handle(Callback[] callbacks) throws IOException, UnsupportedCallbackException {
        for (Callback callback : callbacks) {
            if (callback instanceof WSPasswordCallback) {
                WSPasswordCallback pc = (WSPasswordCallback) callback;
                
                // Vérifier que c'est le bon utilisateur
                if (USERNAME.equals(pc.getIdentifier())) {
                    pc.setPassword(PASSWORD);
                } else {
                    throw new IOException("Utilisateur inconnu : " + pc.getIdentifier());
                }
            } else {
                throw new UnsupportedCallbackException(callback, "Callback non supporté");
            }
        }
    }
}

