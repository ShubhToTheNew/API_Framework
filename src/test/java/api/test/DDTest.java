package api.test;

import api.endpoints.userEndpoints;
import api.payload.User;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import api.utilities.DataProviders;

public class DDTest {



    @Test(priority = 1, dataProvider="Data",dataProviderClass = DataProviders.class)

    public void testPostUser(String userID , String UserName , String FirstName , String LastName , String Email , String Password , String Phone)
    {
        User userPayLoad = new User();
        userPayLoad.setId(Integer.parseInt(userID));
        userPayLoad.setUsername(UserName);
        userPayLoad.setFirstname(FirstName);
        userPayLoad.setLastname(LastName);
        userPayLoad.setEmail(Email);
        userPayLoad.setPassword(Password);
        userPayLoad.setPhone(Phone);

        Response response = userEndpoints.create_User(userPayLoad);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(),200);
    }

    @Test(priority = 2, dataProvider="UserNames",dataProviderClass = DataProviders.class)
    public void testDeleteUser(String username)
    {
        Response response =  userEndpoints.Delete_User(username);
        Assert.assertEquals(response.getStatusCode(),200);
    }





}
