import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class TelaPetShop extends JFrame {

   private final PetShopRepositorio repositorio = new PetShopRepositorio();

   // ── Campos do formulário ───────────────────────────────
   private final JTextField campNome = new JTextField(10);
   private final JTextField campRaca = new JTextField(10);
   private final JTextField campIdade = new JTextField(10);
   private final JTextField campTutor = new JTextField(10);
   private final JTextField campTelefone = new JTextField(10);

   // ── Área de resultado ──────────────────────────────────
   private final JTextArea areaResultado = new JTextArea(12, 50);

   // ── Botões ─────────────────────────────────────────────
   private final JButton btnCadastrar = new JButton("Cadastrar");
   private final JButton btnBuscar = new JButton("Buscar");
   private final JButton btnAtualizar = new JButton("Atualizar");
   private final JButton btnRemover = new JButton("Remover");
   private final JButton btnListarTodos = new JButton("Listar Todos");

   // ── Construtor ─────────────────────────────────────────
   public TelaPetShop() {
       super("Pet Shop — Gerenciador de Animais");
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

       // O JFrame usa BorderLayout por padrão
       setLayout(new BorderLayout(8, 8));

       add(criarPainelFormulario(), BorderLayout.NORTH);
       add(criarAreaResultado(), BorderLayout.CENTER);
       add(criarPainelBotoes(), BorderLayout.SOUTH);

       configurarListeners();

       setSize(900, 600);
       pack();
       setLocationRelativeTo(null); // centraliza na tela

       setVisible(true);
   }

   // ── Painel Norte: formulário ───────────────────────────
   private JPanel criarPainelFormulario() {
       JPanel painel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
       painel.setBorder(BorderFactory.createTitledBorder("Dados do Pet e Tutor"));


       painel.add(new JLabel("Nome:"));
       painel.add(campNome);
       painel.add(new JLabel("Raça:"));
       painel.add(campRaca);
       painel.add(new JLabel("Idade:"));
       painel.add(campIdade);
       painel.add(new JLabel("Tutor:"));
       painel.add(campTutor);
       painel.add(new JLabel("Telefone:"));
       painel.add(campTelefone);
       return painel;
   }

   // ── Centro: área de texto com scroll ──────────────────
   private JScrollPane criarAreaResultado() {
       areaResultado.setEditable(false);
       areaResultado.setFont(new Font("Monospaced", Font.PLAIN, 13));
       areaResultado.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
       exibirTexto("Bem-vindo ao sistema do Pet Shop!\n"
               + "Preencha os campos acima e use os botões para gerenciar os pets.\n");
       return new JScrollPane(areaResultado);
   }

   // ── Painel Sul: botões ─────────────────────────────────
   private JPanel criarPainelBotoes() {
       JPanel painel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
       painel.add(btnCadastrar);
       painel.add(btnBuscar);
       painel.add(btnAtualizar);
       painel.add(btnRemover);
       painel.add(btnListarTodos);
       return painel;
   }

   // ── ActionListeners ────────────────────────────────────
   private void configurarListeners() {

       // ---- CADASTRAR ----
       btnCadastrar.addActionListener(new ActionListener() {
           public void actionPerformed(ActionEvent e) {
               String nome = campNome.getText().trim();
               String raca = campRaca.getText().trim();
               String idadeTexto = campIdade.getText().trim();
               String nomeTutor = campTutor.getText().trim();

               if (nome.isEmpty()) {
                   exibirTexto("ERRO: O campo Nome é obrigatório.");
                   return;
               }
               if (raca.isEmpty())
                   raca = "Indefinida";

               int idade = 0;
               if (!idadeTexto.isEmpty()) {
                   try {
                       idade = Integer.parseInt(idadeTexto);
                   } catch (NumberFormatException ex) {
                       exibirTexto("ERRO: A idade deve ser um número válido.");
                       return;
                   }
               }

               Cachorro novo = new Cachorro(nome, idade, raca);
               if (!nomeTutor.isEmpty()) {
                   novo.setDono(new Cliente(nomeTutor, campTelefone.getText().trim()));
               }
               
               Gato novo1 = new Gato(nome, idade);
               if (!nomeTutor.isEmpty()) {
                   novo1.setDono(new Cliente(nomeTutor, campTelefone.getText().trim()));
               }

               repositorio.adicionar(novo);
               exibirTexto("Pet cadastrado com sucesso!\n\n" + novo.exibirDados());
               limparCampos();
           }
       });


       btnBuscar.addActionListener(new ActionListener() {
           @Override
           public void actionPerformed(ActionEvent e) {
        	   String nomeBusca = campNome.getText().trim();
               if (nomeBusca.isEmpty()) {
                   exibirTexto("Digite o nome do pet no campo 'Nome' para buscar.");
                   return;
               }
               Animal encontrado = repositorio.buscarPorNome(nomeBusca);
               if (encontrado != null) {
                   exibirTexto("Pet Encontrado:\n\n" + encontrado.exibirDados());
               } else {
                   exibirTexto("Nenhum pet encontrado com o nome: " + nomeBusca);
                   
               }

           }
       });
       //---------------------------------------------------------------------------------------------------------

       btnAtualizar.addActionListener(new ActionListener() {
    	    @Override
    	    public void actionPerformed(ActionEvent e) {
    	        String nomeBusca = campNome.getText().trim();
    	        if (nomeBusca.isEmpty()) {
    	            exibirTexto("Digite o nome do pet que deseja atualizar no campo 'Nome'.");
    	            return;
    	        }
    	        
    	        // Pega os novos dados das caixas de texto
    	        String novaRaca = campRaca.getText().trim();
    	        int novaIdade = Integer.parseInt(campIdade.getText().trim());
    	        
    	        Cachorro atualizado = new Cachorro(nomeBusca, novaIdade, novaRaca);
    	        boolean sucesso = repositorio.atualizar(nomeBusca, atualizado);
    	        
    	        if (sucesso) {
    	            exibirTexto("Dados do pet '" + nomeBusca + "' atualizados com sucesso!");
    	        } else {
    	            exibirTexto("Pet não encontrado para atualização.");
    	        }
    	    }
    	});

       //----------------------------------------------------------------------------------------------------

       btnRemover.addActionListener(new ActionListener() {
           @Override
           public void actionPerformed(ActionEvent e) {
        	   String nomeRemover = campNome.getText().trim();
               if (nomeRemover.isEmpty()) {
                   exibirTexto("Digite o nome do pet no campo 'Nome' para remover.");
                   return;
               }
               
               boolean removeu = repositorio.remover(nomeRemover);
               if (removeu) {
                   exibirTexto("Pet '" + nomeRemover + "' removido com sucesso!");
                   limparCampos();
               } else {
                   exibirTexto("Não foi possível remover: pet '" + nomeRemover + "' não encontrado.");
               }

           }
       });
//------------------------------------------------------------------------------------------------------       
       

       btnListarTodos.addActionListener(new ActionListener() {
           @Override
           public void actionPerformed(ActionEvent e) {
        	   ArrayList<Animal> lista = repositorio.listarTodos();
               if (lista.isEmpty()) {
                   exibirTexto("Nenhum pet cadastrado no sistema até o momento.");
                   return;
               }
               
               StringBuilder sb = new StringBuilder("=== LISTA DE PETS CADASTRADOS ===\n\n");
               for (Animal a : lista) {
                   sb.append(a.exibirDados()).append("\n");
               }
               exibirTexto(sb.toString());

           }
       });

   }

   // ── Métodos auxiliares ─────────────────────────────────

   /** Exibe texto na área de resultado, substituindo o conteúdo anterior. */
   private void exibirTexto(String texto) {
       areaResultado.setText(texto);
   }

   /** Limpa todos os campos do formulário. */
   private void limparCampos() {
       campNome.setText("");
       campRaca.setText("");
       campIdade.setText("");
       campTutor.setText("");
       campTelefone.setText("");
       campNome.requestFocus();
   }

}
