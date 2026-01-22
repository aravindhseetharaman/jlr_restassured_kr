package petstore.tests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import petstore.api.base.ApiBase;
import petstore.api.clients.PetClient;
import petstore.api.models.Pet;
import petstore.reports.ExtentTestManager;

import java.util.Collections;

public class PetTests extends ApiBase {

    private final PetClient petClient = new PetClient();

    @Test(priority = 1, description = "Add a new pet and verify it")
    public void testAddAndGetPet() {
        Pet pet = new Pet(123456L, "AravindhPet", "available",
                Collections.singletonList("https://example.com/photo1"));
        ExtentTestManager.getTest().info("Sending POST /pet request");
        Response createResp = petClient.addPet(pet);
        ExtentTestManager.getTest().info("Validating POST response");
        Assert.assertEquals(createResp.statusCode(), 200);
        Assert.assertEquals(createResp.jsonPath().getString("name"), "AravindhPet");

        ExtentTestManager.getTest().info("Sending GET /pet/{id} request");
        Response getResp = petClient.getPetById(123456L);
        Assert.assertEquals(getResp.statusCode(), 200);
        Assert.assertEquals(getResp.jsonPath().getString("name"), "AravindhPet");
    }

    @Test(priority = 2, description = "Update pet status")
    public void testUpdatePetStatus() {
        Pet pet = new Pet(123457L, "StatusPet", "available",
                Collections.singletonList("https://example.com/photo2"));
        petClient.addPet(pet);

        pet.status = "sold";
        Response updateResp = petClient.updatePet(pet);

        ExtentTestManager.getTest().info("Sending update request");
        Assert.assertEquals(updateResp.statusCode(), 200);
        Assert.assertEquals(updateResp.jsonPath().getString("status"), "sold");
    }

    @Test(priority = 3, description = "Delete a pet and verify deletion")
    public void testDeletePet() {
        Pet pet = new Pet(123458L, "DeletePet", "available",
                Collections.singletonList("https://example.com/photo3"));
        petClient.addPet(pet);
        ExtentTestManager.getTest().info("Delete pet request");

        Response deleteResp = petClient.deletePet(123458L);
        Assert.assertEquals(deleteResp.statusCode(), 200);

        Response getResp = petClient.getPetById(123458L);
        Assert.assertEquals(getResp.statusCode(), 404);
    }

    @Test(priority = 4, description = "Find pets by status")
    public void testFindPetsByStatus() {
        Response resp = petClient.findPetsByStatus("available");
        ExtentTestManager.getTest().info("Validating GET response");;
        Assert.assertEquals(resp.statusCode(), 200);
        Assert.assertTrue(resp.jsonPath().getList("$").size() > 0);
    }
}
