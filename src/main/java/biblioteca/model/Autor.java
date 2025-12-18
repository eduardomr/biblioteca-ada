package biblioteca.model;
import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class Autor {
    private Long id;
    private String nome;
    private String nacionalidade;
    //Opcional
    private String biografia;

}
