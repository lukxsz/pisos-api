package br.com.lukas.pisos_api.orcamento;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/orcamentos")
public class OrcamentoController {
    private final OrcamentoService orcamentoService;

    public OrcamentoController(OrcamentoService orcamentoService) {
        this.orcamentoService = orcamentoService;
    }

    @GetMapping
    public List<Orcamento> listar(){
       return orcamentoService.listarOrcamentos();
    }

    @PostMapping
    public OrcamentoResponseDTO criar(@RequestBody @Valid OrcamentoRequestDTO dados){
        return orcamentoService.criarOrcamento(dados);
    }

    @PatchMapping("/{id}/responsavel")
    public Orcamento responsavel(
            @PathVariable Long id,
            @RequestBody OrcamentoResponsavelDTO responsavel
    ){
        return orcamentoService.adicionarResponsavelObra(id, responsavel);
    }

    @PatchMapping("/{id}/status")
    public Orcamento atualizarStatus(
            @PathVariable Long id,
            @RequestParam Orcamento.StatusOrcamento novoStatus
    ){
        return orcamentoService.atualizarStatus(id, novoStatus);
    }

    @PatchMapping("/{id}/datas")
    public Orcamento atualizarDatas(
            @PathVariable Long id,
            @RequestBody OrcamentosDatasDTO datas
    ){
        return orcamentoService.atualizarDatas(id, datas);
    }

    @GetMapping("/{id}")
    public Orcamento busca(
            @PathVariable Long id
    ){
        return orcamentoService.buscarOrcamento(id);
    }

    @DeleteMapping("/{id}")
    public void deleta(
            @PathVariable Long id
    ){
        orcamentoService.deletarOrcamento(id);
    }
}
