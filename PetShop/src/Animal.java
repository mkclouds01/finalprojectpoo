public abstract class Animal {

   protected String nome;
   protected int idade;
   protected boolean faminto = true;
   protected Cliente dono;
   protected static int totalAnimais;
   protected String raca;
   
   public Animal(String nome, int idade) {
       this.nome = nome;
       this.idade = idade;
       totalAnimais++;
   }

//========================================================================================

   public String getNome() {
       return this.nome;
   }
   public void setNome(String nome) {
       if (nome != null) {
           this.nome = nome;
       } else {
           System.out.println("(Erro): Um nome deve ser definido.");
       }
   }
//----------------------------------------------------------------------------------------
   public String getRaca() {
       return this.raca;
   }
   public void setRaca(String raca) {
       //if (raca != null) {
           this.raca = raca;
      // } else {
       //    System.out.println("(Erro): Uma raca deve ser definido.");
     //  }
   }
   
//----------------------------------------------------------------------------------------

   public int getIdade() {
       return this.idade;
   }
   public void setIdade(int idade) {
       if (idade >= 0) {
           this.idade = idade;
       } else {
           System.out.println("(Erro): Uma idade válida deve ser definida.");
       }
   }

//-----------------------------------------------------------------------------------------

   public Cliente getDono() {
       return this.dono;
   }
   public void setDono(Cliente dono) {
       this.dono = dono;
   }

   //========================================================================================
   public void comer() {
       if (faminto) {
           faminto = false;
           System.out.println("O " + nome + " comeu!");
       } else {
           System.out.printf("O %s já está satisfeito.", nome);
       }
   }

//-----------------------------------------------------------------------------------------

   public String exibirDados() {
       StringBuilder sb = new StringBuilder();
     
       sb.append("---------------------------------\n");
     
       sb.append("Nome: ").append(this.nome).append("\n");
       sb.append("Idade: ").append(this.idade).append(" anos\n");
       sb.append("raca: ").append(this.raca).append("\n");
       sb.append("Está faminto? ").append(this.faminto ? "Sim" : "Não").append("\n");
       if (this.dono != null) {
           //this.dono.exibirInformacoes();
    	   sb.append("Tutor: ").append(this.dono.getNome()).append("\n");
       } else {
           //System.out.println("\nUsuário Inexistente");
    	   sb.append("Tutor: Não informado\n");
       }
       sb.append("---------------\n");
       return sb.toString();
   }

//-------------------------------------------------------------------------------------------

   public abstract void emitirSom();

}
