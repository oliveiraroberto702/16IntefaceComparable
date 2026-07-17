package aplicacao;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import entidades.Funcionario;

public class Principal {
	
	public static void main(String[] args) {
	
		List<Funcionario> lista = new ArrayList<>();
		String caminho = "C:\\temp\\funcionario.csv";
		
		
		try(BufferedReader br = new BufferedReader(new FileReader(caminho))) {
			String empregadoCsv = br.readLine();
			while(empregadoCsv!=null) {
				String [] campo = empregadoCsv.split(",");
				lista.add(new Funcionario(campo[0], Double.parseDouble(campo[1])));
				empregadoCsv=br.readLine();
			}
			Collections.sort(lista);;
			for(Funcionario func:  lista) {
				System.out.println(func.getNome() + ", " + String.format("%.2f",  func.getSalario()));
			}
		}
		catch (IOException e ) {
			System.out.println("Error: " + e.getMessage());
		}
	}

}
