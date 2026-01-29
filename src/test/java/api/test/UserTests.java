package api.test;

import api.endpoints.UserEndpoints;
import api.payload.User;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class UserTests {
    Faker faker;
    User userPayload;

    public Logger logger;

    @BeforeClass
    public void setupData(){
    faker = new Faker();
    userPayload = new User();
    userPayload.setId(faker.idNumber().hashCode());
    userPayload.setUsername(faker.name().username());
    userPayload.setFirstName(faker.name().firstName());
    userPayload.setLastName(faker.name().lastName());
    userPayload.setEmail(faker.internet().safeEmailAddress());
    userPayload.setPassword(faker.internet().password(5,10));
    userPayload.setPhone(faker.phoneNumber().cellPhone());

    logger = LogManager.getLogger(this.getClass());

    }

    @Test(priority = 1)
    public void testPostUser(){
        logger.info("********* Creating user **************");
        Response response = UserEndpoints.createUser(userPayload);
        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(),200);
        System.out.println("USERNAME = " + userPayload.getUsername());
        logger.info("************* User is created");
    }

    @Test(priority = 2)
    public void testGetUserByName(){
        logger.info("********* Reading user **************");
        System.out.println("USERNAME = " + userPayload.getUsername());

        Response response = UserEndpoints.readUser(this.userPayload.getUsername());
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);
        logger.info("********* Fetched the user details **************");
    }

    @Test(priority = 3)
            public void testUpdateUser() {
        logger.info("********* Updating user **************");
        userPayload.setFirstName(faker.name().firstName());
        userPayload.setLastName(faker.name().lastName());
        userPayload.setEmail(faker.internet().safeEmailAddress());
        Response response = UserEndpoints.updateUser(userPayload, this.userPayload.getUsername());
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);
        logger.info("********* User updated **************");

    }

    @Test(priority = 4)
    public void deleteUserByName(){
        logger.info("********* deleting User **************");
        Response response = UserEndpoints.deleteUser(this.userPayload.getUsername());
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);
        logger.info("********* User deleted **************");
    }
}
