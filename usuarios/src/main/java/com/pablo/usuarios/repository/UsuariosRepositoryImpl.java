package com.pablo.usuarios.repository;

import com.pablo.usuarios.model.Usuarios;
import com.pablo.usuarios.util.FiltroWrapper;
import com.pablo.usuarios.util.SqlBuilder;
import org.springframework.beans.factory.annotation.Autowired;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.util.List;

public class UsuariosRepositoryImpl implements CustomRepository<Usuarios> {

    @Autowired
    SqlBuilder sqlBuilder;

    @PersistenceContext
    EntityManager em;

    public List<Usuarios> findPage(FiltroWrapper filtros) throws NoSuchFieldException, ClassNotFoundException {
        String queryString = "SELECT new Usuarios(id, nombreCompleto, creadoPorId," +
                "fechaNacimiento, fechaCreacion, actualizadoPorId, fechaActualizacion) " +
                "FROM Prospectos prospectos";
        sqlBuilder.filtroWrapper = filtros;
        sqlBuilder.clase = Usuarios.class.getName();
        queryString += sqlBuilder.where() + sqlBuilder.order();//System.out.println(queryString);
        Query query = em.createQuery(queryString);
        sqlBuilder.setParametersWhere(query);
        query.setFirstResult( (filtros.getPage() - 1) * filtros.getSize() );
        query.setMaxResults(filtros.getSize());
        return (List<Usuarios>)query.getResultList();
    }

    public Long countAll(FiltroWrapper filtros) throws ClassNotFoundException, NoSuchFieldException, SecurityException {
        String queryString = "SELECT count(usuarios) FROM Usuarios usuarios";
        sqlBuilder.filtroWrapper = filtros;
        sqlBuilder.clase = Usuarios.class.getName();
        queryString += sqlBuilder.where();//System.out.println(queryString);
        Query query = em.createQuery(queryString);
        sqlBuilder.setParametersWhere(query);
        return (Long)query.getSingleResult();
    }
}
