/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.casualcore.prueba.controller;

import com.casualcore.prueba.model.Cliente;
import com.casualcore.prueba.services.ClienteService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/clientes")
public class ClienteController {
    
    @Autowired
    private ClienteService clienteService;
    
    // Listar Todos los clientes
    @GetMapping
    public List<Cliente> listarClientes (){
      return clienteService.listarClientes ();
    }
    // Buscar cliente por ID
    @GetMapping ("/{id}")
    public Cliente obtenerCliente(@PathVariable Long id){
      return clienteService.obtenerClientePorId(id);
    }
    
    // Guardar Cliente
     @PostMapping
    public Cliente guardarCliente(@RequestBody Cliente cliente){
      return clienteService.guardarCliente (cliente);
    }
     
    // Actualizar Cliente
    @PutMapping ("/{id}")
    public Cliente actualizarCliente(@PathVariable Long id, @RequestBody Cliente cliente){
      cliente.setId(id);
       
      return clienteService.actualizarCliente(cliente);
    }
    
    // Eliminar Cliente
    @DeleteMapping("/{id}")
    public void eliminarCliente (@PathVariable Long id){
        clienteService.eliminarCliente (id);
        
    }
}
