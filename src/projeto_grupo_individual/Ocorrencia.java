/**
 * 
 */
package projeto_grupo_individual;
import java.util.ArrayList;
import java.time.LocalDate;
/**
 * 
 */
public class Ocorrencia {
	private String titulo;
	private String descricao;
	private String estado;
	private LocalDate data_inicial;
	private LocalDate data_final;
	private String localizacao;
	private int nivel;
	private ArrayList<Utilizador> utilizadores;
	private ArrayList<Categoria> categorias;
	public String getTitulo() {
		return titulo;
	}
	public String getDescricao() {
		return descricao;
	}
	public String getEstado() {
		return estado;
	}
	
	public LocalDate getData_inicial() {
		return data_inicial;
	}
	public LocalDate getData_final() {
		return data_final;
	}
	public String getLocalizacao() {
		return localizacao;
	}
	public int getNivel() {
		return nivel;
	}
	
	public Ocorrencia(String titulo, String descricao, String estado, LocalDate data_inicial, LocalDate data_final,
			String localizacao, int nivel) {
		this.titulo = titulo;
		this.descricao = descricao;
		this.estado = estado;
		this.data_inicial = data_inicial;
		this.data_final = data_final;
		this.localizacao = localizacao;
		this.nivel = nivel;
		this.utilizadores = new ArrayList<Utilizador>();;
		this.categorias = new ArrayList<Categoria>();
	}
	
}
