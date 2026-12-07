package stage.ifm.benificiaireservice.query.handlers;

import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;
import stage.ifm.benificiaireservice.query.entities.Beneficiary;
import stage.ifm.benificiaireservice.query.queries.GetAllBeneficiaryQuery;
import stage.ifm.benificiaireservice.query.queries.GetBeneficiaryQuery;
import stage.ifm.benificiaireservice.query.repositories.BeneficiaryRepository;

import java.util.List;

@Component
public class BeneficiaryQueryHandler {
    private BeneficiaryRepository beneficiaryRepository;

    public BeneficiaryQueryHandler(BeneficiaryRepository beneficiaryRepository) {
        this.beneficiaryRepository = beneficiaryRepository;
    }

    @QueryHandler
    public List<Beneficiary> on(GetAllBeneficiaryQuery query){
        return beneficiaryRepository.findAll();
    }

    @QueryHandler
    public Beneficiary on(GetBeneficiaryQuery query){
        return beneficiaryRepository.findById(query.getId()).orElse(null);
    }


}
