package pt.pa.view;

import com.brunomnsilva.smartgraph.graph.Graph;
import com.brunomnsilva.smartgraph.graph.Vertex;
import com.brunomnsilva.smartgraph.graphview.SmartGraphPanel;
import com.brunomnsilva.smartgraph.graphview.SmartGraphProperties;
import com.brunomnsilva.smartgraph.graphview.SmartRandomPlacementStrategy;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import pt.pa.model.Route;
import pt.pa.model.Stop;
import pt.pa.controller.TransportMap;
import pt.pa.utils.PropertiesUtil;
import pt.pa.utils.RouteImporter;
import pt.pa.utils.StopImporter;
import pt.pa.controller.MetricsGraph;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
/**
 * Classe que representa a visualização do Mapa da rede de transportes.
 * Esta classe fornece uma interface gráfica para exibir o grafo de transportes e calcular métricas de transporte.
 * Integra-se com o modelo TransportMap e lida com a entrada e interação do utilizador.
 */
public class MapView extends BorderPane {

    private SmartGraphPanel<Stop, Route> graphView;
    private TransportMap transportMap;

    private Button bInfo;
    private Button bTop5;
    private Button calculateButton, viewTransportNetwork, findStopsButton, undoDeactivateButton;
    private ComboBox<String> city1Box, city3Box, city4Box;
    private ToggleGroup costGroup, analiseType;
    private Label metricsLabel;

    private MetricsGraph calculateMetrics;

    private CheckBox train, bus, boat, walk, bicycle;

    /**
     * Constrói um objeto MapView com o grafo fornecido.
     * Inicializa o mapa de transportes e configura a interface gráfica do utilizador.
     * @param graph O grafo que representa a rede de transportes.
     */
    public MapView(Graph graph) {
        try {
            InputStream smartgraphProperties = getClass().getClassLoader().getResourceAsStream("smartgraph.properties");
            URL css = MapView.class.getClassLoader().getResource("styles/smartgraph.css");

            if (css != null) {
                this.transportMap = new TransportMap(graph);
                ListStopAndRoute();
                this.graphView = new SmartGraphPanel(graph, new SmartGraphProperties(smartgraphProperties), new SmartRandomPlacementStrategy(), css.toURI());
                graphView.setMaxHeight(Integer.parseInt(PropertiesUtil.getInstance().getProperty("map.height")));
                graphView.setMaxWidth(Integer.parseInt(PropertiesUtil.getInstance().getProperty("map.width")));
            }

            doLayout();
            setTriggers();
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(-1);
        }
    }

