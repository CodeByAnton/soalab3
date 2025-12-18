package com.soa.webvehicle.resource;

import com.soa.webvehicle.remoteClient.RemoteHelloService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import javax.naming.NamingException;

@Path("/health")
@Produces(MediaType.APPLICATION_JSON)
public class HelloResource {
    private final RemoteHelloService client =
            new RemoteHelloService("payara-2");

    @GET
    public String ping() throws NamingException {
        return client.helloTalker();
    }
}
