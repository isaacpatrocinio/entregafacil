package br.com.isaacpatrocinio.entregafacil.dominio.empresa;

import br.com.isaacpatrocinio.entregafacil.common.exceptions.ValidationException;
import br.com.isaacpatrocinio.entregafacil.common.validation.ValidationResult;
import br.com.isaacpatrocinio.entregafacil.dominio.empresa.dto.EmpresaRequestDto;
import br.com.isaacpatrocinio.entregafacil.dominio.empresa.dto.EmpresaResponseDto;
import br.com.isaacpatrocinio.entregafacil.dominio.empresa.mapper.EmpresaMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmpresaService {

    private final EmpresaRepository repository;
    private final EmpresaMapper mapper;
    private final EmpresaValidator validator;

    public EmpresaService(
            EmpresaRepository repository,
            EmpresaMapper mapper,
            EmpresaValidator validator
    ) {
        this.repository = repository;
        this.mapper = mapper;
        this.validator = validator;
    }

    public EmpresaResponseDto criar(EmpresaRequestDto requestDto) {
        var entity = mapper.toEntity(requestDto);
        ValidationResult result = validator.validar(entity);
        if(result.isInvalido()) {
            throw new ValidationException(result.getCamposInvalidos());
        }
        repository.save(entity);
        return mapper.toResponseDto(entity);
    }

    @Transactional(readOnly = true)
    public Page<EmpresaResponseDto> obterTodos(Pageable pageable) {
        var listaEntity = repository.findAll(pageable);
        return listaEntity.map(mapper::toResponseDto);
    }
}
