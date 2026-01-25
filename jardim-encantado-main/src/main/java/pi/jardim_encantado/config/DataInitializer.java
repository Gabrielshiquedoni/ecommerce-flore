package pi.jardim_encantado.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import pi.jardim_encantado.model.Produto;
import pi.jardim_encantado.model.Usuario;
import pi.jardim_encantado.repository.ProdutoRepository;
import pi.jardim_encantado.repository.UsuarioRepository;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Optional;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Override
    public void run(String... args) throws Exception {
        // --- 1. GARANTE O ADMIN ---
        Optional<Usuario> adminExistente = usuarioRepository.findByEmail("admin@jardim.com");
        if (adminExistente.isEmpty()) {
            Usuario admin = new Usuario();
            admin.setNome("Administrador");
            admin.setEmail("admin@jardim.com");
            admin.setSenha("1234");
            admin.setTelefone("000000000");
            admin.setAdmin(true);
            usuarioRepository.save(admin);
            System.out.println("--- ADMIN CRIADO ---");
        }

        // --- 2. POPULA O JARDIM COM PRODUTOS ---
        if (produtoRepository.count() == 0) {
            System.out.println("--- POPULANDO O JARDIM... ---");
            // =================================================================================
            // 1. CATEGORIA: HOME (pagina="home")       
            // Home - Promoções (3 itens)
            Produto h_prom1 = criarProduto("Buquê do Dia", "Oferta relâmpago.", "89.90", 5, "images/img_flores/buque0.jpeg", "home", "promocoes");
            Produto h_prom2 = criarProduto("Vaso Promocional", "Preço especial.", "39.90", 4, "images/img_flores/muda1.jpeg", "home", "promocoes");
            Produto h_prom3 = criarProduto("Kit doces Simples", "Para começar bem.", "150.00", 5, "images/img_flores/kit1.jpeg", "home", "promocoes");

            // Home - Mais Vendidos (3 itens)
            Produto h_mais1 = criarProduto("Rosas pretas", "O clássico mais amado.", "180.00", 5, "images/img_flores/buque1.jpeg", "home", "mais_vendidos");
            Produto h_mais2 = criarProduto("Buquê de Tulipas", "Sucesso de vendas.", "140.50", 5, "images/img_flores/tulipa.jpg", "home", "mais_vendidos");
            Produto h_mais3 = criarProduto("Buquê Romântica", "O preferido dos casais.", "320.00", 5, "images/img_flores/kit2.jpeg", "home", "mais_vendidos");


            // =================================================================================
            // 2. CATEGORIA: BUQUÊS (pagina="buques")
            // =================================================================================

            // Novidades
            Produto b_nov1 = criarProduto("Buquê Primavera", "Mix colorido.", "120.00", 5, "images/img_flores/buque0.jpeg", "buques", "novidades");
            Produto b_nov2 = criarProduto("buquê de rosas", "Clássico amor.", "150.00", 5, "images/img_flores/buquerosa.jpeg", "buques", "novidades");
            Produto b_nov3 = criarProduto("Buquê do Campo", "Flores silvestres.", "110.00", 4, "images/img_flores/rosa2.jpeg", "buques", "novidades");

            // Promoções
            Produto b_prom1 = criarProduto("Rosas da Paixão", "12 rosas.", "180.00", 4, "images/img_flores/buque1.jpeg", "buques", "promocoes");
            Produto b_prom2 = criarProduto("Buquê Carinho", "Delicado e suave.", "99.90", 5, "images/img_flores/rosa3.jpeg", "buques", "promocoes");
            Produto b_prom3 = criarProduto("Jardim Secreto", "Misterioso.", "130.00", 4, "images/img_flores/rosa4.jpeg", "buques", "promocoes");

            // Frete Grátis
            Produto b_frete1 = criarProduto("Buquê de Tulipas", "Elegância.", "140.50", 5, "images/img_flores/tulipa.jpg", "buques", "frete_gratis");
            Produto b_frete2 = criarProduto("Rosas Azuis", "Paz e união.", "160.00", 5, "images/img_flores/rosa6.jpeg", "buques", "frete_gratis");
            Produto b_frete3 = criarProduto("Mix de Flores", "Alegria total.", "125.00", 5, "images/img_flores/rosa7.jpeg", "buques", "frete_gratis");


            // =================================================================================
            // 3. CATEGORIA: MUDAS (pagina="mudas")
            // =================================================================================

            // Novidades
            Produto m_nov1 = criarProduto("Muda de Orquídea", "Rara beleza.", "45.90", 5, "images/img_flores/muda1.jpeg", "mudas", "novidades");
            Produto m_nov2 = criarProduto("Muda de Rosas", "Folhagem densa.", "35.00", 4, "images/img_flores/muda4.jpeg", "mudas", "novidades");
            Produto m_nov3 = criarProduto("Muda da primavera", "Pequena notável.", "12.00", 5, "images/img_flores/muda5.jpeg", "mudas", "novidades");

            // Promoções
            Produto m_prom1 = criarProduto("Muda de cerâmica diversos", "Temperos.", "29.90", 5, "images/img_flores/muda2.jpeg", "mudas", "promocoes");
            Produto m_prom2 = criarProduto("Muda de cerâmica amarela", "Ardida.", "18.00", 4, "images/img_flores/muda6.jpeg", "mudas", "promocoes");
            Produto m_prom3 = criarProduto("Muda flores da colheita", "Frescor.", "15.00", 5, "images/img_flores/muda7.jpeg", "mudas", "promocoes");

            // Frete Grátis
            Produto m_frete1 = criarProduto("Muda de rosas", "Fácil cuidar.", "15.00", 4, "images/img_flores/muda3.jpeg", "mudas", "frete_gratis");
            Produto m_frete2 = criarProduto("Muda do outono", "Resistente.", "20.00", 5, "images/img_flores/muda8.jpeg", "mudas", "frete_gratis");
            Produto m_frete3 = criarProduto("Muda de brilhante rosada", "Aroma.", "14.00", 5, "images/img_flores/muda9.jpg", "mudas", "frete_gratis");


            // =================================================================================
            // 4. CATEGORIA: CONJUNTOS (pagina="conjuntos")
            // =================================================================================

            // Novidades
            Produto c_nov1 = criarProduto("Cesta de doces", "Completa.", "250.00", 5, "images/img_flores/kit1.jpeg", "conjuntos", "novidades");
            Produto c_nov2 = criarProduto("Kit Chá da Tarde", "Relaxante.", "180.00", 4, "images/img_flores/kit4.jpeg", "conjuntos", "novidades");
            Produto c_nov3 = criarProduto("Buquê de doces", "Saudável.", "120.00", 5, "images/img_flores/kit5.jpg", "conjuntos", "novidades");

            // Promoções
            Produto c_prom1 = criarProduto("Kit Romântico", "Vinho e flores.", "320.00", 5, "images/img_flores/kit2.jpeg", "conjuntos", "promocoes");
            Produto c_prom2 = criarProduto("Presente Especial", "Surpreenda.", "210.00", 4, "images/img_flores/kit6.webp", "conjuntos", "promocoes");
            Produto c_prom3 = criarProduto("Kit marshmallows", "Bem-estar.", "280.00", 5, "images/img_flores/kit7.jpg", "conjuntos", "promocoes");

            // Frete Grátis
            Produto c_frete1 = criarProduto("Presente Aniversário", "Pelúcia.", "199.90", 5, "images/img_flores/kit3.jpeg", "conjuntos", "frete_gratis");
            Produto c_frete2 = criarProduto("kit BK", "Misteriosa.", "150.00", 4, "images/img_flores/kit8.jpeg", "conjuntos", "frete_gratis");
            Produto c_frete3 = criarProduto("Kit Premium", "Luxo.", "450.00", 5, "images/img_flores/kit9.jpg", "conjuntos", "frete_gratis");

            // Salva todos os 33 produtos
            produtoRepository.saveAll(Arrays.asList(
                h_prom1, h_prom2, h_prom3, h_mais1, h_mais2, h_mais3, // 6 da Home
                b_nov1, b_nov2, b_nov3, b_prom1, b_prom2, b_prom3, b_frete1, b_frete2, b_frete3, // 9 Buquês
                m_nov1, m_nov2, m_nov3, m_prom1, m_prom2, m_prom3, m_frete1, m_frete2, m_frete3, // 9 Mudas
                c_nov1, c_nov2, c_nov3, c_prom1, c_prom2, c_prom3, c_frete1, c_frete2, c_frete3  // 9 Conjuntos
            ));

            System.out.println("--- 33 PRODUTOS PLANTADOS COM SUCESSO (INCLUINDO HOME) ---");
        }
    }

    private Produto criarProduto(String nome, String desc, String preco, int aval, String img, String pag, String sec) {
        Produto p = new Produto();
        p.setNome(nome);
        p.setDescricao(desc);
        p.setPreco(new BigDecimal(preco));
        p.setAvaliacao(aval);
        p.setImagemUrl(img);
        p.setPagina(pag);
        p.setSecao(sec);
        return p;
    }
}