package hlu0035.jatproject.entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.Data;
import lombok.EqualsAndHashCode;

//loged in user which will be able to view matches and add them to favourites
@Data
@Entity
@EqualsAndHashCode(callSuper = true) //equals a hash sa zavola v user triede
public class Member extends Person {

	@ManyToMany
	private List<Match> favMatches;
}