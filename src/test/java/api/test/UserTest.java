package api.test;

import api.endpoints.userEndpoints;
import api.payload.User;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class UserTest {
    Faker faker;
    User userPayLoad;



    @BeforeClass
    public void setupData()
    {
        faker = new Faker();
        userPayLoad = new User();
        userPayLoad.setId(faker.idNumber().hashCode());
        userPayLoad.setEmail(faker.internet().safeEmailAddress());
        userPayLoad.setUsername(faker.name().username());
        userPayLoad.setFirstname(faker.name().firstName());
        userPayLoad.setLastname(faker.name().lastName());
        userPayLoad.setPassword(faker.internet().password(5,10));
        userPayLoad.setPhone(faker.phoneNumber().cellPhone());
        userPayLoad.setUserStatus(faker.number().numberBetween(0,2));
    }

    @Test(priority = 1)
    public void  testPostUser()
    {
        Response response = userEndpoints.create_User(userPayLoad);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(),200);



    }


}
