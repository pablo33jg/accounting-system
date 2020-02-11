package com.pablo.polizas.repository;

import com.pablo.polizas.model.Polizas;
import com.pablo.polizas.util.FiltroWrapper;
import com.pablo.polizas.util.SqlFactory;
import org.springframework.beans.factory.annotation.Autowired;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.util.List;

public class PolizasCustomRepositoryImpl implements PolizasCustomRepository {

    @Autowired
    SqlFactory sqlFactory;

    @PersistenceContext
    EntityManager manager;

    public Long max(Integer empresaId, Integer tipoId, Integer ejercicio, Integer periodo){
        Query query = manager.createQuery("SELECT MAX(numero) FROM Polizas polizas " +
                "WHERE empresaId = :empresaId " +
                "AND tipoId = :tipoId " +
                "AND ejercicio = :ejercicio " +
                "AND periodd = :periodo");
        query.setParameter("empresaId", empresaId);
        query.setParameter("tipoId", tipoId);
        query.setParameter("ejercicio", ejercicio);
        query.setParameter("periodo", periodo);
        return (Long)query.getSingleResult();
    }

    @Override
    public List<Polizas> findPage(FiltroWrapper filtros) throws NoSuchFieldException, ClassNotFoundException {
        String queryString = "FROM Polizas polizas";
        sqlFactory.filtroWrapper = filtros;
        sqlFactory.clase = Polizas.class.getName();
        queryString += sqlFactory.where() + sqlFactory.order();//System.out.println(queryString);
        Query query = manager.createQuery(queryString);
        sqlFactory.setParametersWhere(query);
        query.setFirstResult( (filtros.getPage() - 1) * filtros.getSize() );
        query.setMaxResults(filtros.getSize());
        return (List<Polizas>)query.getResultList();
    }

    @Override
    public Long countAll(FiltroWrapper filtros) throws ClassNotFoundException, NoSuchFieldException {
        String queryString = "SELECT count(polizas) FROM Polizas polizas";
        sqlFactory.filtroWrapper = filtros;
        sqlFactory.clase = Polizas.class.getName();
        queryString += sqlFactory.where();//System.out.println(queryString);
        Query query = manager.createQuery(queryString);
        sqlFactory.setParametersWhere(query);
        return (Long)query.getSingleResult();
    }
}
