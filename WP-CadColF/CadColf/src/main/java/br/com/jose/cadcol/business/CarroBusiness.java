package br.com.jose.cadcol.business;

import java.util.ArrayList;
import java.util.List;

import br.com.jose.cadcol.domain.Carro;
import br.com.jose.cadcol.domain.Colecionador;
import br.com.jose.cadcol.persistence.CarroDAO;
import br.com.jose.cadcol.persistence.ColecionadorDAO;

public class CarroBusiness {

	public Carro adicionar(Carro carro) {
		CarroDAO dao = new CarroDAO();
		ColecionadorDAO colecionadorDAO = new ColecionadorDAO();

		Colecionador colecionador = colecionadorDAO.getEntity(carro.getCpf());

		if (colecionador == null) {
			return null;
		}

		Carro car = dao.getEntity(carro.getId());

		if (car != null) {
			return null;
		}

		if (carro.getCpf() == null || carro.getCpf().trim().isEmpty()) {
			return null;
		}

		if (carro.getPlaca() == null || carro.getPlaca().trim().isEmpty()) {
			return null;
		}

		if (carro.getApelido() == null || carro.getApelido().trim().isEmpty()) {
			return null;
		}

		dao.create(carro);
		return carro;
	}

	public boolean apagar(int id) {

		CarroDAO dao = new CarroDAO();
		dao.delete(id);

		return true;
	}

	public List<Carro> listar() {

		CarroDAO dao = new CarroDAO();
		return dao.getList();

	}

	public Carro alterar(Carro carro) {

		CarroDAO dao = new CarroDAO();
		dao.update(carro);
		return carro;

	}

	public Carro buscar(int id) {

		CarroDAO dao = new CarroDAO();
		return dao.getEntity(id);

	}

	public List<Carro> pesquisar(int id, String apelido) {

		CarroDAO dao = new CarroDAO();

		if (id > 0 && apelido.trim().isEmpty()) {

			List<Carro> lista = new ArrayList<>();

			Carro car = dao.getEntity(id);
			if (car != null) {

				lista.add(car);
				return lista;

			} else {
				return null;
			}

		} else if (id == 0 && !apelido.trim().isEmpty()) {

			if (dao.findByName(apelido) == null) {
				return null;
			} else {
				return dao.findByName(apelido);
			}

		} else {

			return dao.getList();
		}
	}
}