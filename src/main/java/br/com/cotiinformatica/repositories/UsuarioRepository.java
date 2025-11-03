package br.com.cotiinformatica.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.cotiinformatica.entities.Usuario;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, UUID> {

	/*
	 * Consulta para retornar do banco de dados
	 * 1 usuário através do email informado
	 */
	@Query("""
			SELECT u FROM Usuario u
			JOIN u.perfil p
			WHERE u.email = :pEmail		
		""")
	Usuario find(
			@Param("pEmail") String email
		);
	
	/*
	 *	Consulta para retornar 1 usuário do banco de dados
	 *  através do email e da senha
	 */
	@Query("""
		    SELECT u FROM Usuario u
		    JOIN u.perfil p
			WHERE u.email = :pEmail 
			  AND u.senha = :pSenha
		""")
	Usuario find(
			@Param("pEmail") String email,
			@Param("pSenha") String senha
			);
}


