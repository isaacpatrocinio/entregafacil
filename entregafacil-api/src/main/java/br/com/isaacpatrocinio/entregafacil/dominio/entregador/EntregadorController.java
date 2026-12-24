package br.com.isaacpatrocinio.entregafacil.dominio.entregador;

import br.com.isaacpatrocinio.entregafacil.dominio.entregador.dto.EntregadorRequestDto;
import br.com.isaacpatrocinio.entregafacil.dominio.entregador.dto.EntregadorResponseDto;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/entregadores")
public class EntregadorController {

    private final EntregadorService service;

    public EntregadorController(EntregadorService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<EntregadorResponseDto> criar(@RequestBody @Valid EntregadorRequestDto requestDto) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.criar(requestDto));
    }

    @GetMapping
    public ResponseEntity<PagedModel<EntregadorResponseDto>> obterTodos(
            @PageableDefault(size = 10, sort = "nome", direction = Sort.Direction.ASC) Pageable pageable
    ) {
        return ResponseEntity.ok(new PagedModel<>(service.obterTodos(pageable)));
    }
}