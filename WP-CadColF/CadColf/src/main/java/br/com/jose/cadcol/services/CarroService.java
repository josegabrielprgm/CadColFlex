package br.com.jose.cadcol.services;

import java.util.List;

import br.com.jose.cadcol.business.CarroBusiness;
import br.com.jose.cadcol.domain.Carro;

public class CarroService {
	public Carro adicionarService(Carro carro) {

		CarroBusiness business = new CarroBusiness();

		return business.adicionar(carro);
	}

	public void apagarService(int id) {

		CarroBusiness business = new CarroBusiness();
		business.apagar(id);
	}

	public List<Carro> listarService() {

		CarroBusiness business = new CarroBusiness();
		return business.listar();

	}

	public Carro alterarService(Carro carro) {

		CarroBusiness business = new CarroBusiness();
		return business.alterar(carro);

	}

	public Carro buscarService(int id) {

		CarroBusiness business = new CarroBusiness();

		return business.buscar(id);

	}

	public List<Carro> pesquisarService(int id, String apelido) {

		CarroBusiness business = new CarroBusiness();

		return business.pesquisar(id, apelido);
	}
}
