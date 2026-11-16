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

public class PruebaBuscarHabitacion {

    public static void main(String[] args) {

        HabitacionDAO dao =
                new HabitacionDAO();

        Habitacion habitacion =
                dao.buscarPorId(1);

        if(habitacion != null){

            System.out.println(
                    habitacion.getNumeroHabitacion());

            System.out.println(
                    habitacion.getTipo());

            System.out.println(
                    habitacion.getPrecio());

        }else{

            System.out.println(
                    "Habitación no encontrada");
        }
    }
}
