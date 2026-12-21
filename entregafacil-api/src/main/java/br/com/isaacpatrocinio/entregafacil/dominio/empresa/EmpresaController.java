package br.com.isaacpatrocinio.entregafacil.dominio.empresa;

import br.com.isaacpatrocinio.entregafacil.dominio.empresa.dto.EmpresaRequestDto;
import br.com.isaacpatrocinio.entregafacil.dominio.empresa.dto.EmpresaResponseDto;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping(value = "/empresas")
@RestController
public class EmpresaController {

    private final EmpresaService service;

    public EmpresaController(EmpresaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<EmpresaResponseDto> criar(@RequestBody @Valid EmpresaRequestDto empresaRequestDto) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.criar(empresaRequestDto));
    }

    @GetMapping
    public ResponseEntity<PagedModel<EmpresaResponseDto>> obterTodos(
            @PageableDefault(size = 10, sort = "nome") Pageable pageable
    ) {
        return ResponseEntity.ok(new PagedModel<>(service.obterTodos(pageable)));
    }
}