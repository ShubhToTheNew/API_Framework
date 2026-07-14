package api.test;

import api.endpoints.userEndpoints;
import api.payload.User;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.checkerframework.common.returnsreceiver.qual.This;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.apache.logging.log4j.Logger;

public class UserTest {
    Faker faker;
    User userPayLoad;
    public Logger logger;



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
//        logs
        logger = LogManager.getLogger(this.getClass());
        logger.debug("debugging .....");


    }

    @Test(priority = 1)
    public void  testPostUser()
    {
        logger.info("***************  Creating User ****************");
        Response response = userEndpoints.create_User(userPayLoad);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(),200);
        logger.info("***************  User is created ****************");

    }

    @Test(priority = 2)
    public void testGetUserByName()
    {
        logger.info("***************  fetch User By name ****************");
        Response response = userEndpoints.Read_User(userPayLoad.getUsername());
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(),200);
        logger.info("***************   User is fetched sucessfully  ****************");

    }

    @Test(priority = 3)
    public void testUpdateUserByName()
    {
        logger.info("***************  User Data is updated By name ****************");

//        Update some data using payload
        userPayLoad.setEmail(faker.internet().safeEmailAddress());
        userPayLoad.setFirstname(faker.name().firstName());
        userPayLoad.setLastname(faker.name().lastName());

        Response response = userEndpoints.Update_User(userPayLoad,this.userPayLoad.getUsername());
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(),200);
        logger.info("***************  User Data is updated ****************");


//        Checking data after update
        Response res = userEndpoints.Read_User(userPayLoad.getUsername());
        res.then().log().all();
        Assert.assertEquals(res.getStatusCode(),200);
    }

    @Test(priority = 4)
    public void testDeleteUserByName()
    {
        logger.info("***************  User Data is Deleted By name ****************");
        Response response =  userEndpoints.Delete_User(userPayLoad.getUsername());
       Assert.assertEquals(response.getStatusCode(),200);

    }



}
