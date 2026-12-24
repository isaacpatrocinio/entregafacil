package br.com.isaacpatrocinio.entregafacil.dominio.pedido;

import br.com.isaacpatrocinio.entregafacil.common.exceptions.ValidationException;
import br.com.isaacpatrocinio.entregafacil.common.validation.CampoInvalido;
import br.com.isaacpatrocinio.entregafacil.dominio.empresa.EmpresaRepository;
import br.com.isaacpatrocinio.entregafacil.dominio.pedido.dto.PedidoRequestDto;
import br.com.isaacpatrocinio.entregafacil.dominio.pedido.dto.PedidoResponseDto;
import br.com.isaacpatrocinio.entregafacil.dominio.pedido.mapper.PedidoMapper;
import br.com.isaacpatrocinio.entregafacil.dominio.pedido.model.PedidoEntity;
import br.com.isaacpatrocinio.entregafacil.dominio.pedido.model.StatusPedido;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final EmpresaRepository empresaRepository;
    private final PedidoMapper mapper;
    private final PedidoValidator validator;

    public PedidoService(
            PedidoRepository pedidoRepository,
            EmpresaRepository empresaRepository,
            PedidoMapper mapper,
            PedidoValidator validator
    ) {
        this.pedidoRepository = pedidoRepository;
        this.empresaRepository = empresaRepository;
        this.mapper = mapper;
        this.validator = validator;
    }

    public PedidoResponseDto criar(PedidoRequestDto requestDto) {
        var empresa = empresaRepository.findById(requestDto.empresaId())
                .orElseThrow(() -> new ValidationException(List.of(new CampoInvalido("empresaId", "A empresa com o id informado não existe."))));
        PedidoEntity entity = mapper.toEntity(requestDto);
        entity.setEmpresa(empresa);
        entity.setStatus(StatusPedido.RECEBIDO);
        entity.setCriadoEm(Instant.now());
        entity.setAtualizadoEm(entity.getCriadoEm());

        var result = validator.validar(entity);
        if (result.isInvalido()) {
            throw new ValidationException(result.getCamposInvalidos());
        }
        pedidoRepository.save(entity);

        return mapper.toResponseDto(entity);
    }

    @Transactional(readOnly = true)
    public Page<PedidoResponseDto> obterTodos(Pageable pageable) {
        return pedidoRepository.findAll(pageable)
                .map(mapper::toResponseDto);
    }
}
