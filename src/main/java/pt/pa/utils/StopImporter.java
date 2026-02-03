package pt.pa.utils;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import pt.pa.model.Stop;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe responsável por importar dados de paragens de um ficheiro CSV.
 * A classe facilita a leitura e a conversão dos dados de paragens (stops) para objetos de tipo {@link Stop}.
 *
 */
public class StopImporter {

    /**
     * Importa uma lista de paradas a partir de dois arquivos CSV: um contendo as informações das paradas
     * e outro contendo as coordenadas (X, Y) de cada parada.
     *
     * Este método lê os dados dos arquivos CSV fornecidos, cria instâncias de objetos `Stop` com base
     * nas informações de cada linha e retorna uma lista de todas as paradas importadas.
     *
     * @param stopsFilePath O caminho para o arquivo CSV contendo os dados das paradas, como código, nome,
     *                       latitude e longitude.
     * @param xyFilePath O caminho para o arquivo CSV contendo as coordenadas (X, Y) das paradas.
     * @return Uma lista contendo todas as paradas importadas, ou uma lista vazia caso ocorra um erro.
     */
    public static List<Stop> importStopsFromCSV(String stopsFilePath, String xyFilePath) {
        List<Stop> stops = new ArrayList<>();

        try (
                CSVReader stopsReader = new CSVReader(new FileReader(stopsFilePath));
                CSVReader xyReader = new CSVReader(new FileReader(xyFilePath))
        ) {
            String[] stopsLine;
            String[] xyLine;

            stopsReader.readNext();
            xyReader.readNext();

            while ((stopsLine = stopsReader.readNext()) != null && (xyLine = xyReader.readNext()) != null) {
                String stopCode = stopsLine[0];
                String stopName = stopsLine[1];
                double latitude = Double.parseDouble(stopsLine[2]);
                double longitude = Double.parseDouble(stopsLine[3]);

                int posX = Integer.parseInt(xyLine[1]);
                int posY = Integer.parseInt(xyLine[2]);

                Stop stop = new Stop(stopCode, stopName, latitude, longitude, posX, posY);
                stops.add(stop);
            }
        } catch (IOException | CsvException | NumberFormatException e) {
            e.printStackTrace();
        }

        return stops;
    }
}
