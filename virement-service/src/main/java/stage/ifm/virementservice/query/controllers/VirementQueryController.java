package stage.ifm.virementservice.query.controllers;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import stage.ifm.virementservice.query.entities.Virement;
import stage.ifm.virementservice.query.queries.GetAllVirementQuery;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/virement")
public class VirementQueryController {

    private QueryGateway  queryGateway;

    public VirementQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/all")
    public CompletableFuture<List<Virement>> getAllAccount(){

        CompletableFuture<List<Virement>> response = queryGateway.query(
                new GetAllVirementQuery(),
                ResponseTypes.multipleInstancesOf(Virement.class));
        return response;
    }




}
