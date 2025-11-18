package org.example;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    boolean opt = true;
    System.out.println("Operaciones con directorios y archivos!!!");
    String path = "C:\\javita";
    while(opt){
      System.out.println("Seleccione una opcion: ");
      System.out.println("1. Crear archivo");
      System.out.println("2. Escribir archivo");
      System.out.println("3. Leer archivo");
      System.out.println("4. Contar caracteres");
      System.out.println("5. Contar lineas");
      System.out.println("6. Crear duplicado y enumerar");
      System.out.println("7. Crear duplicado e invertir");
      System.out.println("69. Salir");
      System.out.println("Seleccione una opcion: ");
      int opcion = sc.nextInt();
      sc.nextLine();
      switch (opcion){
        case 1:
          crearArchivo(path);
          break;
        case 2:
          escribirArchivo(path);
          break;
        case 3:
          leerArchivo(path);
          break;
        case 4:
          contarCaracteres(path);
          break;
        case 5:
          contarLineas(path);
          break;
        case 6:
          crearDuplicadosEnumerar(path);
          break;
        case 7:
          crearDuplicadosInvertir(path);
          break;
        case 69:
          opt = false;
          break;
        default:
          System.out.println("Opción invalida!!!");
          break;
      }

    }

  }

  public static void crearArchivo(String path){
    File file = new File(path);

    try{
      if(file.createNewFile()){
        System.out.println("Archivo creado: "+file.getName());
      }else{
        System.out.println("File already exists");
      }
    }catch(IOException e){
      System.out.println("Pasó algo mal");
    }
  }

  public static void escribirArchivo(String path){
    Scanner sc = new Scanner(System.in);
    System.out.println("Escribe el texto a agregar (ENTER para terminar): ");
    String text = sc.nextLine();

    try (BufferedWriter writer = new BufferedWriter(new FileWriter(path, true))) {
      writer.write(text);
      writer.newLine();
      System.out.println("Texto agregado correctamente.");
    } catch (IOException e) {
      System.out.println("Error al escribir.");
      e.printStackTrace();
    }
  }

  public static void leerArchivo(String path){
    try (BufferedReader br = new BufferedReader(new FileReader(path))) {
      String line;

      System.out.println("Contenidoo:");
      while ((line = br.readLine()) != null) {
        System.out.println(line);
      }

    } catch (IOException e) {
      System.out.println("Error al leer.");
      e.printStackTrace();
    }
  }

  public static void contarCaracteres(String path){
    File file = new File(path);

    try{
      if(file.createNewFile()){
        System.out.println("Archivo creado: "+file.getName());
      }else{
        System.out.println("File already exists");
      }
    }catch(IOException e){
      System.out.println("Pasó algo mal");
    }
  }

  public static void contarLineas(String path){
    try {
      long lineCount = Files.lines(Path.of(path)).count();
      System.out.println("Número de líneas: " + lineCount);
    } catch (IOException e) {
      System.out.println("Error contando líneas.");
      e.printStackTrace();
    }
  }

  public static void crearDuplicadosEnumerar(String path){
    File file = new File(path);

    try{
      if(file.createNewFile()){
        System.out.println("Archivo creado: "+file.getName());
      }else{
        System.out.println("File already exists");
      }
    }catch(IOException e){
      System.out.println("Pasó algo mal");
    }
  }

  public static void crearDuplicadosInvertir(String path){
    File file = new File(path);

    try{
      if(file.createNewFile()){
        System.out.println("Archivo creado: "+file.getName());
      }else{
        System.out.println("File already exists");
      }
    }catch(IOException e){
      System.out.println("Pasó algo mal");
    }
  }

  /*Path inputPath = Paths.get("archivo1.txt");   // original file
  Path outputPath = Paths.get("archivo2.txt");  // new file with reversed lines

        try {
    // 1️⃣ Read all lines from archivo1.txt
    List<String> lines = Files.readAllLines(inputPath);

    // 2️⃣ Reverse the list of lines
    Collections.reverse(lines);

    // 3️⃣ Write the reversed lines to archivo2.txt
    Files.write(outputPath, lines);

    System.out.println("Archivo creado con líneas invertidas: " + outputPath);
  } catch (IOException e) {
    System.out.println("Ocurrió un error leyendo o escribiendo archivos.");
    e.printStackTrace();
  }*/

}