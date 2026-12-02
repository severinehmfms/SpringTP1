package fr.fms.spring_shop_jpa.entities;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Optional;

@Entity
public class Article implements Serializable {
        //private static final long serialVersionUID = 1L;
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private long id;
        private String name;
        private String description;
        private String brand;
        private double price;

        @ManyToOne
        private Category category;      //plusieurs articles sont liés à une seule catégorie

        public Article(){}

        public Article(String name, String brand, double price, String description, Category category){
                this.name = name;
                this.brand = brand;
                this.price = price;
                this.description = description;
                this.category = category;
        }

        public String getName() {
                return name;
        }

        public void setName(String name) {
                this.name = name;
        }

        public String getBrand() {
                return brand;
        }

        public void setBrand(String brand) {
                this.brand = brand;
        }

        public double getPrice() {
                return price;
        }

        public void setPrice(double price) {
                this.price = price;
        }

        public long getId() {
                return id;
        }

        public String getDescription() {
                return description;
        }

        public void setDescription(String description) {
                this.description = description;
        }

        public Category getCategory() {
                return category;
        }

        public void setCategory(Category category) {
                this.category = category;
        }

        @Override
        public String toString() {
                return "Article{" +
                        "id=" + id +
                        ", name='" + name + '\'' +
                        ", brand='" + brand + '\'' +
                        ", price=" + price +
                        ", category=" + category.getName() +
                        '}';
        }
}