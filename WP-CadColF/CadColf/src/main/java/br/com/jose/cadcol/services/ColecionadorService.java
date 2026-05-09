package br.com.jose.cadcol.services;

import java.util.List;

import br.com.jose.cadcol.business.ColecionadorBusiness;
import br.com.jose.cadcol.domain.Colecionador;

public class ColecionadorService {
	public Colecionador adicionarService(Colecionador colecionador) {

		ColecionadorBusiness business = new ColecionadorBusiness();

		return business.adicionar(colecionador);
	}

	public void apagarService(String cpf) {

		ColecionadorBusiness business = new ColecionadorBusiness();
		business.apagar(cpf);
	}

	public List<Colecionador> listarService() {

		ColecionadorBusiness business = new ColecionadorBusiness();
		return business.listar();

	}

	public Colecionador alterarService(Colecionador colecionador) {

		ColecionadorBusiness business = new ColecionadorBusiness();
		return business.alterar(colecionador);

	}

	public Colecionador buscarService(String cpf) {

		ColecionadorBusiness business = new ColecionadorBusiness();

		return business.buscar(cpf);

	}

	public List<Colecionador> pesquisarService(String cpf, String nome) {

		ColecionadorBusiness business = new ColecionadorBusiness();

		return business.pesquisar(cpf, nome);
	}
}
