package br.com.tutorial.conexao_mysql.controller;

import br.com.tutorial.conexao_mysql.model.Usuario;
import br.com.tutorial.conexao_mysql.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class HomeController {
    // 1. Injeta o repositório para podermos usá-lo
    @Autowired
    private UsuarioRepository usuarioRepository;

    /**
     * <<< MUDANÇA: O MÉTODO index() FOI MODIFICADO >>>
     *
     * Agora ele é responsável por Listar Todos E Listar por Nome (Busca).
     *
     * @param model O "baú" para enviar dados para o HTML.
     * @param nomeBusca @RequestParam captura o parâmetro 'nome' da URL (ex: /?nome=Ana)
     * 'required = false' significa que, se o parâmetro não vier,
     * a variável 'nomeBusca' será 'null' (e não dará erro).
     */
    @GetMapping("/")
    public String index(
            Model model,
            @RequestParam(value = "nome", required = false) String nomeBusca
    ) {
        List<Usuario> usuarios;
// <<< MUDANÇA: Adicionamos a lógica da busca >>>
        if (nomeBusca != null && !nomeBusca.isEmpty()) {
// Se um 'nomeBusca' foi enviado, usamos o novo método do repositório
            usuarios = usuarioRepository.findByNomeContaining(nomeBusca);
        } else {
// Senão, usamos o método antigo para buscar todos
            usuarios = usuarioRepository.findAll();
        }
// Envia a lista (completa ou filtrada) para o HTML
        model.addAttribute("usuarios", usuarios);
// <<< MUDANÇA: Envia o termo de busca de volta >>>
// Isso é para que o campo de busca no HTML continue preenchido
// com o que o usuário digitou.
        model.addAttribute("nomeBusca", nomeBusca);

        return "index";
    }
    /**
     * O MÉTODO salvar() CONTINUA IGUAL
     * (Recebe os dados do formulário de cadastro)
     */
    @PostMapping("/salvar")
    public String salvar(
            @RequestParam("nome") String nome,
            @RequestParam("email") String email
    ) {
        Usuario novoUsuario = new Usuario(nome, email);
        usuarioRepository.save(novoUsuario);
        return "redirect:/";
    }
    /**
     * <<< MUDANÇA: NOVO MÉTODO ADICIONADO PARA EXCLUIR >>>
     *
     * @GetMapping("/excluir/{id}")
     * Mapeia requisições GET para URLs como /excluir/1, /excluir/2, etc.
     *
     * @param id @PathVariable captura o valor dinâmico {id} da URL
     * e o injeta na variável 'id' do método.
     */
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Integer id) {
// Usa o método 'deleteById' (que o JpaRepository nos dá de graça)
// para remover o usuário do banco.
        usuarioRepository.deleteById(id);
// Redireciona para a página principal (/) para atualizar a lista.
        return "redirect:/";
    }
}