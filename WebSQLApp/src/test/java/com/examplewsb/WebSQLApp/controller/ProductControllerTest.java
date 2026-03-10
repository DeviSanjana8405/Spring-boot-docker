//package com.examplewsb.WebSQLApp.controller;
//
//import com.examplewsb.WebSQLApp.model.Product;
//import com.examplewsb.WebSQLApp.service.ProductService;
//import com.examplewsb.WebSQLApp.controller.ProductController;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.Mockito;
//import org.mockito.MockitoAnnotations;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.http.MediaType;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.setup.MockMvcBuilders;
//
//import java.util.Collections;
//
//import static org.mockito.ArgumentMatchers.*;
//import static org.mockito.Mockito.*;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//@ExtendWith(MockitoExtension.class)
//public class ProductControllerTest {
//
//    private MockMvc mockMvc;
//
//    @Mock
//    private ProductService productService;
//
//    @InjectMocks
//    private ProductController productController;
//
//    private Product sampleProduct;
//
//    @BeforeEach
//    public void setup() {
//        MockitoAnnotations.openMocks(this);
//        mockMvc = MockMvcBuilders.standaloneSetup(productController).build();
//        sampleProduct = new Product("Test Product", 100, "Sample description");
//        sampleProduct.setProdId(1); // Set ID if needed for assertions
//    }
//
//
//    @Test
//    public void testGetAllProducts() throws Exception {
//        Mockito.when(productService.getProducts()).thenReturn(Collections.singletonList(sampleProduct));
//
//        mockMvc.perform(get("/products/"))
//                .andExpect(status().isOk())
//                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
//                .andExpect(jsonPath("$[0].prodId").value(sampleProduct.getProdId()))
//                .andExpect(jsonPath("$[0].prodName").value(sampleProduct.getProdName()))
//                .andExpect(jsonPath("$[0].price").value(sampleProduct.getPrice()))
//                .andExpect(jsonPath("$[0].description").value(sampleProduct.getDescription()));
//    }
//
//    @Test
//    public void testGetProductById_ValidId() throws Exception {
//        Mockito.when(productService.getProductById(anyInt())).thenReturn(sampleProduct);
//
//        mockMvc.perform(get("/products/{prodId}", sampleProduct.getProdId()))
//                .andExpect(status().isOk())
//                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
//                .andExpect(jsonPath("$.prodId").value(sampleProduct.getProdId()))
//                .andExpect(jsonPath("$.prodName").value(sampleProduct.getProdName()))
//                .andExpect(jsonPath("$.price").value(sampleProduct.getPrice()))
//                .andExpect(jsonPath("$.description").value(sampleProduct.getDescription()));
//    }
//
//    @Test
//    public void testGetProductById_InvalidId() throws Exception {
//        Mockito.when(productService.getProductById(anyInt())).thenReturn(null);
//
//        mockMvc.perform(get("/products/{prodId}", -1))
//                .andExpect(status().isOk())
//                .andExpect(content().string(""));
//    }
//
//    @Test
//    public void testGetProductById_InvalidFormat() throws Exception {
//        mockMvc.perform(get("/products/abc"))
//                .andExpect(status().isBadRequest());
//    }
//
//    @Test
//    public void testGetAllProducts_EmptyList() throws Exception {
//        Mockito.when(productService.getProducts()).thenReturn(Collections.emptyList());
//
//        mockMvc.perform(get("/products/"))
//                .andExpect(status().isOk())
//                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
//                .andExpect(jsonPath("$").isEmpty());
//    }
//
//    @Test
//    public void testGetProductById_FloatId() throws Exception {
//        mockMvc.perform(get("/products/1.5"))
//                .andExpect(status().isBadRequest());
//    }
//
//
//    @Test
//    void testAddProduct_ValidInput() throws Exception {
//        Product requestProduct = new Product("Product", 5667, "description");
//        String productJson = new ObjectMapper().writeValueAsString(requestProduct);
//
//        doNothing().when(productService).addProduct(any(Product.class));
//
//        mockMvc.perform(post("/products/")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(productJson))
//                .andExpect(status().isOk())
//                .andExpect(content().string("Product added successfully"));
//
//        verify(productService).addProduct(any(Product.class));
//    }
//
//    @Test
//    void testAddProduct_InvalidInput() throws Exception {
//        Product invalidProduct = new Product("", 0, "desc"); // Blank name triggers @NotBlank
//        String productJson = new ObjectMapper().writeValueAsString(invalidProduct);
//
//        mockMvc.perform(post("/products/")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(productJson))
//                .andExpect(status().isBadRequest())
//                .andExpect(content().string("Invalid product data"));
//    }
//
//    @Test
//    void testAddProduct_DuplicateProduct() throws Exception {
//        Product duplicateProduct = new Product("Test Product", 100, "Sample description");
//        duplicateProduct.setProdId(1);
//        String productJson = new ObjectMapper().writeValueAsString(duplicateProduct);
//
//        doThrow(new IllegalArgumentException("Product already exists"))
//                .when(productService).addProduct(any(Product.class));
//
//        mockMvc.perform(post("/products/")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(productJson))
//                .andExpect(status().isBadRequest())
//                .andExpect(content().string("Product already exists"));
//
//        verify(productService).addProduct(any(Product.class));
//    }
//
//    @Test
//    void testUpdateProduct_ValidInput() throws Exception {
//        Product updatedProduct = new Product("Updated Product", 200, "Updated description");
//        updatedProduct.setProdId(1); // Set ID manually
//        String productJson = new ObjectMapper().writeValueAsString(updatedProduct);
//
//        doNothing().when(productService).updateProduct(any(Product.class));
//
//        mockMvc.perform(put("/products/")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(productJson))
//                .andExpect(status().isOk())
//                .andExpect(content().string("Product updated successfully"));
//
//        verify(productService).updateProduct(any(Product.class));
//    }
//
//    @Test
//    void testUpdateProduct_InvalidInput() throws Exception {
//        Product invalidProduct = new Product("", 200, "desc"); // Blank name triggers @NotBlank
//        invalidProduct.setProdId(1);
//        String productJson = new ObjectMapper().writeValueAsString(invalidProduct);
//
//        mockMvc.perform(put("/products/")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(productJson))
//                .andExpect(status().isBadRequest())
//                .andExpect(content().string("Invalid product data"));
//    }
//
//    @Test
//    void testUpdateProduct_NonExistentProduct() throws Exception {
//        Product nonExistentProduct = new Product("Non-Existent Product", 300, "description");
//        nonExistentProduct.setProdId(999);
//        String productJson = new ObjectMapper().writeValueAsString(nonExistentProduct);
//
//        doThrow(new IllegalArgumentException("Product not found"))
//                .when(productService).updateProduct(any(Product.class));
//
//        mockMvc.perform(put("/products/")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(productJson))
//                .andExpect(status().isBadRequest())
//                .andExpect(content().string("Product not found"));
//    }
//
//    @Test
//    void testDeleteProduct_ValidId() throws Exception {
//        doNothing().when(productService).deleteProduct(sampleProduct.getProdId());
//
//        mockMvc.perform(delete("/products/{prodId}", sampleProduct.getProdId()))
//                .andExpect(status().isOk())
//                .andExpect(content().string("Product deleted successfully"));
//
//        verify(productService).deleteProduct(sampleProduct.getProdId());
//    }
//
//    @Test
//    void testDeleteProduct_InvalidId() throws Exception {
//        int invalidProductId = -1;
//
//        doThrow(new IllegalArgumentException("Product not found"))
//                .when(productService).deleteProduct(eq(invalidProductId));
//
//        mockMvc.perform(delete("/products/{prodId}", invalidProductId))
//                .andExpect(status().isBadRequest())
//                .andExpect(content().string("Product not found"));
//
//        verify(productService).deleteProduct(eq(invalidProductId));
//    }
//
//
////
//    //search test cases
//
//    @Test
//    void testSearch_ValidKeyword() throws Exception {
//        String keyword = "Test";
//        when(productService.searchProducts(keyword))
//                .thenReturn(Collections.singletonList(sampleProduct));
//
//        mockMvc.perform(get("/products/search-by-name")
//                        .param("keyword", keyword))
//                .andExpect(status().isOk())
//                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
//                .andExpect(jsonPath("$[0].prodId").value(sampleProduct.getProdId()))
//                .andExpect(jsonPath("$[0].prodName").value(sampleProduct.getProdName()))
//                .andExpect(jsonPath("$[0].price").value(sampleProduct.getPrice()))
//                .andExpect(jsonPath("$[0].description").value(sampleProduct.getDescription()));
//    }
//
//
//    @Test
//    void testSearch_InvalidKeyword() throws Exception {
//        String keyword = "Invalid";
//        when(productService.searchProducts(keyword))
//                .thenReturn(Collections.emptyList());
//
//        mockMvc.perform(get("/products/search-by-name")
//                        .param("keyword", keyword))
//                .andExpect(status().isOk())
//                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
//                .andExpect(jsonPath("$").isEmpty());
//    }
//
//    @Test
//    void testSearch_EmptyKeyword() throws Exception {
//        String keyword = "";
//        when(productService.searchProducts(keyword))
//                .thenReturn(Collections.emptyList());
//
//        mockMvc.perform(get("/products/search-by-name")
//                        .param("keyword", keyword))
//                .andExpect(status().isOk())
//                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
//                .andExpect(jsonPath("$").isEmpty());
//    }
//
//    @Test
//    void testSearch_NullKeyword() throws Exception {
//        mockMvc.perform(get("/products/search-by-name"))
//                .andExpect(status().isBadRequest());
//    }
//
//    @Test
//    void testFilter_ValidRange() throws Exception {
//        double min = 100.0;
//        double max = 200.0;
//
//        Mockito.when(productService.filterProductsByPrice(min, max))
//                .thenReturn(Collections.singletonList(sampleProduct));
//
//        mockMvc.perform(get("/products/filter")
//                        .param("min", String.valueOf(min))
//                        .param("max", String.valueOf(max)))
//                .andExpect(status().isOk())
//                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
//                .andExpect(jsonPath("$[0].prodId").value(sampleProduct.getProdId()))
//                .andExpect(jsonPath("$[0].prodName").value(sampleProduct.getProdName()))
//                .andExpect(jsonPath("$[0].price").value(sampleProduct.getPrice()))
//                .andExpect(jsonPath("$[0].description").value(sampleProduct.getDescription()));
//    }
//
//    @Test
//    void testFilter_NoProductsInRange() throws Exception {
//        double min = 1000.0;
//        double max = 2000.0;
//
//        Mockito.when(productService.filterProductsByPrice(min, max))
//                .thenReturn(Collections.emptyList());
//
//        mockMvc.perform(get("/products/filter")
//                        .param("min", String.valueOf(min))
//                        .param("max", String.valueOf(max)))
//                .andExpect(status().isOk())
//                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
//                .andExpect(jsonPath("$").isEmpty());
//    }
//
//    @Test
//    void testFilter_InvalidRange() throws Exception {
//        double min = 200.0;
//        double max = 100.0;
//
//        Mockito.when(productService.filterProductsByPrice(min, max))
//                .thenReturn(Collections.emptyList());
//
//        mockMvc.perform(get("/products/filter")
//                        .param("min", String.valueOf(min))
//                        .param("max", String.valueOf(max)))
//                .andExpect(status().isOk())
//                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
//                .andExpect(jsonPath("$").isEmpty());
//    }
//
//    @Test
//    void testFilter_NonNumericRange() throws Exception {
//        mockMvc.perform(get("/products/filter")
//                        .param("min", "abc")
//                        .param("max", "xyz"))
//                .andExpect(status().isBadRequest());
//    }
//    @Test
//    void testSort_ValidParams() throws Exception {
//        String sortBy = "price";
//        boolean asc = true;
//
//        Mockito.when(productService.getAllSorted(sortBy, asc))
//                .thenReturn(Collections.singletonList(sampleProduct));
//
//        mockMvc.perform(get("/products/sort")
//                        .param("sortBy", sortBy)
//                        .param("asc", String.valueOf(asc)))
//                .andExpect(status().isOk())
//                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
//                .andExpect(jsonPath("$[0].prodId").value(sampleProduct.getProdId()))
//                .andExpect(jsonPath("$[0].prodName").value(sampleProduct.getProdName()))
//                .andExpect(jsonPath("$[0].price").value(sampleProduct.getPrice()))
//                .andExpect(jsonPath("$[0].description").value(sampleProduct.getDescription()));
//    }
//
//    @Test
//    void testSort_InvalidSortBy() throws Exception {
//        String sortBy = "invalidField";
//        boolean asc = true;
//
//        Mockito.when(productService.getAllSorted(sortBy, asc))
//                .thenReturn(Collections.emptyList());
//
//        mockMvc.perform(get("/products/sort")
//                        .param("sortBy", sortBy)
//                        .param("asc", String.valueOf(asc)))
//                .andExpect(status().isOk())
//                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
//                .andExpect(jsonPath("$").isEmpty());
//    }
//
//    @Test
//    void testSort_MissingParams() throws Exception {
//        mockMvc.perform(get("/products/sort"))
//                .andExpect(status().isBadRequest());
//    }
//
//}