package com.ossiel.almacen.enums;
import com.ossiel.almacen.exceptions.DatoInvalidoException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CategoriaTest {

    @Test
    void obtenerCategoriaPorDescripcion_debeEncontrarCategoria_ignorandoAcentosYMayusculas() {
        // Act
        Categoria categoria = Categoria.obtenerCategoriaPorDescripcion("elEctronica");

        // Assert
        assertThat(categoria).isEqualTo(Categoria.ELECTRONICA);
    }

    @Test
    void obtenerCategoriaPorDescripcion_debeEncontrarCategoria_conMayusculasYTilde() {
        Categoria categoria = Categoria.obtenerCategoriaPorDescripcion("ELECTRÓNICA");

        assertThat(categoria).isEqualTo(Categoria.ELECTRONICA);
    }

    @Test
    void obtenerCategoriaPorDescripcion_debeLanzarExcepcion_cuandoNoExisteLaCategoria() {
        assertThatThrownBy(() -> Categoria.obtenerCategoriaPorDescripcion("Mueble"))
                .isInstanceOf(DatoInvalidoException.class)
                .hasMessageContaining("No existe una categoria con la descripción: Mueble");
    }

    @Test
    void obtenerCategoriaPorDescripcion_debeLanzarExcepcion_cuandoLaDescripcionEsVacia() {
        assertThatThrownBy(() -> Categoria.obtenerCategoriaPorDescripcion("   "))
                .isInstanceOf(DatoInvalidoException.class)
                .hasMessage("mensaje");
    }

}