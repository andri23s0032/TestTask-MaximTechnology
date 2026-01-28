package com.documentsapp.service;

import com.documentsapp.model.*;
import org.junit.jupiter.api.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тестирование DocumentRepository")
class DocumentRepositoryTest {
    
    private DocumentRepository repository;
    
    private Invoice testInvoice;
    private Payment testPayment;
    private PaymentRequest testRequest;
    
    @BeforeEach
    void setUp() {
        repository = new DocumentRepository();
        
        testInvoice = new Invoice(
            "INV-001",
            LocalDate.of(2023, 10, 15),
            "Иванов И.И.",
            15000.50,
            "USD",
            75.50,
            "Ноутбук",
            1.0
        );
        
        testPayment = new Payment(
            "PAY-001",
            LocalDate.of(2023, 10, 16),
            "Петров П.П.",
            10000.0,
            "Сидоров С.С."
        );
        
        testRequest = new PaymentRequest(
            "REQ-001",
            LocalDate.of(2023, 10, 17),
            "Сидоров С.С.",
            "ООО Поставщик",
            5000.0,
            "EUR",
            85.0,
            100.0
        );
    }
    
    @Test
    @DisplayName("Добавление и получение документов")
    void testAddAndGetDocuments() {
        assertTrue(repository.getAllDocuments().isEmpty());
        
        repository.addDocument(testInvoice);
        repository.addDocument(testPayment);
        repository.addDocument(testRequest);
        
        List<Document> documents = repository.getAllDocuments();
        assertEquals(3, documents.size());
        
        assertTrue(documents.stream().anyMatch(d -> d.getType().equals("Накладная")));
        assertTrue(documents.stream().anyMatch(d -> d.getType().equals("Платёжка")));
        assertTrue(documents.stream().anyMatch(d -> d.getType().equals("Заявка на оплату")));
    }
    
    @Test
    @DisplayName("Удаление документов")
    void testRemoveDocuments() {
        repository.addDocument(testInvoice);
        repository.addDocument(testPayment);
        repository.addDocument(testRequest);
        
        assertEquals(3, repository.getAllDocuments().size());
        
        List<Document> toRemove = Arrays.asList(testPayment);
        repository.removeDocuments(toRemove);
        
        List<Document> remaining = repository.getAllDocuments();
        assertEquals(2, remaining.size());
        assertFalse(remaining.contains(testPayment));
        assertTrue(remaining.contains(testInvoice));
        assertTrue(remaining.contains(testRequest));
        
        repository.removeDocuments(remaining);
        assertTrue(repository.getAllDocuments().isEmpty());
    }
    
    @Test
    @DisplayName("Проверка что getAllDocuments возвращает копию")
    void testGetAllDocumentsReturnsCopy() {
        repository.addDocument(testInvoice);
        
        List<Document> documents = repository.getAllDocuments();
        assertEquals(1, documents.size());
        
        documents.clear();
        
        assertEquals(1, repository.getAllDocuments().size());
    }
    
    @Test
    @DisplayName("Добавление null документа")
    void testAddNullDocument() {
        repository.addDocument(null);
        
        assertDoesNotThrow(() -> repository.addDocument(null));
    }
    
    @Test
    @DisplayName("Удаление из пустого репозитория")
    void testRemoveFromEmptyRepository() {
        List<Document> emptyList = Arrays.asList();
        
        assertDoesNotThrow(() -> repository.removeDocuments(emptyList));
        assertTrue(repository.getAllDocuments().isEmpty());
    }
    
    @Test
    @DisplayName("Многократное добавление одинаковых документов")
    void testAddDuplicateDocuments() {
        repository.addDocument(testInvoice);
        repository.addDocument(testInvoice);
        repository.addDocument(testInvoice);
        
        assertEquals(3, repository.getAllDocuments().size());
    }
    
    @Test
    @DisplayName("Проверка порядка добавления документов")
    void testDocumentOrder() {
        repository.addDocument(testInvoice);
        repository.addDocument(testPayment);
        repository.addDocument(testRequest);
        
        List<Document> documents = repository.getAllDocuments();
        
        assertEquals("Накладная", documents.get(0).getType());
        assertEquals("Платёжка", documents.get(1).getType());
        assertEquals("Заявка на оплату", documents.get(2).getType());
    }
}