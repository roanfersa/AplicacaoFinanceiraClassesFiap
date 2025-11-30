package com.fiap.voltz;

import java.util.ArrayList;
import java.util.HashMap;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.File;

/**
 * Classe principal do sistema financeiro VOLTZ - Missão Tio Patinhas
 * Demonstra o funcionamento de todas as classes desenvolvidas conforme o diagrama ER
 * Inclui exemplos de ArrayList, HashMap e manipulação de arquivos
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA FINANCEIRO VOLTZ - MISSÃO TIO PATINHAS ===");
        System.out.println("=== SPRINT 4 - IMPLEMENTAÇÃO COMPLETA DAS CLASSES JAVA ===\n");
        
        try {
            // 1. CRIANDO USUÁRIOS
            System.out.println("1. CRIANDO USUÁRIOS...");
            Usuario usuario1 = new Usuario(1, "2025-01-15", "Admin", "senha123", "admin@voltz.com", "Administrador Sistema");
            Usuario usuario2 = new Usuario(2, "2025-02-20", "Cliente", "senha456", "cliente@voltz.com", "João Silva");
            Usuario usuario3 = new Usuario(3, "2025-03-10", "Gerente", "senha789", "gerente@voltz.com", "Maria Santos");
            
            usuario1.exibirDados();
            System.out.println();
            usuario2.exibirDados();
            System.out.println();
            
            // 2. CRIANDO EMPRESAS
            System.out.println("2. CRIANDO EMPRESAS...");
            Empresa empresa1 = new Empresa(1, 1, "Voltz Finance", "12.345.678/0001-90");
            Empresa empresa2 = new Empresa(2, 2, "Crypto Solutions", "98.765.432/0001-10");
            
            empresa1.exibirDados();
            System.out.println();
            empresa2.exibirDados();
            System.out.println();
            
            // 3. CRIANDO RELACIONAMENTOS USUÁRIO-EMPRESA
            System.out.println("3. CRIANDO RELACIONAMENTOS USUÁRIO-EMPRESA...");
            UsuarioEmpresa rel1 = new UsuarioEmpresa(1, 1, "Administrador", "Total");
            UsuarioEmpresa rel2 = new UsuarioEmpresa(2, 1, "Cliente", "Limitada");
            UsuarioEmpresa rel3 = new UsuarioEmpresa(3, 2, "Gerente", "Alta");
            
            rel1.exibirRelacionamento();
            System.out.println();
            rel2.exibirRelacionamento();
            System.out.println();
            rel3.exibirRelacionamento();
            System.out.println();
            
            // 4. CRIANDO CRIPTOATIVOS
            System.out.println("4. CRIANDO CRIPTOATIVOS...");
            Criptoativo bitcoin = new Criptoativo(1, "Moeda digital descentralizada", 250000.0, "BTC", "Bitcoin");
            Criptoativo ethereum = new Criptoativo(2, "Plataforma de contratos inteligentes", 15000.0, "ETH", "Ethereum");
            Criptoativo cardano = new Criptoativo(3, "Blockchain sustentável", 2.5, "ADA", "Cardano");
            
            bitcoin.exibirInformacoes();
            System.out.println();
            ethereum.exibirInformacoes();
            System.out.println();
            
            // 5. CRIANDO CONTAS
            System.out.println("5. CRIANDO CONTAS...");
            ContaCorrente contaCorrente1 = new ContaCorrente(1, 1, 1, "Corrente", "Ativa", "CC-Admin", "Conta Corrente Admin", 10000.0, 25.0);
            ContaPoupanca contaPoupanca1 = new ContaPoupanca(2, 1, 2, "Poupança", "Ativa", "CP-João", "Conta Poupança João", 0.5, 15);
            ContaCorrente contaCorrente2 = new ContaCorrente(3, 2, 3, "Corrente", "Ativa", "CC-Maria", "Conta Corrente Maria", 15000.0, 30.0);
            
            contaCorrente1.exibirDados();
            System.out.println();
            contaPoupanca1.exibirDados();
            System.out.println();
            
            // 6. CRIANDO APROVAÇÕES
            System.out.println("6. CRIANDO APROVAÇÕES...");
            Aprovacao aprovacao1 = new Aprovacao(1, 1, "Pendente", "2025-10-29");
            Aprovacao aprovacao2 = new Aprovacao(2, 2, "Aprovada", "2025-10-29");
            
            aprovacao1.exibirStatus();
            System.out.println();
            aprovacao2.exibirStatus();
            System.out.println();
            
            // 7. CRIANDO TRANSAÇÕES
            System.out.println("7. CRIANDO TRANSAÇÕES...");
            Transacao transacao1 = new Transacao(1, 1, 1, 1, "2025-10-29", 1000.0, "Compra");
            Transacao transacao2 = new Transacao(2, 2, 2, 2, "2025-10-29", 500.0, "Venda");
            Transacao transacao3 = new Transacao(3, 1, 3, 3, "2025-10-29", 200.0, "Transferência");
            
            transacao1.exibirDetalhes();
            System.out.println();
            transacao2.exibirDetalhes();
            System.out.println();
            
            // 8. CRIANDO RELATÓRIOS
            System.out.println("8. CRIANDO RELATÓRIOS...");
            Relatorio relatorio1 = new Relatorio(1, 1, "2025-10-29", "2025-10-31", "2025-10-01", "Relatório Mensal");
            Relatorio relatorio2 = new Relatorio(2, 2, "2025-10-29", "2025-10-29", "2025-10-29", "Relatório Diário");
            
            relatorio1.gerarRelatorio();
            System.out.println();
            relatorio2.gerarRelatorio();
            System.out.println();
            
            // 9. CRIANDO AUTENTICAÇÕES
            System.out.println("9. CRIANDO AUTENTICAÇÕES...");
            Autenticacao auth1 = new Autenticacao(1, 1, "2025-10-29T10:00:00", "Autenticado");
            Autenticacao auth2 = new Autenticacao(2, 2, "2025-10-29T11:30:00", "Autenticado");
            
            auth1.exibirStatusAutenticacao();
            System.out.println();
            auth2.exibirStatusAutenticacao();
            System.out.println();
            
            // 10. CRIANDO ALERTAS
            System.out.println("10. CRIANDO ALERTAS...");
            Alerta alerta1 = new Alerta(1, 1, 1, "Ativo", 300000.0, "Acima de");
            Alerta alerta2 = new Alerta(2, 2, 2, "Ativo", 10000.0, "Abaixo de");
            
            alerta1.exibirDetalhes();
            System.out.println();
            alerta2.exibirDetalhes();
            System.out.println();
            
            // 11. TESTANDO OPERAÇÕES ESPECÍFICAS
            System.out.println("11. TESTANDO OPERAÇÕES ESPECÍFICAS...");
            
            // Testando aprovações
            aprovacao1.aprovar();
            aprovacao2.rejeitar();
            System.out.println();
            
            // Testando transações
            transacao1.processarTransacao();
            transacao2.cancelarTransacao();
            System.out.println();
            
            // Testando criptoativos
            bitcoin.atualizarCotacao(255000.0);
            ethereum.calcularValorInvestimento(10.0);
            System.out.println();
            
            // Testando alertas
            alerta1.dispararAlerta(bitcoin.getCotacaoAtual());
            alerta2.verificarCondicao(ethereum.getCotacaoAtual());
            System.out.println();
            
            // Testando contas
            contaCorrente1.cobrarTaxaManutencao();
            contaPoupanca1.aplicarRendimentoMensal();
            System.out.println();
            
            // Testando autenticação
            auth1.realizarLogout();
            auth2.realizarLogin();
            System.out.println();
            
            // 12. UTILIZANDO ARRAYLIST
            System.out.println("12. UTILIZANDO ARRAYLIST...");
            ArrayList<Usuario> listaUsuarios = new ArrayList<>();
            listaUsuarios.add(usuario1);
            listaUsuarios.add(usuario2);
            listaUsuarios.add(usuario3);
            
            System.out.println("Total de usuários na lista: " + listaUsuarios.size());
            System.out.println("Usuários cadastrados:");
            for (Usuario usuario : listaUsuarios) {
                System.out.println("  - " + usuario.getNomeUsuario() + " (" + usuario.getTipoUsuario() + ")");
            }
            System.out.println();
            
            ArrayList<Transacao> listaTransacoes = new ArrayList<>();
            listaTransacoes.add(transacao1);
            listaTransacoes.add(transacao2);
            listaTransacoes.add(transacao3);
            
            System.out.println("Total de transações: " + listaTransacoes.size());
            double valorTotalTransacoes = 0.0;
            for (Transacao transacao : listaTransacoes) {
                valorTotalTransacoes += transacao.getValorTransacao();
            }
            System.out.println("Valor total das transações: R$ " + valorTotalTransacoes);
            System.out.println();
            
            // 13. UTILIZANDO HASHMAP
            System.out.println("13. UTILIZANDO HASHMAP...");
            HashMap<Integer, Usuario> mapaUsuarios = new HashMap<>();
            mapaUsuarios.put(usuario1.getIdUsuario(), usuario1);
            mapaUsuarios.put(usuario2.getIdUsuario(), usuario2);
            mapaUsuarios.put(usuario3.getIdUsuario(), usuario3);
            
            System.out.println("Usuários no mapa (por ID):");
            for (Integer id : mapaUsuarios.keySet()) {
                Usuario usuario = mapaUsuarios.get(id);
                System.out.println("  ID " + id + ": " + usuario.getNomeUsuario());
            }
            System.out.println();
            
            HashMap<String, Criptoativo> mapaCriptoativos = new HashMap<>();
            mapaCriptoativos.put(bitcoin.getSimboloCripto(), bitcoin);
            mapaCriptoativos.put(ethereum.getSimboloCripto(), ethereum);
            mapaCriptoativos.put(cardano.getSimboloCripto(), cardano);
            
            System.out.println("Criptoativos no mapa (por símbolo):");
            for (String simbolo : mapaCriptoativos.keySet()) {
                Criptoativo cripto = mapaCriptoativos.get(simbolo);
                System.out.println("  " + simbolo + ": " + cripto.getNomeCripto() + " - R$ " + cripto.getCotacaoAtual());
            }
            System.out.println();
            
            HashMap<Integer, Double> mapaSaldoContas = new HashMap<>();
            mapaSaldoContas.put(contaCorrente1.getIdConta(), contaCorrente1.getLimiteCredito());
            mapaSaldoContas.put(contaPoupanca1.getIdConta(), contaPoupanca1.getTaxaRendimento());
            mapaSaldoContas.put(contaCorrente2.getIdConta(), contaCorrente2.getLimiteCredito());
            
            System.out.println("Saldo/Limite das contas:");
            for (Integer idConta : mapaSaldoContas.keySet()) {
                System.out.println("  Conta ID " + idConta + ": R$ " + mapaSaldoContas.get(idConta));
            }
            System.out.println();
            
            // 14. MANIPULAÇÃO DE ARQUIVOS
            System.out.println("14. MANIPULAÇÃO DE ARQUIVOS...");
            String nomeArquivo = "relatorio_voltz.txt";
            String nomeArquivoEntrada = "dados_entrada.txt";
            
            // Escrevendo dados em arquivo
            try (FileWriter escritor = new FileWriter(nomeArquivo)) {
                escritor.write("=== RELATÓRIO DO SISTEMA VOLTZ ===\n");
                escritor.write("Data: 2025-10-29\n\n");
                escritor.write("USUÁRIOS CADASTRADOS:\n");
                for (Usuario usuario : listaUsuarios) {
                    escritor.write("- " + usuario.getNomeUsuario() + " (" + usuario.getEmailUsuario() + ")\n");
                }
                escritor.write("\nTRANSAÇÕES REALIZADAS:\n");
                for (Transacao transacao : listaTransacoes) {
                    escritor.write("- " + transacao.getTipoTransacao() + ": R$ " + transacao.getValorTransacao() + "\n");
                }
                escritor.write("\nCRIPTOATIVOS:\n");
                for (Criptoativo cripto : mapaCriptoativos.values()) {
                    escritor.write("- " + cripto.getNomeCripto() + " (" + cripto.getSimboloCripto() + "): R$ " + cripto.getCotacaoAtual() + "\n");
                }
                escritor.write("\n=== FIM DO RELATÓRIO ===\n");
                System.out.println("Arquivo '" + nomeArquivo + "' criado com sucesso!");
            } catch (IOException e) {
                System.err.println("Erro ao escrever arquivo: " + e.getMessage());
            }
            
            // Criando arquivo de entrada para leitura
            try (FileWriter escritorEntrada = new FileWriter(nomeArquivoEntrada)) {
                escritorEntrada.write("Bitcoin,250000.0\n");
                escritorEntrada.write("Ethereum,15000.0\n");
                escritorEntrada.write("Cardano,2.5\n");
                System.out.println("Arquivo '" + nomeArquivoEntrada + "' criado com sucesso!");
            } catch (IOException e) {
                System.err.println("Erro ao criar arquivo de entrada: " + e.getMessage());
            }
            
            // Lendo dados de arquivo
            File arquivo = new File(nomeArquivoEntrada);
            if (arquivo.exists()) {
                try (BufferedReader leitor = new BufferedReader(new FileReader(nomeArquivoEntrada))) {
                    System.out.println("\nLendo dados do arquivo '" + nomeArquivoEntrada + "':");
                    String linha;
                    int numeroLinha = 1;
                    while ((linha = leitor.readLine()) != null) {
                        System.out.println("  Linha " + numeroLinha + ": " + linha);
                        numeroLinha++;
                    }
                    System.out.println("Arquivo lido com sucesso!");
                } catch (IOException e) {
                    System.err.println("Erro ao ler arquivo: " + e.getMessage());
                }
            } else {
                System.out.println("Arquivo '" + nomeArquivoEntrada + "' não encontrado.");
            }
            
            // Lendo o arquivo de relatório criado
            File arquivoRelatorio = new File(nomeArquivo);
            if (arquivoRelatorio.exists()) {
                try (BufferedReader leitor = new BufferedReader(new FileReader(nomeArquivo))) {
                    System.out.println("\nConteúdo do relatório gerado:");
                    System.out.println("----------------------------------------");
                    String linha;
                    while ((linha = leitor.readLine()) != null) {
                        System.out.println(linha);
                    }
                    System.out.println("----------------------------------------");
                } catch (IOException e) {
                    System.err.println("Erro ao ler arquivo de relatório: " + e.getMessage());
                }
            }
            System.out.println();
            
            // 15. RESUMO FINAL
            System.out.println("15. RESUMO FINAL DO SISTEMA...");
            System.out.println("Usuários criados: 3");
            System.out.println("Empresas criadas: 2");
            System.out.println("Relacionamentos Usuário-Empresa: 3");
            System.out.println("Criptoativos cadastrados: 3");
            System.out.println("Contas criadas: 3");
            System.out.println("Aprovações processadas: 2");
            System.out.println("Transações realizadas: 3");
            System.out.println("Relatórios gerados: 2");
            System.out.println("Autenticações configuradas: 2");
            System.out.println("Alertas configurados: 2");
            System.out.println("ArrayList utilizado para gerenciar listas de objetos");
            System.out.println("HashMap utilizado para mapeamento de dados");
            System.out.println("Manipulação de arquivos (leitura e escrita) implementada");
            System.out.println();
            
        } catch (Exception e) {
            System.err.println("Erro durante a execução: " + e.getMessage());
            e.printStackTrace();
        }
    }
}