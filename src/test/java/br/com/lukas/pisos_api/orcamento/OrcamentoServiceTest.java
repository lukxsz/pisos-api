package br.com.lukas.pisos_api.orcamento;

import br.com.lukas.pisos_api.preco.Preco;
import br.com.lukas.pisos_api.preco.PrecoRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class OrcamentoServiceTest {

    @Mock
    private OrcamentoRepository orcamentoRepository;

    @Mock
    private PrecoRepository precoRepository;

    @InjectMocks
    private OrcamentoService orcamentoService;


    @Test
    void deveCalcularValorOrcamentoCorretamente(){
        OrcamentoRequestDTO orcamentoRequestDTO = new OrcamentoRequestDTO(
                "lukas",
                "111111",
                "rua2",
                Orcamento.Servico.RASPAGEM,
                50.0f,
                Orcamento.Produto.BONA
        );

        Mockito.when(precoRepository.findById(1L)).thenReturn(Optional.of(new Preco()));
        Mockito.when(orcamentoRepository.save(Mockito.any())).thenAnswer(i -> i.getArgument(0));

       OrcamentoResponseDTO resultado = orcamentoService.criarOrcamento(orcamentoRequestDTO);
       Double valorEsperado = 2000.0;
       Double valorResultado = resultado.valor().doubleValue();
       Assertions.assertEquals(valorEsperado, valorResultado);

    }

    @Test
    void deveCalcularOrcamentoSemProduto(){
        OrcamentoRequestDTO dados = new OrcamentoRequestDTO(
                "Maria",
                "11199999",
                "rua A",
                Orcamento.Servico.COLOCACAO,
                10.0f,
                Orcamento.Produto.NENHUM
        );

        Mockito.when(precoRepository.findById(1L)).thenReturn(Optional.of(new Preco()));
        Mockito.when(orcamentoRepository.save(Mockito.any())).thenAnswer(i -> i.getArgument(0));

        OrcamentoResponseDTO resultado = orcamentoService.criarOrcamento(dados);
        BigDecimal valorEsperado = BigDecimal.valueOf(110.0);
        BigDecimal valorResultado = resultado.valor();
        Assertions.assertEquals(valorEsperado, valorResultado);
    }

    @Test
    void deveMudarDataDoOrcamento() {
        //arrange
        OrcamentosDatasDTO dados = new OrcamentosDatasDTO(

                LocalDate.of(2000, 4, 1),
                LocalDate.of(1994, 8, 2),
                LocalDate.of(2010, 1, 3)

        );

        Mockito.when(orcamentoRepository.findById(1L)).thenReturn(Optional.of(new Orcamento()));
        Mockito.when(orcamentoRepository.save(Mockito.any())).thenAnswer(i -> i.getArgument(0));

        //act
        Orcamento resultado = orcamentoService.atualizarDatas(1L, dados);

        //assert
        LocalDate dataEsperada = LocalDate.of(2000, 4, 1);
        LocalDate dataRecebida = resultado.getDataVisita();
        Assertions.assertEquals(dataEsperada, dataRecebida);

        dataEsperada = LocalDate.of(1994, 8, 2);
        dataRecebida = resultado.getDataInicio();
        Assertions.assertEquals(dataEsperada, dataRecebida);

        dataEsperada = LocalDate.of(2010, 1, 3);
        dataRecebida = resultado.getDataFinalizacao();
        Assertions.assertEquals(dataEsperada, dataRecebida);


    }
}