    /**
     * Define o layout da MapView.
     */
    private void doLayout() {
        setCenter(this.graphView);
        setRight(createSidePanel());

        for (Vertex<Stop> vertex : transportMap.getVertex()) {
            Stop stop = vertex.element();
            double x = stop.getPosX();
            double y = stop.getPosY();

            this.graphView.setVertexPosition(vertex, x, y);
        }

        this.graphView.setOnMouseClicked((event -> {
            if (event.getClickCount() == 2) {
                Vertex<Stop> clickedVertex = transportMap.getVertexAtPosition(this.graphView, event.getX(), event.getY());

                if (clickedVertex != null) {
                    Stop clickedStop = clickedVertex.element();
                    transportMap.showStopInfo(clickedStop);
                } else {
                    Route clickedRoute = transportMap.getRouteAtPosition(this.graphView, event.getX(), event.getY());
                    if (clickedRoute != null) {
                        transportMap.showRouteInfo(clickedRoute);
                    }
                }
            }
        }));

    }
    /**
     * Importa as paragens e rotas dos ficheiros CSV e adiciona-os ao mapa de transportes.
     */
    public void ListStopAndRoute() {
        List<Stop> stops = StopImporter.importStopsFromCSV("src/main/resources/dataset/stops.csv", "src/main/resources/dataset/xy.csv");
        List<Route> routes = RouteImporter.importRoutes("src/main/resources/dataset/routes.csv");
        Map<String, Vertex<Stop>> vertexMap = new HashMap<>();

        for (Stop stop : stops) {
            Vertex<Stop> vertex = transportMap.addStop(stop);

            vertexMap.put(stop.getStopCode(), vertex);

        }

        for (Route route : routes) {
            Vertex<Stop> originVertex = vertexMap.get(route.getStopCodeStart());
            Vertex<Stop> destinationVertex = vertexMap.get(route.getStopCodeEnd());

            if (originVertex != null && destinationVertex != null) {
                transportMap.addRoute(route, originVertex, destinationVertex );
            } else {
                System.out.println("Erro: Stop não encontrado para a rota:" + route);
            }
        }
    }
    /**
     * Cria o painel lateral contendo os controlos para interagir com a rede de transportes.
     * @return Um VBox contendo o layout do painel lateral.
     */
    private VBox createSidePanel() {
        GridPane buttonPane = new GridPane();
        buttonPane.setAlignment(Pos.TOP_LEFT);
        buttonPane.setHgap(5);
        //buttonPane.setVgap(5);
        buttonPane.setPadding(new Insets(10, 10, 10, 10));

        bInfo = new Button("Information");
        bTop5 = new Button("Top 5");
        buttonPane.add(bInfo, 1, 4);
        buttonPane.add(bTop5, 2, 4);

        Separator separator = new Separator();
        separator.setPadding(new Insets(10, 0, 10, 0));

        //combobox para visualizar percursos
        city3Box = new ComboBox<>();
        city4Box = new ComboBox<>();
        city3Box.getItems().addAll(transportMap.getAllStopNames());
        city4Box.getItems().addAll(transportMap.getAllStopNames());

        //radioButtons para selecionar o tipo de análise
        analiseType = new ToggleGroup();
        RadioButton distance = new RadioButton("Distance");
        distance.setToggleGroup(analiseType);
        RadioButton duration = new RadioButton("Duration");
        duration.setToggleGroup(analiseType);
        RadioButton sustainability = new RadioButton("Sustainability");
        sustainability.setToggleGroup(analiseType);

        //checkBox para selecionar o tipo de transporte
         train = new CheckBox("Train");
         boat = new CheckBox("Boat");
         bus = new CheckBox("Bus");
         bicycle = new CheckBox("Bicycle");
         walk = new CheckBox("Walk");

        // Botão para calcular o caminho mais curto
        viewTransportNetwork = new Button("View Transport Network");

        Separator separator1 = new Separator();
        separator1.setPadding(new Insets(10, 0, 10, 0));
        Separator separator2 = new Separator();
        separator2.setPadding(new Insets(10, 0, 10, 0));


        city1Box = new ComboBox<>();
        city1Box.getItems().addAll(transportMap.getAllStopNames());

        findStopsButton = new Button("Find Stops");

        undoDeactivateButton = new Button("Undo Actions");

        // Layout do painel
        VBox panel = new VBox(new Label("MENU: "), buttonPane, separator,
                new Label("City Start:"), city3Box, new Label("City end:"), city4Box,
                new Label("select the type of analysis:"), distance, duration, sustainability,
                new Label("Selected Transport:"), train,bus,boat, walk, bicycle, viewTransportNetwork,
                separator1, new Label("Stop to search:"), city1Box, findStopsButton, separator2, undoDeactivateButton);
        panel.setPadding(new Insets(10, 10, 10, 10));
        panel.setSpacing(3);
        panel.setStyle("-fx-background-color: #e6f2fa;");
        return panel;
    }

