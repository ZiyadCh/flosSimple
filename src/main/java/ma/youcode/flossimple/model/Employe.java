package ma.youcode.flossimple.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Employe extends Utilisateur {

    private String statut;

    @OneToMany(mappedBy = "employe", fetch = FetchType.LAZY)
    private Set<NoteDeFrais> notesDeFrais = new HashSet<>();
}
