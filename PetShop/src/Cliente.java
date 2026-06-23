public class Cliente {
	private String nome;
	private String telefone;

	Cliente(String nome, String telefone) {
		this.nome = nome;
		this.telefone = telefone;
	}
// =======================================================================================================
	public String getNome() {
		return this.nome;
	}
	public void setNome(String nome) {
		if (nome != null) {
			this.nome = nome;
		} else {
			System.out.println("Erro .Um nome deve ser definido.");
		}
	}
	public String getTelefone() {
		return this.telefone;
	}
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}
//=========================================================================================================
	public void exibirInformacoes() {
		System.out.println("\nNome do cliente: " + getNome() + ".\nTelefone do cliente: " + getTelefone());
	}
}