package com.techlab.articulo.menu;

import java.util.Scanner;

import com.techlab.articulo.utils.Validaciones;
import com.techlab.articulo.model.Categoria;
import com.techlab.articulo.utils.Secuencias;
import com.techlab.articulo.model.Categoria;
import com.techlab.articulo.model.Articulo;
import com.techlab.articulo.repository.Repositorio;

/**
 * CONSIGNA DE ESTA CLASE
 * ------------------------------------------------------------
 * Esta clase debe heredar de Menu y encargarse del CRUD de categorías.
 *
 * Debe trabajar con:
 * - Repositorio<Categoria>
 * - Repositorio<Articulo>
 *
 * ¿Por qué necesita también artículos?
 * Porque antes de eliminar una categoría debe verificarse si está
 * siendo utilizada por algún artículo.
 *
 * FUNCIONALIDADES ESPERADAS
 * ------------------------------------------------------------
 * 1) Ingresar categoría
 * 2) Listar categorías
 * 3) Consultar una categoría por código
 * 4) Modificar una categoría
 * 5) Eliminar una categoría
 * 0) Volver
 *
 * VALIDACIONES
 * ------------------------------------------------------------
 * - nombre no vacío
 * - descripción no vacía
 * - no permitir categorías repetidas por nombre
 *
 * REGLA DE NEGOCIO IMPORTANTE
 * ------------------------------------------------------------
 * No se puede eliminar una categoría si existe al menos un artículo
 * asociado a ella.
 *
 * SUGERENCIA DE MÉTODOS
 * ------------------------------------------------------------
 * - ingresarCategoria()
 * - listarCategorias()
 * - consultarCategoria()
 * - modificarCategoria()
 * - eliminarCategoria()
 * - categoriaTieneArticulosAsociados(...)
 */
public class MenuCategorias extends Menu {

    public MenuCategorias(java.util.Scanner scanner, Repositorio<Categoria> repoCategoria, Repositorio<Articulo> repoArticulo) {
        super(scanner);
        this.repoCategoria = repoCategoria;
        this.repoArticulo = repoArticulo;
    }
    private Repositorio<Categoria> repoCategoria;
    private Repositorio<Articulo> repoArticulo;
    

    @Override
    public void mostrarMenu() {
        System.out.println("\n--- MENÚ CATEGORÍAS ---");
        System.out.println("1 - Ingresar categoría");
        System.out.println("2 - Listar categorías");
        System.out.println("3 - Consultar categoría");
        System.out.println("4 - Modificar categoría");
        System.out.println("5 - Eliminar categoría");
        System.out.println("0 - Volver");
    }

    @Override
    public void ejecutar() {
       int opcion = scanner.nextInt();
       while (opcion != 0) {
              switch (opcion) {
                case 1:
                     ingresarCategoria();
                     break;
                case 2:
                     listarCategorias();
                     break;
                case 3:
                     consultarCategoria();
                     break;
                case 4:
                     modificarCategoria();
                     break;
                case 5:
                     eliminarCategoria();
                     break;
              }
                mostrarMenu();
       }
       scanner.close();
    }

    public void ingresarCategoria(){
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine().trim();

        System.out.print("Descripción: ");
        String descripcion = scanner.nextLine().trim();

    try {
        Validaciones.validarTextoNoVacio(nombre);
        Validaciones.validarTextoNoVacio(descripcion);
    } catch (IllegalArgumentException e) {
        System.out.println("Error: " + e.getMessage());
        return;
    }
    
    int codigoCategoria = Secuencias.generarCodigoCategoria();
    Categoria categoria1 = new Categoria(codigoCategoria, nombre, descripcion);
    repoCategoria.agregar(categoria1);
    System.out.println("Categoría guardada: " + categoria1);



    }

    public void listarCategorias(){
        System.out.println("Categorías:");
        for (Categoria categoria : repoCategoria.listar()) {
            System.out.println(categoria);
        }
    }

    public void consultarCategoria(){
        
    }

    public void modificarCategoria(){}

    public void eliminarCategoria(){};

    
}
