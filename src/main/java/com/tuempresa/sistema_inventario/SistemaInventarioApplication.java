package com.tuempresa.sistema_inventario;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class SistemaInventarioApplication {

	public static void main(String[] args) {
		SpringApplication.run(SistemaInventarioApplication.class, args);
	}

}
/*

✅ Conectá el proyecto a la base de Neon y comprobá que arranca sin errores.


✅Cargá 14 productos en la base con sus categorías.
✅Después aplicá eliminación lógica (soft delete) a varios de ellos,
✅que queden con activo = false. Comprobá que esos desaparecen del listado pero siguen estando en la base.
✅Agregá dos campos nuevos al modelo Producto:


fechaEliminacion (LocalDateTime):
✅se completa con la fecha y hora actual en el momento en que hacés el soft delete. Si el producto está activo, queda en null.

✅eliminadoPermanente (Boolean, por defecto false): lo vamos a usar en el paso siguiente.

✅Ojo: cuando hagas el soft delete ahora, además de poner activo = false tenés que setear fechaEliminacion con la fecha y hora actual.

Creá un cron nuevo (un Scheduled aparte del que ya conocés) que se encargue de la purga de la base. La lógica es:


Que busque los productos que tengan el soft delete aplicado hace más de 5 minutos, usando fechaEliminacion.
Por ahora NO los borres de verdad. En lugar de eso: imprimí en consola "Eliminando registros de forma permanente..."
junto con la lista de los que correspondería purgar, y marcales el campo eliminadoPermanente = true.

La idea es que dejes todo configurado y funcionando, pero que la acción real de borrado físico quede simulada con ese flag. Así podemos controlar la lógica de purga sin perder datos todavía
*/