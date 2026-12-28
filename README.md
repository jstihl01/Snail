# Snail

<p align="center">
  <img src="assets/snail_icon-rounded.png" alt="Icono de Snail" width="160" />
</p>

<p align="center">Strength Notes &amp; Activity Improvement Log</p>

<p align="center">
  <a href="https://github.com/jstihl01/Snail/releases/latest/download/Snail.apk">
    <img src="assets/descargar-apk-android.svg" alt="Descargar APK para Android" width="240" />
  </a>
</p>

App Android para crear rutinas de fuerza y registrar entrenamientos. Los ejercicios, rutinas y entrenamientos se guardan en el dispositivo y permanecen tras reiniciar la app.

Android 7.0 o superior. Descarga el APK, ábrelo y permite la instalación desde esa fuente si Android lo solicita.

## Crear una rutina

1. En el inicio, pulsa **+ Rutina**.
2. Escribe el **Nombre de la Rutina**.
3. Pulsa **Añadir Ejercicio** para abrir el catálogo.
4. Si necesitas un ejercicio nuevo, pulsa **Crear Ejercicio**, escribe su nombre y confírmalo con el teclado o al salir del campo. El nombre pasa a ser texto no editable y el ejercicio queda seleccionado.
5. Toca los ejercicios en el orden en que quieras añadirlos: un número indica su posición. Puedes desmarcarlos, seleccionar varios y volver al catálogo para añadir más, incluso repetir ejercicios.
6. De vuelta en la rutina, completa **Series**, **Mín. Reps.** y, opcionalmente, **Máx. Reps.** y **RIR**. Las rutinas anteriores conservan sus rangos de repeticiones. La papelera retira un ejercicio de esta rutina sin borrarlo del catálogo.
7. Pulsa **Guardar** para conservar la rutina y volver al inicio. Se habilita con un nombre válido, al menos un ejercicio y Series y Mín. Reps. completas en todos ellos.

El catálogo se ordena alfabéticamente al abrirlo y al confirmar un ejercicio. **Añadir** queda deshabilitado mientras haya uno en creación; **Crear Ejercicio**, mientras haya uno sin nombre válido. Cancelar o añadir descarta los nombres vacíos o sólo con espacios y limpia la selección.

## Empezar un entrenamiento

1. En el inicio, pulsa **+ Entrenamiento**. Se habilita cuando hay alguna rutina guardada.
2. Consulta las rutinas y sus tablas de ejercicios, Series, Reps. y RIR.
3. Opcionalmente, abre la **paleta** y elige visualmente entre gris y siete colores. El color se conserva y se aplica a los ejercicios durante el entrenamiento y a todo su historial, incluidos los entrenamientos anteriores.
4. Toca una rutina para seleccionarla: su fondo pasa a blanco. Tócala otra vez para desmarcarla o elige otra para sustituir la selección.
5. Pulsa **Empezar**, disponible cuando hay una rutina seleccionada.

## Registrar las series

1. Elige la **motivación inicial** y, al final de la lista, la **motivación final** entre 🤕, 😞, 🙂, 😄 y 🔥.
2. Cada ejercicio muestra una fila por serie con **Serie**, **KG**, **Reps.** y **RIR**. El botón **+**, a la derecha, añade series adicionales.
3. Introduce los KG y las Reps. realizados como números enteros o decimales con coma o punto; se guardan con coma. RIR muestra el valor previsto en la rutina y no se edita.
4. El placeholder de KG muestra en negrita el mayor peso histórico del ejercicio que alcance Mín. Reps. El de Reps. muestra el objetivo definido en la rutina.
5. Pulsa **Guardar** para volver al inicio. Se habilita con ambas motivaciones y al menos una serie con KG y Reps. válidos; sólo se guardan las series completas.

## Consultar el historial

El inicio muestra los entrenamientos guardados con **fecha y hora** encima de cada recuadro. La primera fila indica la rutina y su motivación inicial y final; debajo aparecen sus ejercicios, con el número de cada serie, KG y repeticiones realizadas. El color de la rutina se muestra atenuado para facilitar la lectura del historial.

El historial se abre desde el fondo, con los entrenamientos más recientes abajo, sobre **+ Rutina** y **+ Entrenamiento**. Puedes desplazarte para consultar los anteriores; una línea separa los de distintas semanas.

## Cancelar o borrar

- **Cancelar** o el botón atrás vuelve a la pantalla anterior. En una rutina o entrenamiento con datos, pide confirmación antes de descartar el borrador; cancelar la rutina la deja vacía para empezar desde cero.
- Las **papeleras** del catálogo, las rutinas y el historial piden confirmación antes de borrar permanentemente el elemento correspondiente.
- En una confirmación, **Sí** ejecuta la acción; **No** o el botón atrás la cierra sin cambios. El resto de la pantalla queda bloqueado.

## Datos e interfaz

Los ejercicios del catálogo se reutilizan entre rutinas. Ejercicios, rutinas, colores y entrenamientos se almacenan localmente y permanecen tras reiniciar la app.

La interfaz utiliza orientación vertical, fondo negro, texto claro y listas desplazables. Los campos numéricos abren un teclado numérico; su botón de avance recorre los campos y desplaza la lista cuando es necesario.

## Exportar e importar

El icono de la esquina superior derecha permite compartir una copia de los datos o importar un archivo. Al importar puedes elegir las categorías que quieres añadir; los datos existentes se conservan.
