package sn.binaire.web.soap;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import sn.binaire.domain.*;

@Endpoint
public class BanqueEndpoint {

    private static final String NAMESPACE_URI = "http://www.isi.com/banque";

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getSoldeRequest")
    @ResponsePayload
    public SoldeResponse getSoldeResponse(@RequestPayload GetSoldeRequest getSoldeRequest) {
        SoldeResponse response = new SoldeResponse();
        response.setSolde(10000L);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "addClientRequest")
    @ResponsePayload
    public ClientResponse addClient(@RequestPayload AddClientRequest request) {
        ClientResponse response = new ClientResponse();
        ServiceStatus status = new ServiceStatus();
        status.setStatus("SUCCESS");
        status.setMessage("Client ajouté avec succès !");
        response.setStatus(status);
        response.setClient(request.getClient());
        return response;
    }
}
