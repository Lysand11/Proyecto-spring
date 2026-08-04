/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.casualcore.prueba.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "cliente")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id_cliente")
    private Long id;

    @Column (nullable = false, length = 50)
    private String nombres;
    
    @Column (nullable = false, length = 50)
    private String apellidos;
    
    @Column (nullable = false, unique = true, length = 100)
    private String email;

}
