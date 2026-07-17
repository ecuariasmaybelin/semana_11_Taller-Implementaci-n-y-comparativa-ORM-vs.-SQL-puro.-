package com.taller.jdbc;

/**
 * Ejemplo educativo sobre SQL Injection.
 *
 * Esta clase NO se ejecuta. Sirve unicamente como referencia didactica
 * para entender los riesgos de concatenar cadenas en consultas SQL
 * y como PreparedStatement y JPA previenen este problema.
 */
public class EjemploSQLInjection {

    /**
     * EJEMPLO INSEGURO - NO EJECUTAR
     *
     * Este metodo demuestra como un atacante puede manipular una consulta SQL
     * concatenando valores directamente en la cadena de la consulta.
     *
     * Si un usuario ingresa como nombre: ' OR '1'='1
     * La consulta se convierte en:
     *   SELECT * FROM productos WHERE nombre='' OR '1'='1'
     * Esto retorna TODOS los registros, eludindo la busqueda.
     *
     * Peor aun, si el usuario ingresa:
     *   '; DROP TABLE productos; --
     * La consulta eliminaria la tabla completa de la base de datos.
     *
     * @param nombre el nombre a buscar (NO USAR CONCATENANDO)
     */
    public void buscarProductoInseguro(String nombre) {
        // ============================================
        //  CODIGO INSEGURO - NO EJECUTAR
        //  Solo para fines educativos
        // ============================================

        String sql = "SELECT * FROM productos WHERE nombre='" + nombre + "'";

        // Problemas de este enfoque:
        // 1. SQL Injection: el atacante puede manipular la consulta
        // 2. No valida ni escapa los caracteres especiales
        // 3. Puede causar perdida de datos o acceso no autorizado

        System.out.println("Consulta insegura generada: " + sql);
        System.out.println("NUNCA hacer esto en produccion.");
    }

    /**
     * EJEMPLO SEGURO con PreparedStatement.
     *
     * PreparedStatement utiliza parametros posicionales (?) que son
     * reemplazados por la base de datos de forma segura.
     * El motor SQL separa la estructura de la consulta de los datos,
     * making impossible for the input to alter the query structure.
     *
     * @param nombre el nombre a buscar (segun)
     */
    public void buscarProductoSeguro(String nombre) {
        // ============================================
        //  CODIGO SEGURO - USAR ESTE ENFOQUE
        // ============================================

        String sql = "SELECT * FROM productos WHERE nombre = ?";

        // PreparedStatement escapa automaticamente los caracteres especiales
        // y trata el parametro como un valor literal, nunca como codigo SQL
        System.out.println("Consulta segura: " + sql);
        System.out.println("El parametro se pasa por separado de la consulta.");
    }

    /**
     * Spring Data JPA previene SQL Injection automaticamente.
     *
     * Ejemplo con JPA Repository:
     *
     *   // En ProductoRepository.java
     *   List<Producto> findByNombre(String nombre);
     *
     *   // O con @Query
     *   @Query("SELECT p FROM Producto p WHERE p.nombre = :nombre")
     *   List<Producto> buscarPorNombre(@Param("nombre") String nombre);
     *
     * En ambos casos, Hibernate genera un PreparedStatement internamente,
     * por lo que el codigo queda protegido sin esfuerzo adicional.
     *
     * Tambien se puede usar:
     *   @Query(value = "SELECT * FROM productos WHERE nombre = :nombre", nativeQuery = true)
     *   List<Producto> buscarPorNombreNative(@Param("nombre") String nombre);
     *
     * Incluso con nativeQuery=true, Spring usa parametros seguros.
     */
}
