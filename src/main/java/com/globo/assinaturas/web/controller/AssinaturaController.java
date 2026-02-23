package com.globo.assinaturas.web.controller;

import com.globo.assinaturas.application.dto.AssinaturaDTO;
import com.globo.assinaturas.application.usecase.assinatura.cancel.CancelAssinaturaUseCase;
import com.globo.assinaturas.application.usecase.assinatura.cancel.CancelAssinaturaUseCaseImpl;
import com.globo.assinaturas.application.usecase.assinatura.create.CreateAssinaturaCommand;
import com.globo.assinaturas.application.usecase.assinatura.create.CreateAssinaturaUseCase;
import com.globo.assinaturas.application.usecase.assinatura.findActive.FindActiveAssinaturaUseCase;
import com.globo.assinaturas.application.usecase.assinatura.findByid.FindByIdAssinaturaUseCase;
import com.globo.assinaturas.application.usecase.assinatura.findByid.FindByIdAssinaturaUseCaseImpl;
import com.globo.assinaturas.domain.model.Assinatura;
import com.globo.assinaturas.web.dto.AssinaturaResponse;
import com.globo.assinaturas.web.dto.CreateAssinaturaRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/assinaturas")
public class AssinaturaController {

    private final CreateAssinaturaUseCase createAssinaturaUseCase;
    private final CancelAssinaturaUseCase cancelAssinaturaUseCase;
    private final FindByIdAssinaturaUseCase findByIdAssinaturaUseCase;
    private final FindActiveAssinaturaUseCase findActiveAssinaturaUseCase;

    public AssinaturaController(CreateAssinaturaUseCase createAssinaturaUseCase, CancelAssinaturaUseCase cancelAssinaturaUseCase, FindByIdAssinaturaUseCase findByIdAssinaturaUseCase, FindActiveAssinaturaUseCase findActiveAssinaturaUseCase) {
        this.createAssinaturaUseCase = createAssinaturaUseCase;
        this.cancelAssinaturaUseCase = cancelAssinaturaUseCase;
        this.findByIdAssinaturaUseCase = findByIdAssinaturaUseCase;
        this.findActiveAssinaturaUseCase = findActiveAssinaturaUseCase;
    }

    @PostMapping
    public ResponseEntity<AssinaturaResponse> criar(@Valid @RequestBody CreateAssinaturaRequest request) {

        Assinatura assinatura = createAssinaturaUseCase.execute(
          new CreateAssinaturaCommand(request.usuarioId(), request.planoId())
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(AssinaturaResponse.from(assinatura));
    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<String> cancelar(@NotNull @PathVariable("id") UUID id) {

        cancelAssinaturaUseCase.cancel(id);

        return ResponseEntity.status(HttpStatus.CREATED).body("Assinatura cancelada com sucesso");
    }

    @GetMapping("/{id}/consulta")
    public ResponseEntity<AssinaturaDTO> findById(@NotNull @PathVariable("id") UUID id) {

        AssinaturaDTO obj = findByIdAssinaturaUseCase.findById(id);

        return ResponseEntity.status(HttpStatus.CREATED).body(obj);
    }

    @GetMapping("/ativas")
    public ResponseEntity<List<AssinaturaDTO>> findById() {

        List<AssinaturaDTO> lst = findActiveAssinaturaUseCase.findByActive();

        return ResponseEntity.status(HttpStatus.CREATED).body(lst);
    }


}
