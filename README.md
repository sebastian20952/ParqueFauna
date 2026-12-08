# Sistema de gestión de un parque de fauna

Proyecto de Programación Orientada a Objetos realizado en Java. Permite registrar animales, consultar sus datos, ejecutar actividades según sus capacidades y obtener estadísticas.

## Requisitos
- Java JDK instalado.
- No utiliza bibliotecas externas.

## Compilar
Desde la carpeta `ParqueFauna`, ejecutar:

```bash
javac -d out src/contratos/*.java src/modelo/*.java src/servicios/*.java src/app/*.java
```

## Ejecutar

```bash
java -cp out app.Main
```

## Organización
- `src/app`: menú principal.
- `src/contratos`: seis interfaces de capacidades.
- `src/modelo`: Animal, clases abstractas y 27 animales concretos.
- `src/servicios`: administración de animales y colecciones.
- `diagramas`: diagrama UML.
- `documentacion`: matriz de capacidades y pruebas.

## Respuestas

1. **¿Qué ventajas proporciona la herencia multinivel?** Permite organizar las clases por grupos. Por ejemplo, un animal puede heredar primero de Animal, luego de Mamifero y finalmente de Perro, reutilizando atributos y métodos.
2. **¿Por qué las capacidades son interfaces?** Porque una capacidad puede estar en animales de diferentes familias. Por ejemplo, nadar lo pueden hacer un mamífero, un ave o un pez.
3. **¿Qué diferencia existe entre extends e implements?** `extends` sirve para heredar de una clase y `implements` para utilizar una o varias interfaces.
4. **¿Por qué un animal puede pertenecer a varias colecciones?** Porque puede tener varias capacidades al mismo tiempo, como un pato que vuela, nada y camina.
5. **¿Qué ventaja proporciona el retorno covariante?** Permite que el método copia devuelva el tipo concreto, por ejemplo Pato, en vez de devolver solamente Animal.
6. **¿Por qué usar instanceof antes de un casting?** Para comprobar que el objeto tiene esa capacidad antes de convertirlo y evitar errores.
7. **¿Qué ventajas ofrece HashMap frente a ArrayList al buscar por ID?** HashMap permite buscar directamente usando el ID como clave, mientras que en ArrayList se debe recorrer la lista.
8. **¿Cómo incorporar una nueva especie sin modificar las clases existentes?** Se crea una nueva clase que herede de la clase abstracta que corresponda, implemente sus capacidades y se agrega su opción de registro al menú.
