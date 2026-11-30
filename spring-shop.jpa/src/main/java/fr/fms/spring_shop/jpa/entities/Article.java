package fr.fms.spring_shop.jpa.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Article{
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private long id;

        private String name;
        private String brand;
        private double price;

        public Article(){}

        public Article(String name, String brand, double price){
                this.name = name;
                this.brand = brand;
                this.price = price;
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

        @Override
        public String toString() {
                return "Article{" +
                        "id=" + id +
                        ", name='" + name + '\'' +
                        ", brand='" + brand + '\'' +
                        ", price=" + price +
                        '}';
        }
}