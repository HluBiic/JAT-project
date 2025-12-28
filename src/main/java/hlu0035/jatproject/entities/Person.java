package hlu0035.jatproject.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Inheritance(strategy = InheritanceType.JOINED)
//abstraktna bude mapovana do DB tabulky ktora bude obsahovat tieto 2 atributy
//a zaroven bude obsahovat FK do tabuliek player a admin kde bude mat kazda 
//vlastne atributy
public abstract class Person {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@EqualsAndHashCode.Include
	private long id;
	
	private String username;
	private String password;
	//spring vygeneruje vlastne heslo. meno je vzdy "user"
}
