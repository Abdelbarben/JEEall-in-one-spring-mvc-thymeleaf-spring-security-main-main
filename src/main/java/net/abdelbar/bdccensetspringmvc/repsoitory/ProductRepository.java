package net.abdelbar.bdccensetspringmvc.repsoitory;

import net.abdelbar.bdccensetspringmvc.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
