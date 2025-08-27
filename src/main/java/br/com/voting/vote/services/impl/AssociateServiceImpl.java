package br.com.voting.vote.services.impl;

import br.com.voting.vote.dtos.AssociateDTO;
import br.com.voting.vote.models.Associate;
import br.com.voting.vote.repositories.AssociateRepository;
import br.com.voting.vote.services.AssociateService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

/**
 * Implementação do serviço de associados que estende a implementação base
 */
@Service
public class AssociateServiceImpl extends BaseServiceImpl<Associate, Long, AssociateRepository> implements AssociateService {

    public AssociateServiceImpl(AssociateRepository repository) {
        super(repository);
    }

    /**
     * Cria um novo associado a partir de um DTO
     */
    @Transactional
    @Override
    public void createFromDTO(AssociateDTO associateDTO) {
        Associate associate = new Associate();
        updateAssociateFromDTO(associate, associateDTO);
        create(associate);
    }
    
    /**
     * Converte ID de String para Long e busca associado
     */
    @Override
    public Associate findByStringId(String id) {
        return findById(Long.parseLong(id));
    }
    
    /**
     * Exclui um associado a partir do ID em formato String
     */
    @Override
    public void deleteByStringId(String id) {
        delete(Long.parseLong(id));
    }
    
    /**
     * Atualiza um associado a partir de um DTO e ID em formato String
     */
    @Transactional
    @Override
    public void updateFromDTO(AssociateDTO associateDTO, String id) {
        Associate associate = new Associate();
        updateAssociateFromDTO(associate, associateDTO);
        update(associate, Long.parseLong(id));
    }
    
    /**
     * Atualiza os campos específicos da entidade Associate
     */
    @Override
    protected void updateEntityFields(Associate sourceEntity, Associate targetEntity) {
        targetEntity.setCpf(sourceEntity.getCpf());
        targetEntity.setName(sourceEntity.getName());
    }
    
    /**
     * Método auxiliar para atualizar os dados de um associado a partir de um DTO
     */
    private void updateAssociateFromDTO(Associate associate, AssociateDTO dto) {
        associate.setName(dto.getName());
        associate.setCpf(dto.getCpf());
    }
}
