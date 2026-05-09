package br.com.jose.cadcol.persistence;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceException;

import br.com.jose.cadcol.domain.Colecionador;

public class ColecionadorDAO extends GenericDAO<Colecionador> {
	public ColecionadorDAO() {
		super(Colecionador.class);
	}

	public List<Colecionador> findByName(String nome) throws PersistenceException {
		EntityManager em = EMFactory.getEntityManager();

		try {
			if (em == null) {
				throw new PersistenceException("EntityManager nulo");
			}

			String jpql = "SELECT c FROM Colecionador c " + "WHERE LOWER(c.nome) LIKE LOWER(:nome)";

			return em.createQuery(jpql, Colecionador.class).setParameter("nome", "%" + nome + "%").getResultList();

		} catch (Exception e) {
			throw new PersistenceException(e.getMessage(), e);
		}
	}

}
