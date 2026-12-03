GRUPO 11 - RECOMENDADOR DE PELICULAS
Requisito: JDK 17 o superior.
Desde PowerShell, entrar a la carpeta que contiene Main.java:
  javac -encoding UTF-8 -d out Main.java Pruebas.java
  java -cp out Main
Para ejecutar las pruebas:
  java -cp out Pruebas
Los datos precargados y calificaciones son ilustrativos. El registro y las preferencias viven en memoria; al cerrar se pierden los cambios. No requiere base de datos ni internet.
El filtro de preferencias es estricto: genero (o todos), anio minimo y nota minima. Entre coincidencias, ordena por nota y luego anio descendente y nombre. El puntaje es 70 + nota*3; los 70 puntos corresponden al cumplimiento de las preferencias de genero y anio. No es una probabilidad.
