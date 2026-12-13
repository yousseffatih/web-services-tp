package services;

import jakarta.xml.ws.Endpoint;
import ws.EBankServices;

public class JaxWsServer {
    public static void main(String[] args) {
        Endpoint.publish("http://localhost:8143/", new EBankServices());
        System.out.println("Web Service deployed with ....");
     }
}
