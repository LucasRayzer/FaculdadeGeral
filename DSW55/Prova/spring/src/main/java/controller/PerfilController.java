package controller;

import entites.Perfil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import repository.PerfilRepository;

import java.util.List;

@RestController
@RequestMapping("/perfis")
public class PerfilController {

    private final PerfilRepository perfilRepository;

    @Autowired
    public PerfilController(PerfilRepository perfilRepository) {
        this.perfilRepository = perfilRepository;
    }

    // Endpoint para criar um novo perfil
    @PostMapping
    public Perfil criarPerfil(@RequestBody Perfil perfil) {
        return perfilRepository.save(perfil);
    }

    // Endpoint para recuperar um perfil por ID
    @GetMapping("/{id}")
    public Perfil recuperarPerfil(@PathVariable Long id) {
        return perfilRepository.findById(id).orElse(null);
    }

    // Endpoint para atualizar um perfil
    @PutMapping("/{id}")
    public Perfil atualizarPerfil(@PathVariable Long id, @RequestBody Perfil perfilAtualizado) {
        Perfil perfilExistente = perfilRepository.findById(id).orElse(null);

        if (perfilExistente != null) {
            perfilExistente.setNome(perfilAtualizado.getNome());
            perfilExistente.setDescricao(perfilAtualizado.getDescricao());
            perfilExistente.setDataNascimento(perfilAtualizado.getDataNascimento());
            perfilExistente.setCidade(perfilAtualizado.getCidade());
            perfilExistente.setOcupacao(perfilAtualizado.getOcupacao());
            perfilExistente.setInteresses(perfilAtualizado.getInteresses());

            return perfilRepository.save(perfilExistente);
        } else {
            return null; // Ou lançar uma exceção se o perfil não for encontrado
        }
    }

    // Endpoint para excluir um perfil por ID
    @DeleteMapping("/{id}")
    public void excluirPerfil(@PathVariable Long id) {
        perfilRepository.deleteById(id);
    }

    // Endpoint para listar todos os perfis
    @GetMapping
    public List<Perfil> listarPerfis() {
        return perfilRepository.findAll();
    }
}
