package stage.ifm.virementservice.commands.controllers;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;
import stage.ifm.virementservice.commands.commands.AddVirementCommand;
import stage.ifm.virementservice.commands.commands.UpdateVirementStatusCommand;
import stage.ifm.virementservice.commands.dtos.AddNewVirementRequestDTO;
import stage.ifm.virementservice.commands.dtos.UpdateVirementRequestDTO;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/virement")
public class VirementCommandController {
    private CommandGateway commandGateway;
    private EventStore eventStore;

    public VirementCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }
    @PostMapping("/add")
    public CompletableFuture<String> addNewVirement(@RequestBody AddNewVirementRequestDTO requestDTO){
        CompletableFuture<String> response = commandGateway.send(new AddVirementCommand(
                UUID.randomUUID().toString(),
                requestDTO.beneficiaireId(),
                requestDTO.ribSource(),
                requestDTO.montant(),
                requestDTO.description(),
                requestDTO.date(),
                requestDTO.typeVire(),
                requestDTO.etatV()
        ));
        return response;
    }

    @PostMapping("/update")
    public CompletableFuture<String> updateEtatVirement(@RequestBody UpdateVirementRequestDTO requestDTO){
        CompletableFuture<String> response = commandGateway.send(new UpdateVirementStatusCommand(
                requestDTO.virementId(),
                requestDTO.etatV()
        ));
        return response;
    }

    @ExceptionHandler(Exception.class)
    public String exceptionHandler(Exception exception){
        return exception.getMessage();
    }

    @GetMapping("/events/{virementId}")
    public Stream eventStore(@PathVariable String virementId){
        return eventStore.readEvents(virementId).asStream();
    }

}
