package br.unipar.frameworks.commands;

import br.unipar.framework.miniframework.CommandHandler;
import br.unipar.framework.miniframework.Request;
import br.unipar.framework.miniframework.Response;

public class IpvaCommand implements CommandHandler {

    @Override
    public Response handle(Request request) {

        if(request.getArgs().isEmpty()) {
            return Response.badResquest("Uso: ipva <placa>");
        }

        String placa = request.getArgs().get(0);

        if (placa.length() != 7) {
            return Response.badResquest("Placa inválida. A placa deve ter 7 caracteres.");
        }

        char finalPlaca = placa.charAt(placa.length() - 1);

        String  dataPagamento;

        switch (finalPlaca) {
            case '1':
            case '2':
                dataPagamento = "09/01/26";
                break;
            case '3':
            case '4':
                dataPagamento = "12/01/26";
                break;
            case '5':
            case '6':
                dataPagamento = "13/01/26";
                break;
            case '7':
            case '8':
                dataPagamento = "14/01/26";
                break;
            case '9':
            case '0':
                dataPagamento = "15/01/26";
                break;

                default:
                    return Response.badResquest("Placa incorreta!");
        }

        return Response.ok("O carro deve pagar IPVA na data: " + dataPagamento);
    }
}
