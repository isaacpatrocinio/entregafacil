package br.com.isaacpatrocinio.entregafacil.dominio.pedido;

import br.com.isaacpatrocinio.entregafacil.dominio.pedido.dto.PedidoRequestDto;
import br.com.isaacpatrocinio.entregafacil.dominio.pedido.dto.PedidoResponseDto;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<PedidoResponseDto> criar(@RequestBody @Valid PedidoRequestDto requestDto) {
        PedidoResponseDto responseDto = service.criar(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

    @GetMapping
    public ResponseEntity<PagedModel<PedidoResponseDto>> obterTodos(
            @PageableDefault(size = 10, sort = "atualizadoEm", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<PedidoResponseDto> listResponseDto = service.obterTodos(pageable);
        return ResponseEntity.ok(new PagedModel<>(listResponseDto));
    }
}