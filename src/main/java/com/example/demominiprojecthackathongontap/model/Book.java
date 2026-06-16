package com.example.demominiprojecthackathongontap.model;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "books")
@Data
@NoArgsConstructor
@AllArgsConstructor
@JacksonXmlRootElement(localName = "book")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    @NotBlank(message = "tiêu đề không không được để trống")
    @Column(nullable = false)
    private String title;

    @NotBlank(message = "tác giả không được để trống")
    @Column(nullable = false)
    private String author;

    @NotNull(message = "Năm xuất bản không được để trống")
    @Positive(message = "Năm xuất bản phải lớn hơn 0")
    private int publishedYear;

    @NotNull(message = "Số lượng không được để trống")
    @Positive(message = "Số lượng phải lớn hơn 0")
    private int quantity;
}