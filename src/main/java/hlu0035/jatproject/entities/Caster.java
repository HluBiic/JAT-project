package hlu0035.jatproject.entities;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@Entity
@EqualsAndHashCode(callSuper = true) //equals a hash sa zavola v user triede
public class Caster extends Person {
	private String casterName;
}
