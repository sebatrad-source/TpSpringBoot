package com.utn.tp.Spring_productosApi.Repository;

import com.utn.tp.Spring_productosApi.Model.Categoria;
import com.utn.tp.Spring_productosApi.Model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto,Long> {

    public List<Producto> findByCategoria(Categoria categoria);

}