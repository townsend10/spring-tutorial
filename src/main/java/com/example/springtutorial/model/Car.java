package com.example.springtutorial.model;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.annotation.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
@Document(collection = "cars") // Diz ao MongoDB que isso é uma tabela (coleção)

public class Car {
    @Id
    private String id;

    @NotBlank(message = "O modelo não pode estar em branco")
    private String model = "Ferrari F8";

    @NotBlank(message = "A cor é obrigatória")
    @Size(min = 3, message = "A cor deve ter pelo menos 3 caracteres")
    private String color = "Vermelho";

    public Car() {}

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
