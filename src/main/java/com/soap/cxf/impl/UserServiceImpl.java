package com.soap.cxf.impl;

import com.soap.cxf.api.UserService;

import javax.jws.WebService;

/**
 * Implémentation du service SOAP sécurisé
 */
@WebService(
    endpointInterface = "com.soap.cxf.api.UserService",
    serviceName = "UserService",
    portName = "UserServicePort",
    targetNamespace = "http://api.cxf.soap.com/"
)
public class UserServiceImpl implements UserService {
    
    @Override
    public String sayHello(String name) {
        return "Hello, " + name + "! Bienvenue sur le service SOAP sécurisé.";
    }
    
    @Override
    public String getUserInfo(String username) {
        return "Informations pour l'utilisateur: " + username + ". Service sécurisé avec WS-Security.";
    }
}

