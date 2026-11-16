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

public class PruebaActulizarHabitacion {

    public static void main(String[] args) {

        Habitacion habitacion =
                new Habitacion();

        // ID existente en la BD
        habitacion.setIdHabitacion(1);

        habitacion.setNumeroHabitacion("101");

        habitacion.setTipo("Suite");

        habitacion.setPrecio(250000);

        habitacion.setEstado("Disponible");

        HabitacionDAO dao =
                new HabitacionDAO();

        boolean actualizado =
                dao.actualizarHabitacion(
                        habitacion);

        if(actualizado){

            System.out.println(
                    "✅ Habitación actualizada");
        }else{

            System.out.println(
                    "❌ Error al actualizar");
        }
    }
}
