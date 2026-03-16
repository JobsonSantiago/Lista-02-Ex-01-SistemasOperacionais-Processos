package controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;


public class RedesController {

	public RedesController() {
		super();
	}
	private static String os() {
		String osName = System.getProperty("os.name");
		return osName;
	}

	public void ip() {
//		chama método os para coletar nome do SO
		String osName = os();
//		Se SO = Windows
		if(osName.contains("Windows")) {
//			Comandos para acessar CMD e dar ipconfig
//			["cmd" , "/c", "start cmd", "/k", "ipconfig"]
			String proc = "cmd /c ipconfig";
//			gera vetor com os comandos
			String[] procVet = proc.split(" ");
			try {
//				Executa o comando da variavel proc para acessar outro processo
				Runtime.getRuntime().exec(procVet);
				//retornar a cadeia de caracteres que sai no terminal
				Process p = Runtime.getRuntime().exec(procVet);
				InputStream resposta = p.getInputStream();
				InputStreamReader leitor = new InputStreamReader (resposta);
				//colocando resposta coletada pelo inputstream em um buffer
				BufferedReader buffer = new BufferedReader(leitor);
				//lendo as linhas do buffer
				String linha = buffer.readLine();
				//enquanto houver linhas, serão mostradas
				while(linha != null) {
					//coletando apenas a linha do IPv4 e seu adaptador
					if(linha.contains("IPv4") || linha.contains("Adaptador") && !linha.contains("Local")) {
						System.out.println(linha);
					}
					//indo para a próxima linha
					linha = buffer.readLine();
				}
				buffer.close();
				leitor.close();
				resposta.close();
//				caso ocorra erro:
			} catch (IOException e) {
//				exibe msg de erro
				String msg = e.getMessage();
				System.err.println(msg);
//				se necessário entra no modo administrador para executar
				if(msg.contains("740")) {
					StringBuffer buffer = new StringBuffer();
					buffer.append("cmd /c");
					buffer.append(" ");
					buffer.append(proc);
					try {
//						gera vetor com os comandos do buffer
						String[] procVetADM = buffer.toString().split(" ");
						Runtime.getRuntime().exec(procVetADM);
					} catch (Exception e1) {
						String msg1 = e1.getMessage();
						System.err.println(msg1);
					}
				}
			}
		}
//		Se SO = Linux
		else {
			String proc = "ip addr";
			String[] procVet = proc.split(" ");
			try {
//				Runtime.getRuntime().exec(procVet);
//				Executa o comando da variavel proc para acessar outro processo
				Runtime.getRuntime().exec(procVet);
				//retornar a cadeia de caracteres que sai no terminal
				Process p = Runtime.getRuntime().exec(procVet);
				InputStream resposta = p.getInputStream();
				InputStreamReader leitor = new InputStreamReader (resposta);
				//colocando resposta coletada pelo inputstream em um buffer
				BufferedReader buffer = new BufferedReader(leitor);
				//lendo as linhas do buffer
				String linha = buffer.readLine();
				//enquanto houver linhas, serão mostradas
				while(linha != null) {
					//coletando apenas a linha do IPv4 e seu adaptador
					if(linha.contains("inet") && !linha.contains("inet6")) {
						System.out.println(linha);
					}
					//indo para a próxima linha
					linha = buffer.readLine();
				}
				buffer.close();
				leitor.close();
				resposta.close();
			} catch (Exception e) {
				String msg = e.getMessage();
				System.err.println(msg);
				
			}
		}
	}
	public void ping() {
		String osNome = os();
//		Windows
		if(osNome.contains("Windows")) {
			//comandos
			String proc = "ping -4 -n 10 www.google.com.br";
			//convertendo em vetor e separando-os com split
			String [] procVet = proc.split(" ");
			
			try {
				//retornar a cadeia de caracteres que sai no terminal
				Process p = Runtime.getRuntime().exec(procVet);
				InputStream resposta = p.getInputStream();
				InputStreamReader leitor = new InputStreamReader (resposta);
				//colocando resposta coletada pelo inputstream em um buffer
				BufferedReader buffer = new BufferedReader(leitor);
				//lendo as linhas do buffer
				String linha = buffer.readLine();
				//enquanto houver linhas, serão mostradas
				while(linha != null) {
					//coletando apenas a linha da média
					if(linha.contains("dia")) {
						//separando as partes da linha
						String[] partes = linha.split(",");
						//apesentando a parte que contém a média
						System.out.println(partes[2]);
					}
					//indo para a próxima linha
					linha = buffer.readLine();
				}
				buffer.close();
				leitor.close();
				resposta.close();
			} catch (Exception e) {
				String msg = e.getMessage();
				System.out.println(msg);
			}
			
		}
//		Linux
		else {
			String proc = "ping -4 -c 10 www.google.com.br";
			String[] procVet = proc.split(" ");
			try {
				//retornar a cadeia de caracteres que sai no terminal
				Process p = Runtime.getRuntime().exec(procVet);
				InputStream resposta = p.getInputStream();
				InputStreamReader leitor = new InputStreamReader (resposta);
				//colocando resposta coletada pelo inputstream em um buffer
				BufferedReader buffer = new BufferedReader(leitor);
				//lendo as linhas do buffer
				String linha = buffer.readLine();
				//enquanto houver linhas, serão mostradas
				while(linha != null) {
					//coletando apenas a linha da média
					if(linha.contains("avg")) {
						//separando as partes da linha
						String[] partes = linha.split("/");
						//apesentando a parte que contém a média
						System.out.println(partes[1]);
						System.out.println(partes[5]);
					}
					//indo para a próxima linha
					linha = buffer.readLine();
				}
				buffer.close();
				leitor.close();
				resposta.close();
			} catch (Exception e) {
				String msg = e.getMessage();
				System.err.println(msg);
				
			}
		}
	}
}
