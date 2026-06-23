public class Gato extends Animal {
   boolean arranhaMoveis;
   private static int totalGatos;
   public Gato(String nome, int idade) {
       super(nome, idade);
       totalGatos++;
   }
   public static int getTotalGatos() {
       return totalGatos;
   }
   //=========================================================================================================================
   @Override
   public void emitirSom() {
       System.out.println("O gato fala: MIAU!");
   }
   @Override
   public String exibirDados() {
       StringBuilder sb = new StringBuilder();
     
       sb.append("---------------------------------\n");
     
       sb.append("Nome: ").append(this.nome).append("\n");
       sb.append("Idade: ").append(this.idade).append(" anos\n");
    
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
}