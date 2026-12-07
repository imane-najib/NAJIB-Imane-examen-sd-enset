package stage.ifm.benificiaireservice.commands.controllers;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;
import stage.ifm.benificiaireservice.commands.commands.AddBeneficiaryCommand;
import stage.ifm.benificiaireservice.commands.dtos.AddNewBeneficiaryRequestDTO;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/benificiare")
public class BeneficiaryCommandController {
    private CommandGateway commandGateway;
    private EventStore eventStore;

    public BeneficiaryCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }
    @PostMapping("/add")
    public CompletableFuture<String> addNewBeneficiary(@RequestBody AddNewBeneficiaryRequestDTO requestDTO){
        CompletableFuture<String> response = commandGateway.send(new AddBeneficiaryCommand(
                UUID.randomUUID().toString(),
                requestDTO.nom(),
                requestDTO.prenom(),
                requestDTO.RIB(),
                requestDTO.type()
        ));
        return response;
    }

    @ExceptionHandler(Exception.class)
    public String exceptionHandler(Exception exception){
        return exception.getMessage();
    }

    @GetMapping("/events/{BeneficiaryId}")
    public Stream eventStore(@PathVariable String BeneficiaryId){
        return eventStore.readEvents(BeneficiaryId).asStream();
    }

}
