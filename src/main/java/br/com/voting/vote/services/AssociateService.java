package br.com.voting.vote.services;

import br.com.voting.vote.dtos.AssociateDTO;
import br.com.voting.vote.models.Associate;

import java.util.List;

/**
 * Interface específica para serviço de associados, estendendo a interface base
 */
public interface AssociateService extends BaseService<Associate, Long> {
    /**
     * Cria um novo associado a partir de um DTO
     * @param associateDTO DTO com os dados do associado
     */
    void createFromDTO(AssociateDTO associateDTO);
    
    /**
     * Converte ID de String para Long e busca associado
     * @param id ID no formato String
     * @return Associado encontrado
     */
    Associate findByStringId(String id);
    
    /**
     * Exclui um associado a partir do ID em formato String
     * @param id ID no formato String
     */
    void deleteByStringId(String id);
    
    /**
     * Atualiza um associado a partir de um DTO e ID em formato String
     * @param associateDTO DTO com os novos dados
     * @param id ID no formato String
     */
    void updateFromDTO(AssociateDTO associateDTO, String id);
}
