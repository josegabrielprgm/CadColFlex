package br.com.jose.cadcol.persistence;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceException;

import br.com.jose.cadcol.domain.Carro;

public class CarroDAO extends GenericDAO<Carro> {

	public CarroDAO() {
		super(Carro.class);
	}

	public List<Carro> findByName(String apelido) throws PersistenceException {
		EntityManager em = EMFactory.getEntityManager();

		try {
			if (em == null) {
				throw new PersistenceException("EntityManager nulo");
			}

			String jpql = "SELECT c FROM Carro c " + "WHERE LOWER(c.apelido) LIKE LOWER(:nome)";

			return em.createQuery(jpql, Carro.class).setParameter("nome", "%" + apelido + "%").getResultList();

		} catch (Exception e) {
			throw new PersistenceException(e.getMessage(), e);
		}
	}
}