package ClinicaRezza;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Clinica {
    private List<Paciente> pacientes;
    private List<Profissional> profissionais;
    private List<Consulta> consultas; // Lista que o Maicon vai manipular

    public Clinica() {
        this.pacientes = new ArrayList<>();
        this.profissionais = new ArrayList<>();
        this.consultas = new ArrayList<>();
    }

    // =========================================================================
    // MÉTODOS DE GESTÃO DE PESSOAS (PARTE DA GEICIANE)
    // =========================================================================

    public void cadastrarPaciente(Paciente paciente) {
        if (paciente == null) {
            System.out.println("Erro: Paciente inválido.");
            return;
        }
        if (buscarPacientePorCpf(paciente.getCpf()) != null) {
            System.out.println("Erro: Já existe um paciente cadastrado com o CPF " + paciente.getCpf() + ".");
            return;
        }
        pacientes.add(paciente);
        System.out.println("Paciente " + paciente.getNome() + " cadastrado com sucesso!");
    }

    public void cadastrarProfissional(Profissional profissional) {
        if (profissional == null) {
            System.out.println("Erro: Profissional inválido.");
            return;
        }
        if (buscarProfissionalPorMatricula(profissional.getMatricula()) != null) {
            System.out.println("Erro: Já existe um profissional cadastrado com a matrícula " + profissional.getMatricula() + ".");
            return;
        }
        profissionais.add(profissional);
        System.out.println("Profissional " + profissional.getNome() + " cadastrado com sucesso!");
    }

    public Paciente buscarPacientePorCpf(String cpf) {
        for (Paciente p : pacientes) {
            if (p.getCpf().equals(cpf)) {
                return p;
            }
        }
        return null;
    }

    public Profissional buscarProfissionalPorMatricula(String matricula) {
        for (Profissional prof : profissionais) {
            if (prof.getMatricula().equals(matricula)) {
                return prof;
            }
        }
        return null;
    }

    public void listarPacientes() {
        if (pacientes.isEmpty()) {
            System.out.println("Nenhum paciente cadastrado no sistema.");
            return;
        }
        System.out.println("\n--- LISTA DE PACIENTES ---");
        for (Paciente p : pacientes) {
            p.exibirDados(); // Chamada polimórfica
        }
    }

    public void listarProfissionais() {
        if (profissionais.isEmpty()) {
            System.out.println("Nenhum profissional cadastrado no sistema.");
            return;
        }
        System.out.println("\n--- LISTA DE PROFISSIONAIS ---");
        for (Profissional prof : profissionais) {
            prof.exibirDados(); // Chamada polimórfica (executa o de Medico ou Enfermeiro)
        }
    }

    // Getters úteis caso precisem acessar as listas na Main ou em validações
    public List<Paciente> getPacientes() {
        return pacientes;
    }

    public List<Profissional> getProfissionais() {
        return profissionais;
    }

    public List<Consulta> getConsultas() {
        return consultas;
    }

    // =========================================================================
    // MÉTODOS DE FLUXO CLÍNICO (PARTE DO MAICON)
    // =========================================================================
    // O Maicon deve colar aqui os métodos:
    // - agendarConsulta(Consulta consulta): boolean
    // - cancelarConsulta(int idConsulta): boolean
    // - remarcarConsulta(int idConsulta, LocalDateTime novaDataHora): boolean
    // - registrarAtendimento(int idConsulta, String obs, int idPront, String sint, String diag, String presc): void
    // - listarConsultas(): void
     public boolean agendarConsulta(Consulta consulta) {
    	 if (consulta == null) {
    		System.out.println("Erro, consulta inválida"); 
    		return false;
    	 }
    	 
    	 for (Consulta consultando : consultas) {
    		 if (consultando.getId() == consulta.getId()) {
    			 System.out.println("Erro, essa consulta ja existe");
    			 return false;
    		 }	 
    	 }
    	 
    	 //primeiro verifica se o que esta dentro da list consultas está com Status AGENDADA
    	 //depois verificas se a data e hora passada nos parâmentros é igual ao horario encontrado dentro da List
    	 //se as duas informações forem verdadeiras o cod verifica se é mesmo paciente ou o mesmo profissional
    	 for (Consulta consultando : consultas) {
    		 if (consultando.getStatus() == StatusConsulta.AGENDADA && consultando.getDataHora().isEqual(consulta.getDataHora())
    				 && (consultando.getProfissional().getId()==consulta.getProfissional().getId()
    				 || consultando.getPaciente().getId()==consulta.getPaciente().getId())) {
    			 System.out.println("Ja existe uma consulta nesse horario. Agende outro horario.");
    			 return false;
    		 }	 
    	 }
    	 
    	 
    	 
    	 consultas.add(consulta);
    	 System.out.println("Consulta agendada com sucesso!");
    	 return true;
    
     }
     
     public boolean cancelarConsulta (int idConsulta) {
    	 if (idConsulta <= 0) {
    		 System.out.println("Erro, campo vazio");
    		 return false;
    	 }
    	 
    	 for (Consulta consultando : consultas) {
    		 if (consultando.getId()==idConsulta) {
    			 if(consultando.cancelar()) {
	    			 System.out.println("Consulta cancelada com sucesso");
	    			 return true;
    			 }else if (consultando.getStatus()==StatusConsulta.REALIZADA){
    				 System.out.println("Não é possível cancelar uma consulta realizada.");
    				 return false;
    			 }else {
    				 System.out.println("Essa consulta ja consta cancelada no sistema.");
    				 return false;
    			 }
    		 }
    		 
    	 }
    	
    	 System.out.println("Erro: consulta não encontrada.");
    	 return false;
		
    	 
     }
     
     public boolean remarcarConsulta (int idConsulta, LocalDateTime novaDataHora) {
    	 if (idConsulta <= 0 || novaDataHora == null ) {
    		 System.out.println("Erro, campo vazio");
    		 return false;
    	 }
    	 
    	 for (Consulta consultando : consultas) {
    		 if (consultando.getId()==(idConsulta)){
    			 for (Consulta consultaDiferente : consultas) {
    				 if (consultaDiferente.getId() != idConsulta
    					 && consultaDiferente.getStatus() == StatusConsulta.AGENDADA
    					 && consultaDiferente.getDataHora().isEqual(novaDataHora)
    					 && (consultaDiferente.getProfissional().getId()==consultando.getProfissional().getId()
    						 || consultaDiferente.getPaciente().getId()==consultando.getPaciente().getId())) {
    					     
    				System.out.println("Erro: já existe uma consulta agendada nesse novo horário.");	 
    				return false;	 
    					 
    				 }
    			 }
    			 
    					 
        	if (consultando.remarcar(novaDataHora)) {
        		System.out.println("Consulta remarcada para " + novaDataHora);
        		return true;
        		}else {
        			System.out.println("Não foi possivel remarcar. Essa consulta está cancelada ou ja foi finalizada.");
        			return false;
        		}
        		
    		 }		
    	 }
  
    	 
    	 System.out.println("Consulta não encontrada!");
    	 return false;
     }
     
     
     
     
     public void listarConsultas() {
    	 if (consultas.isEmpty()) {
    		System.out.println("Nenhuma consulta encontrada");
    		return;
    	 }
    	 for (Consulta consultando : consultas) {
    		consultando.exibirDetalhes(); 
    	 }
 
    	 
 	 }
     
     public boolean registrarAtendimento(int idConsulta, int idAtendimento, String observacao, 
             int idProntuario, String sintomas, String diagnostico, String prescricao) {

		for (Consulta consultando : consultas) {
			if (consultando.getId() == idConsulta) {
				if (consultando.getStatus() != StatusConsulta.AGENDADA) {
					System.out.println("Erro: Não é possível atender uma consulta com status " + consultando.getStatus());
					return false;
				}
			
				// 2. Cria e finaliza o Atendimento (muda o status da consulta para REALIZADA)
				Atendimento atendimento = new Atendimento(idAtendimento, consultando, LocalDateTime.now(), observacao);
				atendimento.finalizarAtendimento();
				
				// 3. Cria o Prontuário ligado a esse atendimento
				Prontuario prontuario = new Prontuario(idProntuario, atendimento, sintomas, diagnostico, prescricao);
				
				// 4. Salva o Prontuário no histórico do Paciente
				consultando.getPaciente().adicionarProntuario(prontuario);
				
				System.out.println("Atendimento e prontuário registrados com sucesso!");
				return true;
			}
		}
		
		System.out.println("Erro: Consulta não encontrada.");
		return false;
     }
     
     
    
    
    
    
    
    
    
    
}