package br.com.rpirez;

import static org.junit.Assert.assertNotNull;

import org.junit.Test;

import br.com.rpirez.dao.IProdutoDao;
import br.com.rpirez.dao.ProdutoDao;
import br.com.rpirez.domain.Produto;

public class ProdutoTest {
	
	private IProdutoDao produtoDao;

	public ProdutoTest() {
		produtoDao = new ProdutoDao();
	}
	
	@Test
	public void cadastrar() {
		Produto produto = new Produto();
		produto.setCodigo("a1");
		produto.setNome("TV");
		produtoDao.cadastrar(produto);
		
		assertNotNull(produto);
		assertNotNull(produto.getId());
	}
}
