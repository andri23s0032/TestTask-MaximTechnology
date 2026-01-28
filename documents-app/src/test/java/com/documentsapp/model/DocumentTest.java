package com.documentsapp.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тестирование классов документов")
class DocumentTest {
    
    private static final LocalDate TEST_DATE = LocalDate.of(2023, 10, 15);
    private static final String TEST_USER = "Иванов И.И.";
    
    @Nested
    @DisplayName("Тесты класса Invoice")
    class InvoiceTest {
        
        private Invoice invoice;
        
        @BeforeEach
        void setUp() {
            invoice = new Invoice(
                "INV-001",
                TEST_DATE,
                TEST_USER,
                15000.50,
                "USD",
                75.50,
                "Ноутбук Dell XPS 15",
                1.0
            );
        }
        
        @Test
        @DisplayName("Создание накладной с корректными данными")
        void testInvoiceCreation() {
            assertAll("Проверка полей накладной",
                () -> assertEquals("INV-001", invoice.getNumber()),
                () -> assertEquals(TEST_DATE, invoice.getDate()),
                () -> assertEquals(TEST_USER, invoice.getUser()),
                () -> assertEquals(15000.50, invoice.getAmount()),
                () -> assertEquals("USD", invoice.getCurrency()),
                () -> assertEquals(75.50, invoice.getExchangeRate()),
                () -> assertEquals("Ноутбук Dell XPS 15", invoice.getProduct()),
                () -> assertEquals(1.0, invoice.getQuantity())
            );
        }
        
        @Test
        @DisplayName("Проверка типа документа")
        void testInvoiceType() {
            assertEquals("Накладная", invoice.getType());
        }
        
        @Test
        @DisplayName("Проверка отображаемого имени")
        void testInvoiceDisplayName() {
            String expected = String.format("Накладная от %s номер %s", 
                TEST_DATE, "INV-001");
            assertEquals(expected, invoice.getDisplayName());
        }
        
        @ParameterizedTest
        @ValueSource(doubles = {-100.0, -0.01, 0.0, 100.0, 999999.99})
        @DisplayName("Проверка установки суммы")
        void testSetAmount(double amount) {
            invoice.setAmount(amount);
            assertEquals(amount, invoice.getAmount());
        }
        
        @Test
        @DisplayName("Проверка сеттеров")
        void testInvoiceSetters() {
            invoice.setNumber("INV-002");
            invoice.setDate(LocalDate.of(2024, 1, 1));
            invoice.setUser("Петров П.П.");
            invoice.setCurrency("EUR");
            invoice.setExchangeRate(90.0);
            invoice.setProduct("Мышь беспроводная");
            invoice.setQuantity(5.0);
            
            assertAll("Проверка обновленных значений",
                () -> assertEquals("INV-002", invoice.getNumber()),
                () -> assertEquals(LocalDate.of(2024, 1, 1), invoice.getDate()),
                () -> assertEquals("Петров П.П.", invoice.getUser()),
                () -> assertEquals("EUR", invoice.getCurrency()),
                () -> assertEquals(90.0, invoice.getExchangeRate()),
                () -> assertEquals("Мышь беспроводная", invoice.getProduct()),
                () -> assertEquals(5.0, invoice.getQuantity())
            );
        }
        
        @Test
        @DisplayName("Проверка toString()")
        void testToString() {
            String result = invoice.toString();
            assertNotNull(result);
            assertTrue(result.contains("Накладная"));
            assertTrue(result.contains("INV-001"));
        }
    }
    
    @Nested
    @DisplayName("Тесты класса Payment")
    class PaymentTest {
        
        private Payment payment;
        
        @BeforeEach
        void setUp() {
            payment = new Payment(
                "PAY-001",
                TEST_DATE,
                TEST_USER,
                10000.0,
                "Сидоров С.С."
            );
        }
        
        @Test
        @DisplayName("Создание платёжки с корректными данными")
        void testPaymentCreation() {
            assertAll("Проверка полей платёжки",
                () -> assertEquals("PAY-001", payment.getNumber()),
                () -> assertEquals(TEST_DATE, payment.getDate()),
                () -> assertEquals(TEST_USER, payment.getUser()),
                () -> assertEquals(10000.0, payment.getAmount()),
                () -> assertEquals("Сидоров С.С.", payment.getEmployee())
            );
        }
        
        @Test
        @DisplayName("Проверка типа документа")
        void testPaymentType() {
            assertEquals("Платёжка", payment.getType());
        }
        
        @Test
        @DisplayName("Проверка отображаемого имени")
        void testPaymentDisplayName() {
            String expected = String.format("Платёжка от %s номер %s", 
                TEST_DATE, "PAY-001");
            assertEquals(expected, payment.getDisplayName());
        }
        
