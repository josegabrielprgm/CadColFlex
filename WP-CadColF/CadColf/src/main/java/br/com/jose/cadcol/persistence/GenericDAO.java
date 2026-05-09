package br.com.jose.cadcol.persistence;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceException;
import javax.persistence.Query;
import javax.transaction.UserTransaction;

@Stateless
@SuppressWarnings("unchecked")
public class GenericDAO<T> {

	@SuppressWarnings("rawtypes")
	protected Class entityClass;

	public GenericDAO() {
	}

	public GenericDAO(Class<T> entityClass) {
		this.entityClass = entityClass;
	}

	public void detach(T d) throws Exception {
		EntityManager em = EMFactory.getEntityManager();
		em.detach(d);
	}

//CRIAR
	public T create(T d) throws PersistenceException {

		UserTransaction utx = EMFactory.getUserTransaction();
		try {
			if (utx != null) {
				utx.begin();

				EntityManager em = EMFactory.getEntityManager();
				em.merge(d);

				utx.commit();
			} else {
				EntityManager em = EMFactory.getEntityManager();
				em.merge(d);
			}
			return d;
		} catch (Exception e) {
			try {
				utx.rollback();
			} catch (Exception ignore) {
			}
			throw new PersistenceException(e.getMessage());
		}
	}

//	ATUALIZAR
	public T update(T d) throws PersistenceException {

		UserTransaction utx = EMFactory.getUserTransaction();
		try {
			if (utx != null) {
				utx.begin();

				EntityManager em = EMFactory.getEntityManager();
				em.merge(d);

				utx.commit();
			} else {
				EntityManager em = EMFactory.getEntityManager();
				em.merge(d);
			}
			return d;
		} catch (Exception e) {
			try {
				utx.rollback();
			} catch (Exception ignore) {
			}
			throw new PersistenceException(e.getMessage());
		}
	}

//	APAGAR
	public void delete(Object chavePrimaria) throws PersistenceException {

		UserTransaction utx = EMFactory.getUserTransaction();
		try {
			if (utx != null) {
				utx.begin();

				EntityManager em = EMFactory.getEntityManager();
				T t = (T) em.find(entityClass, chavePrimaria);
				em.remove(t);

				utx.commit();
			} else {
				EntityManager em = EMFactory.getEntityManager();
				T t = (T) em.find(entityClass, chavePrimaria);
				em.remove(t);
			}
		} catch (Exception e) {
			try {
				utx.rollback();
			} catch (Exception ignore) {
			}
			throw new PersistenceException(e.getMessage());
		}
	}

//	BUSCAR
	public T getEntity(Object cod) throws PersistenceException {

		try {
			EntityManager em = EMFactory.getEntityManager();
			return (T) em.find(entityClass, cod);
		} catch (Exception e) {
			throw new PersistenceException(e.getMessage());
		}
	}

//	LISTAR
	public List<T> getList() {

		EntityManager em = EMFactory.getEntityManager();
		Query query = em.createQuery("select obj from " + entityClass.getName() + " obj");
		return query.getResultList();
	}

}