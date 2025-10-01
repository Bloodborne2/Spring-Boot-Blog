package br.senac.tads.dsw.dadospessoais.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.FutureOrPresent;
import java.time.LocalDate;

public class Publicacao {
    private Long id;

    @NotBlank(message = "Título é obrigatório")
    private String titulo;

    @NotBlank(message = "Texto é obrigatório")
    @Size(min = 10, message = "O texto deve ter no mínimo 10 caracteres")
    private String texto;

    @NotBlank(message = "Autor é obrigatório")
    private String autor;

    @NotNull(message = "Data de postagem é obrigatória")
    @FutureOrPresent(message = "A data deve ser hoje ou futura")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataPostagem;

    public Publicacao() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public LocalDate getDataPostagem() { return dataPostagem; }
    public void setDataPostagem(LocalDate dataPostagem) { this.dataPostagem = dataPostagem; }
}
