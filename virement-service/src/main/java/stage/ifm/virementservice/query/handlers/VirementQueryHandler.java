package stage.ifm.virementservice.query.handlers;

import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;
import stage.ifm.virementservice.query.entities.Virement;
import stage.ifm.virementservice.query.model.Beneficiary;
import stage.ifm.virementservice.query.openfeign.BeneficiaryRestClient;
import stage.ifm.virementservice.query.queries.GetAllVirementQuery;
import stage.ifm.virementservice.query.repositories.VirementRepository;

import java.util.List;

@Component
public class VirementQueryHandler {
    private VirementRepository virementRepository;
    private BeneficiaryRestClient beneficiaryRestClient;

    public VirementQueryHandler(VirementRepository virementRepository, BeneficiaryRestClient beneficiaryRestClient) {
        this.virementRepository = virementRepository;
        this.beneficiaryRestClient = beneficiaryRestClient;
    }

    @QueryHandler
    public List<Virement> on(GetAllVirementQuery query){

        List<Virement> virements = virementRepository.findAll();
        virements.forEach(virement -> {
            Beneficiary beneficiary = beneficiaryRestClient.getBeneficiaryById(virement.getBeneficiaireId());

            virement.setBeneficiary(beneficiary);
            virementRepository.save(virement);
        });
        return virements;
    }




}
