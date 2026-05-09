package br.com.jose.cadcol.business;

import java.util.ArrayList;
import java.util.List;

import br.com.jose.cadcol.domain.Colecionador;
import br.com.jose.cadcol.persistence.ColecionadorDAO;

public class ColecionadorBusiness {

//	Adicionar
	public Colecionador adicionar(Colecionador colecionador) {
		ColecionadorDAO dao = new ColecionadorDAO();
		Colecionador col = dao.getEntity(colecionador.getCpf());

		if (col != null) {
			return null;
		} else {

			colecionador.getCpf().replace(".", "").replace("-", "").replace(" ", "");

			if (!colecionador.getCpf().isEmpty() || !colecionador.getNome().isEmpty()
					|| !colecionador.getTelefone().isEmpty()) {

				dao.create(colecionador);
			}
			return colecionador;

		}
	}

	public boolean apagar(String cpf) {

		ColecionadorDAO dao = new ColecionadorDAO();
		dao.delete(cpf);

		return true;
	}

	public List<Colecionador> listar() {

		ColecionadorDAO dao = new ColecionadorDAO();
		return dao.getList();

	}

	public Colecionador alterar(Colecionador colecionador) {

		ColecionadorDAO dao = new ColecionadorDAO();

		dao.update(colecionador);
		return colecionador;

	}

	public Colecionador buscar(String cpf) {

		ColecionadorDAO dao = new ColecionadorDAO();

		return dao.getEntity(cpf);

	}

	public List<Colecionador> pesquisar(String cpf, String nome) {

		ColecionadorDAO dao = new ColecionadorDAO();

		if (!cpf.trim().isEmpty() && nome.trim().isEmpty()) {

			List<Colecionador> lista = new ArrayList<>();

			Colecionador c = dao.getEntity(cpf);
			if (c != null) {

				lista.add(c);

				return lista;
			} else {
				return null;
			}

		} else if (cpf.trim().isEmpty() && !nome.trim().isEmpty()) {
			if (dao.findByName(nome) == null) {
				return null;
			} else {

				return dao.findByName(nome);
			}

		} else {

			return dao.getList();
		}
	}
}
