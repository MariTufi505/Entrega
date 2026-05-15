package com.techlab.articulo.menu;

import java.util.Scanner;

/**
 * CONSIGNA DE ESTA CLASE
 * ------------------------------------------------------------
 * Esta clase debe heredar de Menu y encargarse del CRUD de artículos.
 *
 * Debe trabajar con:
 * - Repositorio<Articulo>
 * - Repositorio<Categoria>
 *
 * ¿Por qué necesita también categorías?
 * Porque un artículo debe asociarse a una categoría ya existente.
 *
 * FUNCIONALIDADES ESPERADAS
 * ------------------------------------------------------------
 * 1) Ingresar artículo
 * 2) Listar artículos
 * 3) Consultar un artículo por código
 * 4) Modificar un artículo
 * 5) Eliminar un artículo
 * 0) Volver
 *
 * REQUISITOS IMPORTANTES
 * ------------------------------------------------------------
 * - Antes de crear un artículo, debe verificarse que existan categorías.
 * - Debe preguntarse qué tipo de artículo se quiere crear:
 *   - electrónico
 *   - alimenticio
 * - Debe pedirse:
 *   - nombre
 *   - precio
 *   - categoría por código
 * - Si es electrónico:
 *   - garantía en meses
 * - Si es alimenticio:
 *   - días para vencimiento
 *
 * VALIDACIONES
 * ------------------------------------------------------------
 * - nombre no vacío
 * - precio no negativo
 * - categoría existente
 * - garantía no negativa
 * - días para vencimiento no negativos
 *
 * SUGERENCIA DE MÉTODOS
 * ------------------------------------------------------------
 * - ingresarArticulo()
 * - listarArticulos()
 * - consultarArticulo()
 * - modificarArticulo()
 * - eliminarArticulo()
 * - pedirCategoriaExistente()
 * - pedirNombreArticulo()
 * - pedirPrecioArticulo()
 * - pedirGarantia()
 * - pedirDiasParaVencimiento()
 */
public class MenuArticulos extends Menu {

    public MenuArticulos(java.util.Scanner scanner) {
        super(scanner);
    }

    @Override
    public void mostrarMenu() {
        System.out.println("\n--- MENÚ ARTÍCULOS ---");
        System.out.println("1 - Ingresar artículo");
        System.out.println("2 - Listar artículos");
        System.out.println("3 - Consultar artículo");
        System.out.println("4 - Modificar artículo");
        System.out.println("5 - Eliminar artículo");
        System.out.println("0 - Volver");
    }

    @Override
    public void ejecutar() {
        int opcion = scanner.nextInt();
        scanner.nextLine(); // Consumir el salto de línea
do{
    switch (opcion) {
        case 1:
                ingresarArticulo();
                break;
                case 2:
                listarArticulos();
                break;
                case 3:
                    consultarArticulo();
                break;
                case 4:
                    modificarArticulo();
                    break;
            case 5:
                eliminarArticulo();
                break;
            case 0:
                System.out.println("Volviendo al menú principal...");
                break;
                default:
                System.out.println("Opción no válida. Intente nuevamente.");
            }
        } while (opcion != 0);
        }
        
    // TODO:

    // Implementar todos los métodos del CRUD de artículos.
    public void ingresarArticulo(){
        Scanner scanner = new Scanner (System.in);

        System.out.println("Ingresa el nombre del articulo");
        String nombre = scanner.nextLine();
        System.out.println("Ingresa el precio del articulo");
        double precio = scanner.nextDouble();

        //Pidiendo categorias del producto
        System.out.println("¿Que categoría es el articulo? 1) Electrónico 2) Alimenticio");
        int categoria = scanner.nextInt();
        boolean x = false;
        while (!x){
            if (categoria ==2){
                System.out.println("Ingresa fecha de vencimiento del producto alimenticio");
            int fecha = scanner.nextInt();
            System.out.println("¿Estos datos son correctos?");
            System.out.println(fecha);
            String respuesta = scanner.next();
            if (respuesta.equalsIgnoreCase("si")){
                x = true;
            }
            
        } else{
            System.out.println("Ingresa garantía en meses del producto electrónico");
            int garantia = scanner.nextInt();
            System.out.println("¿Estos datos son correctos?");
            System.out.println(garantia);
            String respuesta = scanner.next();
            if (respuesta.equalsIgnoreCase("si")){
                x = true;
            }
        }
    }


    }

    public void listarArticulos(){}

    public void consultarArticulo(){}

    public void modificarArticulo(){}
 
 
    public void eliminarArticulo(){}
 
 
    public void pedirCategoriaExistente(){}
 
 
    public void pedirNombreArticulo(){}
 
 
    public void pedirPrecioArticulo(){}
 
 
    public void pedirGarantia(){}
 
 
    public void pedirDiasParaVencimiento(){}


}
