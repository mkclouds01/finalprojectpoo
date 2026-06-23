public class Cachorro extends Animal implements AtendivelNoEstetica {

   private String raca;
   private static int totalCachorros;
   public Cachorro(String nome, int idade, String raca) {
       super(nome, idade);
       this.raca = raca;
       totalCachorros++;
   }
   public static int getTotalCachorros() {
       return totalCachorros;
   }
   // =========================================================================================================================
   @Override
   public void darBanho() {
       System.out.println("O " + this.nome + " tomou banho.");
   }
   @Override
   public void cortarUnhas() {
       System.out.println("O " + this.nome + " cortou as unhas.");
       System.out.println("--------------------------\n");
   }

   //==========================================================================================================================
   public String getRaca() {
       return this.raca;
   }
   //
   public void setRaca(String raca) {
       if (raca != null) {
           this.raca = raca;
       } else {
           this.raca = "Indefinida";
       }
   }
   //=========================================================================================================================
   @Override
   public void emitirSom() {
       System.out.println("O cachorro fala: AU AU!");
   }

 //----------------------------------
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
   
//   public String exibirDados() {
//      // System.out.println("---------------");
//       //System.out.println("Animal: Cachorro");
//       System.out.printf("Nome: %s\n", this.nome);
//       System.out.printf("Idade: %d\n", this.idade);
//       String status = this.faminto ? "Sim" : "Não";
//       System.out.printf("Está faminto? %s\n", status);
//       System.out.printf("Raça: %s\n", this.raca);
//       if (this.dono != null) {
//           this.dono.exibirInformacoes();
//       } else {
//           System.out.println("\nUsuário Inexistente");
//       }
//       System.out.println("---------------\n");
//       return status;
//   }

}
