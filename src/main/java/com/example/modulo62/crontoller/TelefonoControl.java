package com.example.modulo62.crontoller;

import com.example.modulo62.dto.Telefono;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TelefonoControl {

    @GetMapping("/telefonos")
    public List<Telefono> getTelefono() {
        // Devuelve un objeto Telefono que se convertirá automáticamente en JSON/XML en la respuesta
        return List.of(new Telefono());
    }

    @GetMapping("/telefonos/{id}")
    public Telefono getTelefonoById(@PathVariable Long id) {
        // Lógica para obtener el telefono por su ID
        // Devuelve un objeto Telefono que se convertirá automáticamente en JSON/XML en la respuesta
        System.out.println("Id recibido: " + id);
        return new Telefono();
    }

    @PostMapping("/telefonos")
    public ResponseEntity<Telefono> createTelefono(@RequestBody Telefono telefono) {
        // Lógica para crear un nuevo telefono
        // Retorna ResponseEntity con el objeto Telefono en el cuerpo y un código de estado 201 (CREATED) en la respuesta
        System.out.println("Telefono recibido: " + telefono);
        return ResponseEntity.ok(telefono);
    }

    @PutMapping("/telefonos/{id}")
    public ResponseEntity<Telefono> updateTelefono(@PathVariable Long id, @RequestBody Telefono telefonoActualizado) {
        // Lógica para actualizar el telefono con el ID proporcionado
        // Retorno ResponseEntity con el objeto Telefono actualizado en el cuerpo y un código de estado 200 (OK) en la respuesta
        System.out.println("id recibido: " + id);
        System.out.println("Telefono recibido: " + telefonoActualizado);
        return ResponseEntity.ok(telefonoActualizado);
    }

    @DeleteMapping("/telefonos/{id}")
    public ResponseEntity<Void> deleteTelefono(@PathVariable Long id) {
        // Lógica para eliminar el telefono con el ID proporcionado
        // Retorna ResponseEntity con un código de estado 204 (NO_CONTENT) en la respuesta
        System.out.println("Id recibido: " + id);
        // Si el telefono se eliminó exitosamente, respondemos con un código de estado 204 (NO_CONTENT)
        return ResponseEntity.noContent().build();
    }
}
