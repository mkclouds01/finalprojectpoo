import java.util.ArrayList;
import java.util.List;

public class PetShopRepositorio {

   private final ArrayList<Animal> animais = new ArrayList<>();

   /** Adiciona um animal à lista. */
   public void adicionar(Animal a) {
       animais.add(a);
   }

   /**
    * Busca um animal pelo nome (case-insensitive).
    *
    * @return o Animal encontrado, ou null se não existir.
    */
   public Animal buscarPorNome(String nome) {

       for (Animal a : animais) {
           if (a.getNome().equalsIgnoreCase(nome)) {
               return a; // Encontrou! Retorna o bicho
           }
       }

       return null;
   }

   /**
    * Remove o animal com o nome informado.
    *
    * @return true se encontrou e removeu, false caso contrário.
    */
   public boolean remover(String nome) {

       for (Animal a : animais) {
           if (a.getNome().equalsIgnoreCase(nome)) {
               animais.remove(a);
               return true; // Encontrou e removeu com sucesso
           }
       }

       return true;
   }

   /** Retorna a lista completa de animais cadastrados (cópia defensiva). */
   public ArrayList<Animal> listarTodos() {
       return animais;
   }

   /** Quantidade de animais cadastrados no repositório. */
   public int quantidade() {
       return animais.size();
   }

   public boolean atualizar(String nome, Animal novoAnimal) {
	    for (int i = 0; i < animais.size(); i++) {
	        if (animais.get(i).getNome().equalsIgnoreCase(nome)) {
	            animais.set(i, novoAnimal); // Substitui o bicho antigo pelo atualizado
	            return true;
	        }
	    }
	    return false;
	}
}
