package com.example.gestortareasv3_zeiwargar.datos

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDate

@RequiresApi(Build.VERSION_CODES.O)
fun cargarListaTareasEjemplo(): List<Tarea> {
    return listOf(
//        Tarea(
//            id = 1,
//            nombre = "Regar las plantas",
//            tipo = "Hogar",
//            descripcion = "Regar las plantas del salón y el balcón.",
//            dateUltimaVez = LocalDate.of(2026, 11, 27),
//            diasReactivacion = 3,
//            dateProximaVez = LocalDate.of(2026, 11, 30),
//            estadoTarea = "Pendiente",
//            imagen = "https://images.unsplash.com/photo-1497250681960-ef046c08a56e?w=600"
//        ),
//        Tarea(
//            id = 2,
//            nombre = "Cambiar las sábanas",
//            tipo = "Hogar",
//            descripcion = "Cambiar las sábanas de la cama.",
//            dateUltimaVez = LocalDate.of(2026, 11, 20),
//            diasReactivacion = 7,
//            dateProximaVez = LocalDate.of(2026, 11, 27),
//            estadoTarea = "Vencida",
//            imagen = "https://images.unsplash.com/photo-1631049307264-da0ec9d70304?w=600"
//        ),
//        Tarea(
//            id = 3,
//            nombre = "Hacer copia de seguridad",
//            tipo = "Tecnología",
//            descripcion = "Guardar una copia de los archivos importantes.",
//            dateUltimaVez = LocalDate.of(2026, 11, 15),
//            diasReactivacion = 30,
//            dateProximaVez = LocalDate.of(2026, 12, 15),
//            estadoTarea = "Pendiente",
//            imagen = "https://images.unsplash.com/photo-1518770660439-4636190af475?w=600"
//        ),
//        Tarea(
//            id = 4,
//            nombre = "Limpiar el escritorio",
//            tipo = "Trabajo",
//            descripcion = "Ordenar el escritorio y retirar objetos innecesarios.",
//            dateUltimaVez = LocalDate.of(2026, 11, 28),
//            diasReactivacion = 5,
//            dateProximaVez = LocalDate.of(2026, 12, 3),
//            estadoTarea = "Pendiente",
//            imagen = "https://images.unsplash.com/photo-1497366754035-f200968a6e72?w=600"
//        ),
//        Tarea(
//            id = 5,
//            nombre = "Lavar los platos",
//            tipo = "Hogar",
//            descripcion = "Lavar los platos después de las comidas.",
//            dateUltimaVez = LocalDate.of(2026, 11, 29),
//            diasReactivacion = 1,
//            dateProximaVez = LocalDate.of(2026, 11, 30),
//            estadoTarea = "Pendiente",
//            imagen = "https://images.unsplash.com/photo-1556911220-e15b29be8c8f?w=600"
//        ),
//        Tarea(
//            id = 6,
//            nombre = "Preparar la lista de compras",
//            tipo = "Compras",
//            descripcion = "Anotar los productos que hacen falta en casa.",
//            dateUltimaVez = LocalDate.of(2026, 11, 25),
//            diasReactivacion = 7,
//            dateProximaVez = LocalDate.of(2026, 12, 2),
//            estadoTarea = "Pendiente",
//            imagen = "https://images.unsplash.com/photo-1542838132-92c53300491e?w=600"
//        ),
//        Tarea(
//            id = 7,
//            nombre = "Sacar la basura",
//            tipo = "Hogar",
//            descripcion = "Sacar las bolsas de basura y reciclar.",
//            dateUltimaVez = LocalDate.of(2026, 11, 28),
//            diasReactivacion = 2,
//            dateProximaVez = LocalDate.of(2026, 11, 30),
//            estadoTarea = "Pendiente",
//            imagen = "https://images.unsplash.com/photo-1532996122724-e3c354a0b15b?w=600"
//        ),
//        Tarea(
//            id = 8,
//            nombre = "Limpiar el baño",
//            tipo = "Hogar",
//            descripcion = "Limpiar el lavabo, la ducha y el inodoro.",
//            dateUltimaVez = LocalDate.of(2026, 11, 21),
//            diasReactivacion = 7,
//            dateProximaVez = LocalDate.of(2026, 11, 28),
//            estadoTarea = "Vencida",
//            imagen = "https://images.unsplash.com/photo-1584622650111-993a426fbf0a?w=600"
//        ),
//        Tarea(
//            id = 9,
//            nombre = "Hacer ejercicio",
//            tipo = "Salud",
//            descripcion = "Realizar una sesión de ejercicio.",
//            dateUltimaVez = LocalDate.of(2026, 11, 28),
//            diasReactivacion = 1,
//            dateProximaVez = LocalDate.of(2026, 11, 29),
//            estadoTarea = "Completada",
//            imagen = "https://images.unsplash.com/photo-1517836357463-d25dfeac3438?w=600"
//        ),
//        Tarea(
//            id = 10,
//            nombre = "Leer un capítulo",
//            tipo = "Personal",
//            descripcion = "Dedicar tiempo a leer un capítulo de un libro.",
//            dateUltimaVez = LocalDate.of(2026, 11, 28),
//            diasReactivacion = 1,
//            dateProximaVez = LocalDate.of(2026, 11, 29),
//            estadoTarea = "Pendiente",
//            imagen = "https://images.unsplash.com/photo-1512820790803-83ca734da794?w=600"
//        ),
//        Tarea(
//            id = 11,
//            nombre = "Pagar una factura",
//            tipo = "Finanzas",
//            descripcion = "Revisar y pagar una factura pendiente.",
//            dateUltimaVez = LocalDate.of(2026, 11, 1),
//            diasReactivacion = 30,
//            dateProximaVez = LocalDate.of(2026, 12, 1),
//            estadoTarea = "Pendiente",
//            imagen = "https://images.unsplash.com/photo-1554224155-6726b3ff858f?w=600"
//        ),
//        Tarea(
//            id = 12,
//            nombre = "Ordenar el armario",
//            tipo = "Hogar",
//            descripcion = "Organizar la ropa y guardar lo que no se usa.",
//            dateUltimaVez = LocalDate.of(2026, 11, 10),
//            diasReactivacion = 30,
//            dateProximaVez = LocalDate.of(2026, 12, 10),
//            estadoTarea = "Pendiente",
//            imagen = "https://images.unsplash.com/photo-1558997519-83ea9252edf8?w=600"
//        ),
//        Tarea(
//            id = 13,
//            nombre = "Revisar el correo",
//            tipo = "Trabajo",
//            descripcion = "Revisar mensajes y responder los importantes.",
//            dateUltimaVez = LocalDate.of(2026, 11, 28),
//            diasReactivacion = 1,
//            dateProximaVez = LocalDate.of(2026, 11, 29),
//            estadoTarea = "Completada",
//            imagen = "https://images.unsplash.com/photo-1497366811353-6870744d04b2?w=600"
//        ),
//        Tarea(
//            id = 14,
//            nombre = "Limpiar el refrigerador",
//            tipo = "Hogar",
//            descripcion = "Retirar alimentos caducados y limpiar las repisas.",
//            dateUltimaVez = LocalDate.of(2026, 11, 1),
//            diasReactivacion = 30,
//            dateProximaVez = LocalDate.of(2026, 12, 1),
//            estadoTarea = "Pendiente",
//            imagen = "https://images.unsplash.com/photo-1571175443880-49e1d25b2bc5?w=600"
//        ),
//        Tarea(
//            id = 15,
//            nombre = "Lavar la ropa",
//            tipo = "Hogar",
//            descripcion = "Separar la ropa y poner una carga en la lavadora.",
//            dateUltimaVez = LocalDate.of(2026, 11, 27),
//            diasReactivacion = 4,
//            dateProximaVez = LocalDate.of(2026, 12, 1),
//            estadoTarea = "Pendiente",
//            imagen = "https://images.unsplash.com/photo-1517677208171-0bc6725a3e60?w=600"
//        ),
//        Tarea(
//            id = 16,
//            nombre = "Actualizar el calendario",
//            tipo = "Organización",
//            descripcion = "Añadir citas y tareas próximas al calendario.",
//            dateUltimaVez = LocalDate.of(2026, 11, 28),
//            diasReactivacion = 7,
//            dateProximaVez = LocalDate.of(2026, 12, 5),
//            estadoTarea = "Pendiente",
//            imagen = "https://images.unsplash.com/photo-1506784983877-45594efa4cbe?w=600"
//        ),
//        Tarea(
//            id = 17,
//            nombre = "Limpiar el auto",
//            tipo = "Transporte",
//            descripcion = "Limpiar el interior y exterior del automóvil.",
//            dateUltimaVez = LocalDate.of(2026, 11, 15),
//            diasReactivacion = 14,
//            dateProximaVez = LocalDate.of(2026, 11, 29),
//            estadoTarea = "Vencida",
//            imagen = "https://images.unsplash.com/photo-1503376780353-7e6692767b70?w=600"
//        ),
//        Tarea(
//            id = 18,
//            nombre = "Preparar comida para la semana",
//            tipo = "Cocina",
//            descripcion = "Planificar y preparar varias comidas con antelación.",
//            dateUltimaVez = LocalDate.of(2026, 11, 28),
//            diasReactivacion = 7,
//            dateProximaVez = LocalDate.of(2026, 12, 5),
//            estadoTarea = "Pendiente",
//            imagen = "https://images.unsplash.com/photo-1490645935967-10de6ba17061?w=600"
//        ),
//        Tarea(
//            id = 19,
//            nombre = "Limpiar el teclado",
//            tipo = "Tecnología",
//            descripcion = "Retirar el polvo y limpiar las teclas con cuidado.",
//            dateUltimaVez = LocalDate.of(2026, 11, 1),
//            diasReactivacion = 30,
//            dateProximaVez = LocalDate.of(2026, 12, 1),
//            estadoTarea = "Pendiente",
//            imagen = "https://images.unsplash.com/photo-1587829741301-dc798b83add3?w=600"
//        ),
//        Tarea(
//            id = 20,
//            nombre = "Revisar las plantas",
//            tipo = "Jardinería",
//            descripcion = "Comprobar el estado de las hojas y la tierra.",
//            dateUltimaVez = LocalDate.of(2026, 11, 28),
//            diasReactivacion = 3,
//            dateProximaVez = LocalDate.of(2026, 12, 1),
//            estadoTarea = "Pendiente",
//            imagen = "https://images.unsplash.com/photo-1485955900006-10f4d324d411?w=600"
//        )
    )
}
