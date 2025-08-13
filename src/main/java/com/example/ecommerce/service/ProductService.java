package com.example.ecommerce.service;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ecommerce.repository.CategoryRepository;
import com.example.ecommerce.repository.ProdutRepository;
import com.example.ecommerce.model.Product;

@Service
public class ProductService {

	@Autowired
	private ProdutRepository productRepository;
	
	@Autowired
	private CategoryService categoryService;
	
	@Autowired
	private TagService tagService;
	
	public Product createProduct(Product product, Long categoryId, List<Long> tagIds) {
		
		product.setCategory(categoryService.get(categoryId));
		product.setTags(Set.copyOf(tagService.getByIds(tagIds)));
		
		return productRepository.save(product);
	}
	
	//Read
	public List<Product> getAllProducts(){
		return productRepository.findAll();
	}
	
	 public Product getProductById(Long id) {
	        return productRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Product not found"));
	    }

	    public Product updateProduct(Long id, Product updatedProduct) {
	        Product existing = getProductById(id);
	        existing.setName(updatedProduct.getName());
	        existing.setPrice(updatedProduct.getPrice());
	        existing.setQuantity(updatedProduct.getQuantity());
	        return productRepository.save(existing);
	    }

	    public void deleteProduct(Long id) {
	        if (!productRepository.existsById(id)) {
	            throw new RuntimeException("Product not found");
	        }
	        productRepository.deleteById(id);
	    }

}
