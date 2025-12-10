package it.nxtvision.model;

import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "roles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Role {
	
		    @Id
		    @GeneratedValue(strategy = GenerationType.IDENTITY)
		    private Long id;

		    private String name;

		    @ManyToMany(fetch = FetchType.EAGER)
		    @JoinTable(
		        name = "roles_privileges",
		        joinColumns = @JoinColumn(name = "role_id"),
		        inverseJoinColumns = @JoinColumn(name = "privilege_id")
		    )
		    private Set<Previllage> previllages;

		}
