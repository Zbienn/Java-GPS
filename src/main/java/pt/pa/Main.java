package pt.pa;

import com.brunomnsilva.smartgraph.graph.Graph;
import com.brunomnsilva.smartgraph.graph.GraphEdgeList;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import pt.pa.model.Route;
import pt.pa.model.Stop;
import pt.pa.utils.RouteImporter;
import pt.pa.utils.StopImporter;
import pt.pa.view.MapView;

import java.util.List;

/**
 * Main class
 *
 * @author amfs
 */
public class Main extends Application {

    /**
     * The default entry point of the application
     *
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        String routePath = "src/main/resources/dataset/routes.csv";

        List<Route> routes = RouteImporter.importRoutes(routePath);

        String stopPath = "src/main/resources/dataset/stops.csv";
        String xyPath = "src/main/resources/dataset/xy.csv";
        List<Stop> stops = StopImporter.importStopsFromCSV(stopPath, xyPath);

        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

        Graph<Stop, Route> graph = new GraphEdgeList<>();

        MapView view = new MapView(graph);

        Scene scene = new Scene(view, 1024, 720);

        Stage stage = new Stage(StageStyle.DECORATED);

        stage.setTitle("Projeto PA 2024/25 - Maps");
        stage.setScene(scene);
        stage.show();

    }

}
