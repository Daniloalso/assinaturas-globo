package com.globo.assinaturas.web.controller;

import com.globo.assinaturas.application.usecase.usuario.create.CreateUsuarioCommand;
import com.globo.assinaturas.application.usecase.usuario.create.CreateUsuarioUseCase;
import com.globo.assinaturas.domain.model.Usuario;
import com.globo.assinaturas.web.dto.CreateUsuarioRequest;
import com.globo.assinaturas.web.dto.UsuarioResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final CreateUsuarioUseCase createUsuarioUseCase;


    public UsuarioController(CreateUsuarioUseCase createUsuarioUseCase) {
        this.createUsuarioUseCase = createUsuarioUseCase;
    }

    @PostMapping
    public ResponseEntity<UsuarioResponse> criar(
            @Valid @RequestBody CreateUsuarioRequest request
    ) {

        Usuario usuario = createUsuarioUseCase.execute(
          new CreateUsuarioCommand(request.nome(), request.email(), request.senha(), request.dataNascimento())
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(UsuarioResponse.from(usuario));
    }
}
