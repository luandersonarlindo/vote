package br.com.voting.vote.services;

import br.com.voting.vote.models.BaseEntity;

import java.util.List;

/**
 * Interface base para serviços que manipulam entidades
 * @param <T> Tipo da entidade que estende BaseEntity
 * @param <ID> Tipo do identificador da entidade
 */
public interface BaseService<T extends BaseEntity, ID> {
    
    void create(T entity);
    
    List<T> findAll();
    
    T findById(ID id);
    
    void delete(ID id);
    
    void update(T entity, ID id);
}
