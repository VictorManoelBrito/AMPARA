package com.victor.ampara.util;

/**
 * ARQUIVO SÓ PARA A DEMONSTRAÇÃO DO SEMGREP. Apague depois.
 * Executa um comando recebido de fora: falha de segurança de propósito
 * (injeção de comandos), para a esteira ficar vermelha no job do Semgrep.
 */
public class DemoSemgrep {

    public static void executar(String comandoDoUsuario) throws Exception {
        Runtime.getRuntime().exec(comandoDoUsuario);
    }
}
