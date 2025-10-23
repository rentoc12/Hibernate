import static org.junit.Assert.assertNotNull;

import org.junit.Test;

import dao.IProdutoDao;
import dao.ProdutoDao;
import domain.Produto;

public class ProdutoTest {
	
	private IProdutoDao produtoDao;
	
	public ProdutoTest() {
		produtoDao = new ProdutoDao();
	}
	
	@Test
	public void cadastrar() {
		Produto produto = new Produto();
		produto.setCodigo("2025");
		produto.setNome("Javascript");
		produto.setPreco(500D);
		produto.setQuantidade(20D);
		produto = produtoDao.cadastrar(produto);
		
		assertNotNull(produto);
		assertNotNull(produto.getId());
	}
}
