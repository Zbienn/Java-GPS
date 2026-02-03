package pt.pa.utils;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import pt.pa.model.Route;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe responsável pela importação de dados sobre rotas a partir de arquivos CSV.
 *
 * A classe `RouteImporter` fornece métodos para carregar informações sobre rotas de transporte de um arquivo
 * CSV, processando as linhas do arquivo e criando instâncias de objetos `Route` que representam as rotas
 * de transporte no sistema.
 */
public class RouteImporter {

    /**
     * Importa uma lista de rotas a partir de um arquivo CSV contendo informações sobre as rotas de transporte.
     *
     * Este método lê um arquivo CSV contendo dados sobre as rotas de transporte, como os códigos das paradas de início e fim,
     * as distâncias, durações e custos para diferentes modos de transporte (trem, ônibus, barco, caminhada, bicicleta).
     * Para cada linha do arquivo CSV, ele cria uma instância de `Route` e a adiciona a uma lista.
     *
     * @param filePath O caminho para o arquivo CSV contendo as informações sobre as rotas.
     * @return Uma lista contendo todas as rotas importadas a partir do arquivo, ou uma lista vazia caso ocorra um erro.
     */
    public static List<Route> importRoutes(String filePath) {
        List<Route> routes = new ArrayList<>();

        try (CSVReader reader = new CSVReader(new FileReader(filePath))) {
            String[] nextLine;
            reader.readNext(); // Skip the header

            while ((nextLine = reader.readNext()) != null) {
                String stopCodeStart = nextLine[0];
                String stopCodeEnd = nextLine[1];

                Double distanceTrain = !nextLine[2].isEmpty() ? Double.parseDouble(nextLine[2]) : null;
                Double distanceBus = !nextLine[3].isEmpty() ? Double.parseDouble(nextLine[3]) : null;
                Double distanceBoat = !nextLine[4].isEmpty() ? Double.parseDouble(nextLine[4]) : null;
                Double distanceWalk = !nextLine[5].isEmpty() ? Double.parseDouble(nextLine[5]) : null;
                Double distanceBicycle = !nextLine[6].isEmpty() ? Double.parseDouble(nextLine[6]) : null;

                Integer durationTrain = !nextLine[7].isEmpty() ? Integer.parseInt(nextLine[7]) : null;
                Integer durationBus = !nextLine[8].isEmpty() ? Integer.parseInt(nextLine[8]) : null;
                Integer durationBoat = !nextLine[9].isEmpty() ? Integer.parseInt(nextLine[9]) : null;
                Integer durationWalk = !nextLine[10].isEmpty() ? Integer.parseInt(nextLine[10]) : null;
                Integer durationBicycle = !nextLine[11].isEmpty() ? Integer.parseInt(nextLine[11]) : null;

                Double costTrain = !nextLine[12].isEmpty() ? Double.parseDouble(nextLine[12]) : null;
                Double costBus = !nextLine[13].isEmpty() ? Double.parseDouble(nextLine[13]) : null;
                Double costBoat = !nextLine[14].isEmpty() ? Double.parseDouble(nextLine[14]) : null;
                Double costWalk = !nextLine[15].isEmpty() ? Double.parseDouble(nextLine[15]) : null;
                Double costBicycle = !nextLine[16].isEmpty() ? Double.parseDouble(nextLine[16]) : null;



                Route route = new Route(
                        stopCodeStart, stopCodeEnd,
                        distanceTrain, distanceBus, distanceBoat, distanceWalk, distanceBicycle,
                        durationTrain, durationBus, durationBoat, durationWalk, durationBicycle,
                        costTrain, costBus, costBoat, costWalk, costBicycle
                );

                routes.add(route);
            }
        } catch (IOException | CsvValidationException | NumberFormatException e) {
            e.printStackTrace();
        }
        return routes;
    }
}
