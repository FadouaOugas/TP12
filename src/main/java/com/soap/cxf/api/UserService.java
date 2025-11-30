package com.soap.cxf.api;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;

/**
 * Interface du service SOAP sécurisé
 */
@WebService
public interface UserService {
    
    @WebMethod
    String sayHello(@WebParam(name = "name") String name);
    
    @WebMethod
    String getUserInfo(@WebParam(name = "username") String username);
}

