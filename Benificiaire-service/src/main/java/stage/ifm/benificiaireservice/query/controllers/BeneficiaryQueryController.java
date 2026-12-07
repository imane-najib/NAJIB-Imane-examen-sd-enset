package stage.ifm.benificiaireservice.query.controllers;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import stage.ifm.customerservice.query.entities.Customer;
import stage.ifm.customerservice.query.queries.GetAllCustomersQuery;
import stage.ifm.customerservice.query.queries.GetCustomerQuery;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/customers")
public class CustomerQueryController {

    private QueryGateway  queryGateway;

    public CustomerQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/all")
    public CompletableFuture<List<Customer>> getAllAccount(){

        CompletableFuture<List<Customer>> response = queryGateway.query(
                new GetAllCustomersQuery(),
                ResponseTypes.multipleInstancesOf(Customer.class));
        return response;
    }

    @GetMapping("/customers/{id}")
    public CompletableFuture<Customer> getProduit(@PathVariable String id){
        CompletableFuture<Customer> response = queryGateway.query(new GetCustomerQuery(id), ResponseTypes.instanceOf(Customer.class));
        return response;
    }


}
