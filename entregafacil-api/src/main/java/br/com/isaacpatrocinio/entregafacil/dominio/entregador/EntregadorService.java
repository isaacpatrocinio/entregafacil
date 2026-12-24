package br.com.isaacpatrocinio.entregafacil.dominio.entregador;

import br.com.isaacpatrocinio.entregafacil.dominio.entregador.dto.EntregadorRequestDto;
import br.com.isaacpatrocinio.entregafacil.dominio.entregador.dto.EntregadorResponseDto;
import br.com.isaacpatrocinio.entregafacil.dominio.entregador.mapper.EntregadorMapper;
import br.com.isaacpatrocinio.entregafacil.dominio.entregador.model.StatusEntregador;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EntregadorService {

    private final EntregadorRepository repository;
    private final EntregadorMapper mapper;

    public EntregadorService(EntregadorRepository repository, EntregadorMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public EntregadorResponseDto criar(EntregadorRequestDto requestDto) {
        var entity = mapper.toEntity(requestDto);
        entity.setStatus(StatusEntregador.DISPONIVEL);
        repository.save(entity);
        return mapper.toResponseDto(entity);
    }

    @Transactional(readOnly = true)
    public Page<EntregadorResponseDto> obterTodos(Pageable pageable) {
        var listaEntity = repository.findAll(pageable);
        return listaEntity.map(mapper::toResponseDto);
    }
}
