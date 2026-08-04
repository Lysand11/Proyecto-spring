/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.casualcore.prueba.services;

import com.casualcore.prueba.model.Cliente;
import java.util.List;

/**
 *
 * @author Lysand11
 */
public interface ClienteService {
    List<Cliente> listarClientes();
    Cliente guardarCliente (Cliente cliente);
    Cliente obtenerClientePorId(Long id);
    Cliente actualizarCliente (Cliente cliente);
    
    void eliminarCliente (Long id);


}