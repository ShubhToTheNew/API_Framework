package api.endpoints;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import api.payload.User;
// It is used to perform CRUD operations

public class userEndpoints {
    public static Response  create_User(User payload)
    {
        Response res = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(payload)
                .when()
                .post(Routes.post_url);

        return res;

    }
    public static Response  Read_User(String UserName)
    {
        Response res = given()
                .pathParams("Username",UserName)
                .when()
                .get(Routes.Get_url);

        return res;

    }


    public static Response  Update_User(User payload,String UserName)
    {
        Response res = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(payload)
                .pathParams("Username",UserName)
                .when()
                .put(Routes.update_url);

        return res;
    }

    public static Response  Delete_User(String UserName)
    {
        Response res = given()
                .pathParams("Username",UserName)
                .when()
                .delete(Routes.Delete_url);

        return res;
    }
}
