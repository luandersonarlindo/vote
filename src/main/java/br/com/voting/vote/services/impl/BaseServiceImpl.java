package br.com.voting.vote.services.impl;

import br.com.voting.vote.exception.NotFoundException;
import br.com.voting.vote.models.BaseEntity;
import br.com.voting.vote.services.BaseService;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Implementação base para serviços que manipulam entidades
 * @param <T> Tipo da entidade que estende BaseEntity
 * @param <ID> Tipo do identificador da entidade
 * @param <R> Tipo do repositório JPA
 */
public abstract class BaseServiceImpl<T extends BaseEntity, ID, R extends JpaRepository<T, ID>> implements BaseService<T, ID> {
    
    protected final R repository;
    
    protected BaseServiceImpl(R repository) {
        this.repository = repository;
    }
    
    @Transactional
    @Override
    public void create(T entity) {
        repository.save(entity);
    }
    
    @Override
    public List<T> findAll() {
        return repository.findAll();
    }
    
    @Override
    public T findById(ID id) {
        return repository.findById(id).orElseThrow(() -> 
                new NotFoundException("Entidade não encontrada"));
    }
    
    @Override
    public void delete(ID id) {
        T entity = findById(id);
        
        if (entity != null) {
            repository.delete(entity);
        }
    }
    
    @Transactional
    @Override
    public void update(T entity, ID id) {
        T existingEntity = findById(id);
        if (existingEntity != null) {
            updateEntityFields(entity, existingEntity);
            repository.save(existingEntity);
        }
    }
    
    /**
     * Método que deve ser implementado por classes concretas para atualizar os campos específicos da entidade
     * @param sourceEntity Entidade com os dados a serem copiados
     * @param targetEntity Entidade que receberá os novos dados
     */
    protected abstract void updateEntityFields(T sourceEntity, T targetEntity);
}