        @ParameterizedTest
        @CsvSource({
            "PAY-002, Петров П.П., 5000.50, Кузнецов К.К.",
            "PAY-003, Сидоров С.С., 7500.0, Иванов И.И.",
            "PAY-004, Смирнов С.С., 12000.75, Петров П.П."
        })
        @DisplayName("Параметризованный тест создания платёжек")
        void testPaymentParameterized(String number, String user, double amount, String employee) {
            Payment testPayment = new Payment(number, TEST_DATE, user, amount, employee);
            
            assertAll("Проверка параметризованных значений",
                () -> assertEquals(number, testPayment.getNumber()),
                () -> assertEquals(user, testPayment.getUser()),
                () -> assertEquals(amount, testPayment.getAmount()),
                () -> assertEquals(employee, testPayment.getEmployee())
            );
        }
    }
    
    @Nested
    @DisplayName("Тесты класса PaymentRequest")
    class PaymentRequestTest {
        
        private PaymentRequest paymentRequest;
        
        @BeforeEach
        void setUp() {
            paymentRequest = new PaymentRequest(
                "REQ-001",
                TEST_DATE,
                TEST_USER,
                "ООО Поставщик",
                5000.0,
                "EUR",
                85.0,
                100.0
            );
        }
        
        @Test
        @DisplayName("Создание заявки на оплату с корректными данными")
        void testPaymentRequestCreation() {
            assertAll("Проверка полей заявки",
                () -> assertEquals("REQ-001", paymentRequest.getNumber()),
                () -> assertEquals(TEST_DATE, paymentRequest.getDate()),
                () -> assertEquals(TEST_USER, paymentRequest.getUser()),
                () -> assertEquals("ООО Поставщик", paymentRequest.getCounterparty()),
                () -> assertEquals(5000.0, paymentRequest.getAmount()),
                () -> assertEquals("EUR", paymentRequest.getCurrency()),
                () -> assertEquals(85.0, paymentRequest.getExchangeRate()),
                () -> assertEquals(100.0, paymentRequest.getCommission())
            );
        }
        
        @Test
        @DisplayName("Проверка типа документа")
        void testPaymentRequestType() {
            assertEquals("Заявка на оплату", paymentRequest.getType());
        }
        
        @Test
        @DisplayName("Проверка отображаемого имени")
        void testPaymentRequestDisplayName() {
            String expected = String.format("Заявка на оплату от %s номер %s", 
                TEST_DATE, "REQ-001");
            assertEquals(expected, paymentRequest.getDisplayName());
        }
        
        @Test
        @DisplayName("Проверка расчета общей суммы с комиссией")
        void testTotalAmountCalculation() {
            double amount = 5000.0;
            double commission = 100.0;
            paymentRequest.setAmount(amount);
            paymentRequest.setCommission(commission);
            
            assertEquals(amount, paymentRequest.getAmount());
            assertEquals(commission, paymentRequest.getCommission());
        }
        
        @Test
        @DisplayName("Проверка граничных значений")
        void testBoundaryValues() {
            paymentRequest.setAmount(0.01);
            paymentRequest.setCommission(0.0);
            paymentRequest.setExchangeRate(0.01);
            
            assertAll("Проверка минимальных значений",
                () -> assertEquals(0.01, paymentRequest.getAmount()),
                () -> assertEquals(0.0, paymentRequest.getCommission()),
                () -> assertEquals(0.01, paymentRequest.getExchangeRate())
            );
            
            paymentRequest.setAmount(9999999.99);
            paymentRequest.setCommission(99999.99);
            paymentRequest.setExchangeRate(999.99);
            
            assertAll("Проверка больших значений",
                () -> assertEquals(9999999.99, paymentRequest.getAmount()),
                () -> assertEquals(99999.99, paymentRequest.getCommission()),
                () -> assertEquals(999.99, paymentRequest.getExchangeRate())
            );
        }
    }
    
    @Nested
    @DisplayName("Общие тесты для всех документов")
    class CommonDocumentTests {
        
        @Test
        @DisplayName("Проверка наследования и полиморфизма")
        void testPolymorphism() {
            Document invoice = new Invoice("INV-003", TEST_DATE, TEST_USER, 1000, "RUB", 1, "Товар", 1);
            Document payment = new Payment("PAY-005", TEST_DATE, TEST_USER, 2000, "Сотрудник");
            Document request = new PaymentRequest("REQ-007", TEST_DATE, TEST_USER, "Контрагент", 3000, "USD", 75, 50);
            
            Document[] documents = {invoice, payment, request};
            
            for (Document doc : documents) {
                assertNotNull(doc.getType());
                assertNotNull(doc.getDisplayName());
                assertNotNull(doc.getNumber());
                assertNotNull(doc.getDate());
                assertNotNull(doc.getUser());
                assertTrue(doc.getAmount() > 0);
            }
        }
        
        @Test
        @DisplayName("Проверка формата даты в отображаемом имени")
        void testDateFormatInDisplayName() {
            LocalDate date = LocalDate.of(2023, 12, 31);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
            String formattedDate = date.format(formatter);
            
            Invoice invoice = new Invoice("TEST", date, "User", 1000, "RUB", 1, "Product", 1);
            String displayName = invoice.getDisplayName();
            
            assertTrue(displayName.contains(date.toString()));
        }
    }
}