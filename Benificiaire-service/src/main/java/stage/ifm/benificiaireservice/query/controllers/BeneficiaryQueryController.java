package stage.ifm.benificiaireservice.query.controllers;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import stage.ifm.benificiaireservice.query.entities.Beneficiary;
import stage.ifm.benificiaireservice.query.queries.GetAllBeneficiaryQuery;
import stage.ifm.benificiaireservice.query.queries.GetBeneficiaryQuery;


import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/Beneficiary")
public class BeneficiaryQueryController {

    private QueryGateway  queryGateway;

    public BeneficiaryQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/all")
    public CompletableFuture<List<Beneficiary>> getAllAccount(){

        CompletableFuture<List<Beneficiary>> response = queryGateway.query(
                new GetAllBeneficiaryQuery(),
                ResponseTypes.multipleInstancesOf(Beneficiary.class));
        return response;
    }

    @GetMapping("/Beneficiary/{id}")
    public CompletableFuture<Beneficiary> getProduit(@PathVariable String id){
        CompletableFuture<Beneficiary> response = queryGateway.query(new GetBeneficiaryQuery(id), ResponseTypes.instanceOf(Beneficiary.class));
        return response;
    }


}
