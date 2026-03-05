package br.com.rpirez;

import static org.junit.Assert.assertNotNull;

import java.time.Instant;

import org.junit.Test;

import br.com.rpirez.dao.IMatriculaDao;
import br.com.rpirez.dao.MatriculaDao;
import br.com.rpirez.domain.Matricula;

public class MatriculaTest {

	private IMatriculaDao matriculaDao;
	
	public MatriculaTest() {
		matriculaDao = new MatriculaDao();
	}
	
	@Test
	public void cadastrar() {
		Matricula mat = new Matricula();
		mat.setCodigo("A1");
		mat.setDataMAtricula(Instant.now());
		mat.setStatus("Ativa");
		mat.setValor(2000d);
		matriculaDao.cadastrar(mat);
		
		assertNotNull(mat);
		assertNotNull(mat.getId());
	}
}
