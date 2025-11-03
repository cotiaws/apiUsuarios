package br.com.cotiinformatica.services;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.cotiinformatica.dtos.requests.AutenticarUsuarioRequest;
import br.com.cotiinformatica.dtos.requests.CriarUsuarioRequest;
import br.com.cotiinformatica.dtos.responses.AutenticarUsuarioResponse;
import br.com.cotiinformatica.dtos.responses.CriarUsuarioResponse;
import br.com.cotiinformatica.entities.Usuario;
import br.com.cotiinformatica.exceptions.AcessoNegadoException;
import br.com.cotiinformatica.exceptions.EmailJaCadastradoException;
import br.com.cotiinformatica.helpers.CryptoHelper;
import br.com.cotiinformatica.repositories.PerfilRepository;
import br.com.cotiinformatica.repositories.UsuarioRepository;

@Service
public class UsuarioService {

	@Autowired //auto-inicialização (injeção de dependência)
	private UsuarioRepository usuarioRepository;
	
	@Autowired //auto-inicialização (injeção de dependência)
	private PerfilRepository perfilRepository;
	
	/*
	 * Método para programar o serviço para autenticar
	 * um usuário no sistema
	 */
	public AutenticarUsuarioResponse autenticarUsuario(AutenticarUsuarioRequest request) {
		
		//Buscar o usuário no banco de dados através do email e da senha informados
		var usuario = usuarioRepository.find(request.getEmail(), CryptoHelper.encryptSHA256(request.getSenha()));
		
		//Verificar se o usuário não foi encontrado
		if(usuario == null)
			throw new AcessoNegadoException();
		
		//Retornar os dados do usuário
		var response = new AutenticarUsuarioResponse();
		response.setId(usuario.getId());
		response.setNome(usuario.getNome());
		response.setEmail(usuario.getEmail());
		response.setDataHoraAcesso(LocalDateTime.now());
		
		return response;
	}	
	
	/*
	 * Método para propgramar o serviço para cadastrar
	 * um novo usuário no sistema.
	 */
	public CriarUsuarioResponse criarUsuario(CriarUsuarioRequest request) {
		
		//Verificar se já existe um usuário no banco de dados
		//cadastrado com o email informado
		if(usuarioRepository.find(request.getEmail()) != null)
			throw new EmailJaCadastradoException(); //retornando uma exceção / erro
		
		//Criando um objeto da classe de entidade 'Usuario'
		var usuario = new Usuario();
		
		//Preenchendo os campos do usuário com os dados recebidos pelo request
		usuario.setNome(request.getNome());
		usuario.setEmail(request.getEmail());
		usuario.setSenha(CryptoHelper.encryptSHA256(request.getSenha()));
		usuario.setPerfil(perfilRepository.find("Operador"));
		
		//Salvando o usuario no banco de dados
		usuarioRepository.save(usuario);
		
		//Criando um objeto da classe CriarUsuarioResponse
		var response = new CriarUsuarioResponse();
		response.setId(usuario.getId());
		response.setNome(usuario.getNome());
		response.setEmail(usuario.getEmail());
		response.setDataHoraCriacao(LocalDateTime.now());
		response.setNomePerfil(usuario.getPerfil().getNome());
		
		return response;
	}
}











