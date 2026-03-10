//
//package com.examplewsb.WebSQLApp.service;
//
//import com.examplewsb.WebSQLApp.model.AuditLog;
//import com.examplewsb.WebSQLApp.model.Product;
//import com.examplewsb.WebSQLApp.repository.AuditLogRepository;
//import com.examplewsb.WebSQLApp.repository.ProductRepository;
//import com.examplewsb.WebSQLApp.service.ProductService;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//
//import static org.mockito.Mockito.*;
//
//class ProductServiceTest {
//
//    @Mock
//    private ProductRepository productRepository;
//    @Mock
//    private AuditLogRepository auditLogRepository;
//
//    @InjectMocks
//    private ProductService productService;
//
//    public ProductServiceTest() {
//        MockitoAnnotations.openMocks(this);
//    }
//
//    @Test
//    void testAddProductCreatesAuditLog() {
//        Product prod = new Product("Test", 0, "desc");
//        prod.setProdName("Test");
//        when(productRepository.save(any(Product.class))).thenReturn(prod);
//
//        productService.addProduct(prod);
//
//        verify(auditLogRepository, times(1)).save(any(AuditLog.class));
//    }
//}