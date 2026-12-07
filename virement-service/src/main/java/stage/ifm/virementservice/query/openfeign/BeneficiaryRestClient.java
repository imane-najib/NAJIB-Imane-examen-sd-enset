package stage.ifm.virementservice.query.openfeign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import stage.ifm.virementservice.query.model.Beneficiary;

@FeignClient(name = "BENIFICIAIRE-SERVICE")
public interface BeneficiaryRestClient {
    @GetMapping("/query/Beneficiary/Beneficiary/{id}")

    Beneficiary getBeneficiaryById(@PathVariable("id") String id);
}
