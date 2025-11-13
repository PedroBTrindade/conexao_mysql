package br.com.tutorial.conexao_mysql.repository;

import br.com.tutorial.conexao_mysql.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List; // <<< MUDANÇA: Importação necessária para o List
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    // O JpaRepository já nos dá:
// save()
// findAll()
// findById()
// deleteById()
// ...e outros.
// <<< MUDANÇA: Novo método adicionado >>>
//
// Esta é a "mágica" do Spring Data JPA. Ao declarar um método
// chamado "findByNomeContaining", o Spring automaticamente cria
// a consulta SQL "SELECT * FROM usuarios WHERE nome LIKE '%termo_buscado%'"
//
// findBy... -> Inicia a consulta
// ...Nome... -> Filtra pelo atributo "nome" da classe Usuario
// ...Containing -> Corresponde ao "LIKE" do SQL
//
    List<Usuario> findByNomeContaining(String nome);
}