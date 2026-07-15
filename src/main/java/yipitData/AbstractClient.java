package yipitData;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.ObjectMapperConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.http.ContentType;
import io.restassured.mapper.ObjectMapperType;
import io.restassured.specification.RequestSpecification;

public abstract class AbstractClient {
    protected final RequestSpecification requestSpec;


        protected AbstractClient(String baseURL){
            RestAssuredConfig config = RestAssuredConfig.config()
                    .objectMapperConfig(new ObjectMapperConfig(ObjectMapperType.JACKSON_2));

            this.requestSpec= new RequestSpecBuilder()
                    .setBaseUri(baseURL)
                    .setContentType(ContentType.JSON)
                    .setConfig(config)
                    .build();
        }

        protected abstract String getEndPoint();
    }

