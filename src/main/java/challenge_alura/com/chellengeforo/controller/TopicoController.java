package challenge_alura.com.chellengeforo.controller;

import challenge_alura.com.chellengeforo.domain.Topico.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository topicoRepository;

    @Transactional
    @PostMapping
    public ResponseEntity registrar(@RequestBody @Valid DatosRegistroTopico datos) {

        if(topicoRepository.existsByTitulo(datos.titulo()) || topicoRepository.existsByMensaje(datos.mensaje())){
                throw new RuntimeException("UPSSS... Ya existe un topico con ese titulo y mensaje");
        }

        Topico topico = new Topico(datos);
        topicoRepository.save(topico);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<Page<ListaTopicos>> listarTipicos(@PageableDefault(size = 10, sort = {"fechadecreacion"}) Pageable paginacion){
        var page = topicoRepository.findAll(paginacion).map(ListaTopicos::new);

        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DatosDetallesTopico> retornarDatosTopico(@PathVariable Long id){
        var topico = topicoRepository.getReferenceById(id);
        return ResponseEntity.ok(new DatosDetallesTopico(topico));
    }

    @Transactional
    @PutMapping("/{id}")
    public ResponseEntity<DatosDetallesTopico> actualizar(@PathVariable Long id, @RequestBody @Valid DatosActualizarTopico datosActualizar){
        var topico1 = topicoRepository.findById(id);

        if(topico1.isEmpty()){ //¿Esta vacio el topico?
            return ResponseEntity.notFound().build(); //Si esta vacio, Devolvemos un error 404
        }

        var topico = topico1.get(); //Si no esta vacio, Obtenemos el contenido del topico1
        topico.actualizarTopico(datosActualizar);
        return ResponseEntity.ok(new DatosDetallesTopico(topico));
    }

    @Transactional
    @DeleteMapping("/{id}")
    public ResponseEntity<DatosDetallesTopico> eliminar(@PathVariable Long id){
        var topico = topicoRepository.findById(id);
        if(topico.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        topicoRepository.deleteById(id);
        return ResponseEntity.noContent().build(); //ERROR 204
    }



}
