package MINI_PROJETO.ConversorDeDados.APIs;

import MINI_PROJETO.ConversorDeDados.APIs.Interface.IApi;
import MINI_PROJETO.Model.ClasseDadosModel.Discentes;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class APIDiscente implements IApi<Discentes> {
    public static final String endPoint = "https://rmi6vdpsq8.execute-api.us-east-2.amazonaws.com/msAluno";

    public APIDiscente() {}

    @Override
    public String getJsonListEntidade() {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(endPoint)).GET().build();

        try{
           HttpResponse<String> response = client.send(request,HttpResponse.BodyHandlers.ofString());

           if(response.statusCode() == 200){

            return response.body();

           }


        }catch (Exception e){

            System.out.println(e.getMessage());
        }

        return null;
    }
}
