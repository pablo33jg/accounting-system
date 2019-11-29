package com.pablo.empresas.repository;

import com.pablo.empresas.model.Empresas;
import com.pablo.empresas.util.FiltroWrapper;
import com.pablo.empresas.util.SqlBuilder;
import org.springframework.beans.factory.annotation.Autowired;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.util.List;

public class EmpresasRepositoryImpl implements CustomRepository<Empresas> {

    @Autowired
    SqlBuilder sqlBuilder;

    @PersistenceContext
    EntityManager em;

    @Override
    public List<Empresas> findPage(FiltroWrapper filtros) throws NoSuchFieldException, ClassNotFoundException {
        String queryString = "FROM Empresas empresas";
        sqlBuilder.filtroWrapper = filtros;
        sqlBuilder.clase = Empresas.class.getName();
        queryString += sqlBuilder.where() + sqlBuilder.order();//System.out.println(queryString);
        Query query = em.createQuery(queryString);
        sqlBuilder.setParametersWhere(query);
        query.setFirstResult( (filtros.getPage() - 1) * filtros.getSize() );
        query.setMaxResults(filtros.getSize());
        return (List<Empresas>)query.getResultList();
    }

    @Override
    public Long countAll(FiltroWrapper filtros) throws ClassNotFoundException, NoSuchFieldException {
        String queryString = "SELECT count(empresas) FROM Empresas empresas";
        sqlBuilder.filtroWrapper = filtros;
        sqlBuilder.clase = Empresas.class.getName();
        queryString += sqlBuilder.where();//System.out.println(queryString);
        Query query = em.createQuery(queryString);
        sqlBuilder.setParametersWhere(query);
        return (Long)query.getSingleResult();
    }
}
