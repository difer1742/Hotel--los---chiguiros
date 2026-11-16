/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hotel_los_chiguiros.controller;

/**
 *
 * @author cdieg
 */

import com.hotel_los_chiguiros.dao.HabitacionDAO;
import com.hotel_los_chiguiros.model.Habitacion;

public class PruebaElimiarHabitacion {
    public static void main(String[] args) {

        // Crear objeto habitación
        Habitacion habitacion =
                new Habitacion();

        // ID que deseas eliminar
        habitacion.setIdHabitacion(3);

        HabitacionDAO dao =
                new HabitacionDAO();

        boolean eliminado =
                dao.eliminarHabitacion(
                        habitacion);

        if(eliminado){

            System.out.println(
                    "✅ Habitación eliminada correctamente");

        }else{

            System.out.println(
                    "❌ Error al eliminar habitación");
        }
    }
}
