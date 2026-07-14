package api.endpoints;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.ResourceBundle;

import static io.restassured.RestAssured.given;
// It is used to perform CRUD operations

public class userEndpoints2 {
//    In Java we have resource bundle with the help of this we can read properties file
    public static ResourceBundle getURL()
    {
        ResourceBundle routes = ResourceBundle.getBundle("routes"); // Load property file and return resource bundle obj
        return routes;
    }


    public static Response  create_User(User payload)
    {
        String post_url = getURL().getString("post_url");
        Response res = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(payload)
                .when()
                .post(post_url);

        return res;

    }
    public static Response  Read_User(String UserName)
    {
        String get_url = getURL().getString("get_url");

        Response res = given()
                .pathParams("username",UserName)
                .when()
                .get(get_url);

        return res;

    }


    public static Response  Update_User(User payload,String UserName)
    {
        String update_url = getURL().getString("update_url");

        Response res = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(payload)
                .pathParams("username",UserName)
                .when()
                .put(update_url);

        return res;
    }

    public static Response  Delete_User(String UserName)
    {
        String delete_url = getURL().getString("delete_url");

        Response res = given()
                .pathParams("username",UserName)
                .when()
                .delete(delete_url);
        return res;
    }
}
