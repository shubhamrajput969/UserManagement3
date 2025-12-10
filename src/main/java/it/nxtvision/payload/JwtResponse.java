package it.nxtvision.payload;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JwtResponse {
	
	    private Long id;
		private String name;
		private LocalDate creationDate;
		private LocalDate updationDate;
		
}
