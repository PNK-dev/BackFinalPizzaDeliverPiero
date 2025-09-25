package com.pizza.pizzaback.infrastructure.config;

import com.pizza.pizzaback.infrastructure.persistence.entity.*;
import com.pizza.pizzaback.infrastructure.persistence.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("dev")
public class DevDataSeeder {

    @Bean
    CommandLineRunner seedData(
            CategoriaProductoRepository categoriaRepo,
            ProductoRepository productoRepo,
            TamanioPizzaRepository tamanioRepo,
            TipoMasaRepository tipoMasaRepo,
            IngredienteRepository ingredienteRepo,
            ClienteRepository clienteRepo,
            MetodoPagoRepository metodoPagoRepo,
            EstadoPedidoRepository estadoPedidoRepo
    ) {
        return args -> {
            if (categoriaRepo.count() == 0) {
                CategoriaProductoEntity cat = new CategoriaProductoEntity();
                cat.setNombre("Pizzas");
                categoriaRepo.save(cat);

                ProductoEntity prod = new ProductoEntity();
                prod.setCategoria(cat);
                prod.setNombre("Margarita");
                prod.setDescripcion("Clásica con albahaca");
                prod.setPrecio(25.0);
                productoRepo.save(prod);
            }

            if (tamanioRepo.count() == 0) {
                TamanioPizzaEntity med = new TamanioPizzaEntity();
                med.setNombre("Mediana");
                med.setDescripcion("8 porciones");
                med.setPrecioExtra(2.5);
                tamanioRepo.save(med);

                TamanioPizzaEntity gra = new TamanioPizzaEntity();
                gra.setNombre("Grande");
                gra.setDescripcion("12 porciones");
                gra.setPrecioExtra(4.0);
                tamanioRepo.save(gra);
            }

            if (tipoMasaRepo.count() == 0) {
                TipoMasaEntity delgada = new TipoMasaEntity();
                delgada.setNombre("Delgada");
                delgada.setDescripcion("Crujiente");
                delgada.setPrecioExtra(1.0);
                tipoMasaRepo.save(delgada);
            }

            if (ingredienteRepo.count() == 0) {
                IngredienteEntity queso = new IngredienteEntity();
                queso.setNombre("Extra Queso");
                queso.setPrecioExtra(1.5);
                ingredienteRepo.save(queso);
            }

            if (clienteRepo.count() == 0) {
                ClienteEntity cliente = new ClienteEntity();
                cliente.setNombres("Juan Pérez");
                cliente.setTelefono("555-123");
                cliente.setDireccion("Calle 1");
                clienteRepo.save(cliente);
            }

            if (metodoPagoRepo.count() == 0) {
                MetodoPagoEntity mp = new MetodoPagoEntity();
                mp.setNombre("Efectivo");
                metodoPagoRepo.save(mp);
            }

            if (estadoPedidoRepo.count() == 0) {
                EstadoPedidoEntity ep = new EstadoPedidoEntity();
                ep.setNombre("CREADO");
                estadoPedidoRepo.save(ep);
            }
        };
    }
}
