package yipitData;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

import java.util.List;
import java.util.stream.Collectors;

public class MetricsDataClient extends AbstractClient{

    protected MetricsDataClient(String baseURL) {
        super(baseURL);
    }

    @Override
    protected String getEndPoint() {
        return "/v1/data/heavy";
    }

    public List<Metric> getHighValueMetrics(String metricTypeFilter, double threshold){
        DataContainer container = RestAssured.given()
                .spec(requestSpec)
                .when()
                .get(getEndPoint())
                .then()
                .statusCode(200)
                .extract()
                .as(DataContainer.class);

        return container.getRecords().stream()
                .flatMap(record ->record.getMetrics().stream())
                .filter(metric->metric.getType().equalsIgnoreCase(metricTypeFilter))
                .filter(metric -> metric.getValue()>threshold)
                .collect(Collectors.toList());



    }



}
