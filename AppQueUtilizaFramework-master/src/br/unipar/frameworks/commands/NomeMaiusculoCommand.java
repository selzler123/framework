package br.unipar.frameworks.commands;

import br.unipar.framework.miniframework.CommandHandler;
import br.unipar.framework.miniframework.Request;
import br.unipar.framework.miniframework.Response;

public class NomeMaiusculoCommand implements CommandHandler {

    @Override
    public Response handle(Request request) {

        if (request.getArgs().isEmpty()) {
            return Response.badResquest("Escreva em minusculo! ");
        }

        String nome = String.join(" ", request.getArgs());

        String nomeMaiusculo = nome.toUpperCase();

        return Response.ok("Nome em caixa alta: " + nomeMaiusculo);
    }
}
