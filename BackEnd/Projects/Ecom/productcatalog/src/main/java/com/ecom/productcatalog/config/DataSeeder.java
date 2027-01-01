package com.ecom.productcatalog.config;

import com.ecom.productcatalog.model.Category;
import com.ecom.productcatalog.model.Product;
import com.ecom.productcatalog.repository.CategoryRepository;
import com.ecom.productcatalog.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public DataSeeder(ProductRepository productRepository,
                      CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        // Clear existing data (development only)
        productRepository.deleteAll();
        categoryRepository.deleteAll();

        // =========================
        // 1. ELECTRONICS
        // =========================

        Category electronics = new Category();
        electronics.setName("Electronics");
        categoryRepository.save(electronics);

        Product laptop = new Product();
        laptop.setName("Gaming Laptop");
        laptop.setDescription(
                "High-performance laptop suitable for gaming and development."
        );
        laptop.setImageURL(
                "https://images.unsplash.com/photo-1496181133206-80ce9b88a853?auto=format&fit=crop&w=640&h=320&q=80"
        );
        laptop.setPrice(74999.0);
        laptop.setCategory(electronics);

        Product smartphone = new Product();
        smartphone.setName("Smartphone");
        smartphone.setDescription(
                "Modern smartphone with a powerful processor and excellent display."
        );
        smartphone.setImageURL(
                "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?auto=format&fit=crop&w=640&h=320&q=80"
        );
        smartphone.setPrice(29999.0);
        smartphone.setCategory(electronics);

        Product headphones = new Product();
        headphones.setName("Wireless Headphones");
        headphones.setDescription(
                "Wireless headphones with active noise cancellation."
        );
        headphones.setImageURL(
                "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&w=640&h=320&q=80"
        );
        headphones.setPrice(4999.0);
        headphones.setCategory(electronics);

        Product keyboard = new Product();
        keyboard.setName("Mechanical Keyboard");
        keyboard.setDescription(
                "RGB mechanical keyboard with tactile switches."
        );
        keyboard.setImageURL(
                "https://images.unsplash.com/photo-1587829741301-dc798b83add3?auto=format&fit=crop&w=640&h=320&q=80"
        );
        keyboard.setPrice(3499.0);
        keyboard.setCategory(electronics);

        productRepository.save(laptop);
        productRepository.save(smartphone);
        productRepository.save(headphones);
        productRepository.save(keyboard);

        // =========================
        // 2. CLOTHING
        // =========================

        Category clothing = new Category();
        clothing.setName("Clothing");
        categoryRepository.save(clothing);

        Product tshirt = new Product();
        tshirt.setName("Classic T-Shirt");
        tshirt.setDescription(
                "Comfortable cotton T-shirt suitable for everyday wear."
        );
        tshirt.setImageURL(
                "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?auto=format&fit=crop&w=640&h=320&q=80"
        );
        tshirt.setPrice(799.0);
        tshirt.setCategory(clothing);

        Product jeans = new Product();
        jeans.setName("Slim Fit Jeans");
        jeans.setDescription(
                "Stylish slim-fit denim jeans with a comfortable fit."
        );
        jeans.setImageURL(
                "https://images.unsplash.com/photo-1542272604-787c3835535d?auto=format&fit=crop&w=640&h=320&q=80"
        );
        jeans.setPrice(1999.0);
        jeans.setCategory(clothing);

        Product hoodie = new Product();
        hoodie.setName("Cotton Hoodie");
        hoodie.setDescription(
                "Warm and comfortable hoodie for casual wear."
        );
        hoodie.setImageURL(
                "https://images.unsplash.com/photo-1556821840-3a63f95609a7?auto=format&fit=crop&w=640&h=320&q=80"
        );
        hoodie.setPrice(1499.0);
        hoodie.setCategory(clothing);

        Product jacket = new Product();
        jacket.setName("Winter Jacket");
        jacket.setDescription(
                "Warm winter jacket designed for cold weather."
        );
        jacket.setImageURL(
                "https://images.unsplash.com/photo-1551028719-00167b16eac5?auto=format&fit=crop&w=640&h=320&q=80"
        );
        jacket.setPrice(2999.0);
        jacket.setCategory(clothing);

        productRepository.save(tshirt);
        productRepository.save(jeans);
        productRepository.save(hoodie);
        productRepository.save(jacket);

        // =========================
        // 3. BOOKS
        // =========================

        Category books = new Category();
        books.setName("Books");
        categoryRepository.save(books);

        Product javaBook = new Product();
        javaBook.setName("Java Programming");
        javaBook.setDescription(
                "A comprehensive introduction to Java programming."
        );
        javaBook.setImageURL(
                "https://images.unsplash.com/photo-1532012197267-da84d127e765?auto=format&fit=crop&w=640&h=320&q=80"
        );
        javaBook.setPrice(699.0);
        javaBook.setCategory(books);

        Product springBook = new Product();
        springBook.setName("Spring Boot in Action");
        springBook.setDescription(
                "Learn how to build modern backend applications with Spring Boot."
        );
        springBook.setImageURL(
                "https://images.unsplash.com/photo-1512820790803-83ca734da794?auto=format&fit=crop&w=640&h=320&q=80"
        );
        springBook.setPrice(899.0);
        springBook.setCategory(books);

        Product dsaBook = new Product();
        dsaBook.setName("Data Structures and Algorithms");
        dsaBook.setDescription(
                "A practical guide to data structures and algorithms."
        );
        dsaBook.setImageURL(
                "https://images.unsplash.com/photo-1543002588-bfa74002ed7e?auto=format&fit=crop&w=640&h=320&q=80"
        );
        dsaBook.setPrice(799.0);
        dsaBook.setCategory(books);

        Product cleanCode = new Product();
        cleanCode.setName("Clean Code");
        cleanCode.setDescription(
                "A guide to writing clean, maintainable and readable software."
        );
        cleanCode.setImageURL(
                "https://images.unsplash.com/photo-1544947950-fa07a98d237f?auto=format&fit=crop&w=640&h=320&q=80"
        );
        cleanCode.setPrice(999.0);
        cleanCode.setCategory(books);

        productRepository.save(javaBook);
        productRepository.save(springBook);
        productRepository.save(dsaBook);
        productRepository.save(cleanCode);

        // =========================
        // 4. HOME & KITCHEN
        // =========================

        Category homeKitchen = new Category();
        homeKitchen.setName("Home & Kitchen");
        categoryRepository.save(homeKitchen);

        Product coffeeMaker = new Product();
        coffeeMaker.setName("Coffee Maker");
        coffeeMaker.setDescription(
                "Automatic coffee maker for freshly brewed coffee."
        );
        coffeeMaker.setImageURL(
                "https://images.unsplash.com/photo-1495474472287-4d71bcdd2085?auto=format&fit=crop&w=640&h=320&q=80"
        );
        coffeeMaker.setPrice(2499.0);
        coffeeMaker.setCategory(homeKitchen);

        Product mixer = new Product();
        mixer.setName("Mixer Grinder");
        mixer.setDescription(
                "Powerful mixer grinder for everyday kitchen use."
        );
        mixer.setImageURL(
                "https://images.unsplash.com/photo-1570222094114-d054a817e56b?auto=format&fit=crop&w=640&h=320&q=80"
        );
        mixer.setPrice(3299.0);
        mixer.setCategory(homeKitchen);

        Product cookware = new Product();
        cookware.setName("Non-Stick Cookware Set");
        cookware.setDescription(
                "Durable non-stick cookware set for modern kitchens."
        );
        cookware.setImageURL(
                "https://images.unsplash.com/photo-1556911220-e15b29be8c8f?auto=format&fit=crop&w=640&h=320&q=80"
        );
        cookware.setPrice(3999.0);
        cookware.setCategory(homeKitchen);

        Product lamp = new Product();
        lamp.setName("LED Table Lamp");
        lamp.setDescription(
                "Adjustable LED table lamp suitable for studying and working."
        );
        lamp.setImageURL(
                "https://images.unsplash.com/photo-1507473885765-e6ed057f782c?auto=format&fit=crop&w=640&h=320&q=80"
        );
        lamp.setPrice(999.0);
        lamp.setCategory(homeKitchen);

        productRepository.save(coffeeMaker);
        productRepository.save(mixer);
        productRepository.save(cookware);
        productRepository.save(lamp);

        // =========================
        // 5. SPORTS
        // =========================

        Category sports = new Category();
        sports.setName("Sports");
        categoryRepository.save(sports);

        Product football = new Product();
        football.setName("Football");
        football.setDescription(
                "Durable football suitable for training and recreational games."
        );
        football.setImageURL(
                "https://images.unsplash.com/photo-1574629810360-7efbbe195018?auto=format&fit=crop&w=640&h=320&q=80"
        );
        football.setPrice(899.0);
        football.setCategory(sports);

        Product cricketBat = new Product();
        cricketBat.setName("Cricket Bat");
        cricketBat.setDescription(
                "Lightweight cricket bat suitable for beginners and intermediate players."
        );
        cricketBat.setImageURL(
                "https://images.unsplash.com/photo-1531415074968-036ba1b575da?auto=format&fit=crop&w=640&h=320&q=80"
        );
        cricketBat.setPrice(2499.0);
        cricketBat.setCategory(sports);

        Product basketball = new Product();
        basketball.setName("Basketball");
        basketball.setDescription(
                "Official-size basketball with durable outdoor construction."
        );
        basketball.setImageURL(
                "https://images.unsplash.com/photo-1519861531473-9200262188bf?auto=format&fit=crop&w=640&h=320&q=80"
        );
        basketball.setPrice(1299.0);
        basketball.setCategory(sports);

        Product badminton = new Product();
        badminton.setName("Badminton Racket");
        badminton.setDescription(
                "Lightweight badminton racket designed for speed and control."
        );
        badminton.setImageURL(
                "https://images.unsplash.com/photo-1626224583764-f87db24ac4ea?auto=format&fit=crop&w=640&h=320&q=80"
        );
        badminton.setPrice(1799.0);
        badminton.setCategory(sports);

        productRepository.save(football);
        productRepository.save(cricketBat);
        productRepository.save(basketball);
        productRepository.save(badminton);

        System.out.println("======================================");
        System.out.println("Product catalog data seeded successfully!");
        System.out.println("Categories created: 5");
        System.out.println("Products created: 20");
        System.out.println("======================================");
    }
}