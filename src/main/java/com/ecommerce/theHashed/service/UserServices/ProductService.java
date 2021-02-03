package com.ecommerce.theHashed.service.UserServices;

import java.sql.SQLException;
import java.util.List;

import org.springframework.stereotype.Service;
import com.ecommerce.theHashed.model.Product;

@Service
public interface ProductService {

	List<Product> getAllProduct();

	List<Product> getAllProductByCollection(String productName);

	List<Product> getAddProduct() throws SQLException;

}