    /**
     * Define as ações a serem tomadas quando os botões e controlos são ativados.
     */
    public void setTriggers() {
        bInfo.setOnAction(event -> {
            try {
                calculateMetrics = new MetricsGraph();
                String metrics = calculateMetrics.getMetricsString(transportMap.getGraph());

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Transport Metrics");
                alert.setHeaderText(null);
                alert.setContentText(metrics);

                alert.showAndWait();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        bTop5.setOnAction(event -> {
            showCentralityChartInPopup(calculateMetrics.getTop5Centrality(transportMap.getGraph()));
        });

        viewTransportNetwork.setOnAction(e ->{
            String city3 = city3Box.getValue();
            String city4 = city4Box.getValue();
            RadioButton selectedType = (RadioButton) analiseType.getSelectedToggle();

            List<String> transport = getTransport();

            if(city3 != null && city4 != null && selectedType != null){
                String type = selectedType.getText().toLowerCase();
                String result = transportMap.getShortestPath(city3, city4, type, transport);

                logAction("Caminho mais curto entre "+ city3 + " e "+city4 , (result));


                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Shortest Path");
                alert.setHeaderText("Results for " + city3 + " to " + city4);
                alert.setContentText(result);
                alert.showAndWait();
            }
        });

        findStopsButton.setOnAction(event -> {
            String stopCode = city1Box.getValue(); // Obtém a paragem inicial
            TextInputDialog dialog = new TextInputDialog("2");
            dialog.setTitle("Find Stops");
            dialog.setHeaderText("Enter maximum number of routes:");
            dialog.setContentText("N:");

            Optional<String> result = dialog.showAndWait();
            result.ifPresent(n -> {
                try {
                    int maxRoutes = Integer.parseInt(n);
                    if (maxRoutes >= 0) {
                        System.out.println(maxRoutes);
                        List<Stop> stops = transportMap.getStopsWithinNRoutes(stopCode, maxRoutes);

                        String logDetails = (""+stops);
                        logAction("Paragens que distam"+ maxRoutes +"rotas da paragem "+ stopCode, logDetails);

                        Alert alert = new Alert(Alert.AlertType.INFORMATION);
                        alert.setTitle("Stops Within " + maxRoutes + " Routes");
                        alert.setHeaderText("Stops Found:");
                        alert.setContentText(
                                stops.stream().map(Stop::getStopName).collect(Collectors.joining(", "))
                        );
                        alert.showAndWait();
                    }
                    else{
                        Alert alert2 = new Alert(Alert.AlertType.ERROR);
                        alert2.setTitle("ERROR");
                        alert2.setContentText(
                                "The number of stops must be 0 or higher"
                        );
                        alert2.showAndWait();
                    }

                } catch (NumberFormatException ex) {
                    System.out.println("Teste");
                }
            });
        });
        undoDeactivateButton.setOnAction(event -> {
            transportMap.undoDeactivate();
        });
    }
    /**
     * Obtém a lista de transportes selecionados pelo utilizador.
     * @return Lista de transportes selecionados.
     */
    private List<String> getTransport() {
        boolean isTrainSelected = train.isSelected();
        boolean isBusSelected = bus.isSelected();
        boolean isBoatSelected = boat.isSelected();
        boolean isWalkSelected = walk.isSelected();
        boolean isBicycleSelected = bicycle.isSelected();
        List<String> transport = new ArrayList<>();
        if(isTrainSelected)
            transport.add("train");
        if(isWalkSelected)
            transport.add("walk");
        if(isBusSelected)
            transport.add("bus");
        if(isBicycleSelected)
            transport.add("bicycle");
        if(isBoatSelected)
            transport.add("boat");
        return transport;
    }

    /**
     * Exibe um gráfico de barras no formato de uma janela popup.
     * @param topCentralityStops Dados de centralidade para o gráfico.
     */
    public BarChart<String, Number> createCentralityChart(List<Map.Entry<Stop, Integer>> topCentralityStops) {
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Stop");

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Number of Adjacent Stops");

        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Top 5 Most Central Stops");

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Centrality");

        for (Map.Entry<Stop, Integer> entry : topCentralityStops) {
            String stopName = entry.getKey().getStopName();
            Integer adjacentStops = entry.getValue();
            series.getData().add(new XYChart.Data<>(stopName, adjacentStops));
        }

        barChart.getData().add(series);

        return barChart;
    }

    /**
     * Exibe um gráfico de barras no formato de uma janela popup.
     * @param topCentralityStops Dados de centralidade para o gráfico.
     */
    public void showCentralityChartInPopup(List<Map.Entry<Stop, Integer>> topCentralityStops) {
        BarChart<String, Number> centralityChart = createCentralityChart(topCentralityStops);

        Stage chartStage = new Stage();
        chartStage.setTitle("Top 5 Most Central Stops");
        chartStage.initModality(Modality.APPLICATION_MODAL);

        VBox vbox = new VBox();
        vbox.getChildren().add(centralityChart);

        Scene scene = new Scene(vbox, 600, 400);
        chartStage.setScene(scene);

        chartStage.show();
    }

    /**
     * Regista uma ação no log com um timestamp.
     * @param functionality A ação realizada.
     * @param details Detalhes sobre a ação.
     */
    public void logAction(String functionality, String details) {
        String logFile = "gps_log.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(logFile, true))) {
            // Obter o timestamp atual
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            // Escrever as informações no arquivo
            writer.write("Timestamp: " + timestamp);
            writer.newLine();
            writer.write("Functionality: " + functionality);
            writer.newLine();
            writer.write("Details: " + details);
            writer.newLine();
            writer.write("--------------------------------------------------");
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Failed to write to log file: " + e.getMessage());
        }
    }
}
