package petstore.api.clients;

import io.restassured.response.Response;
import petstore.api.models.Pet;

import static io.restassured.RestAssured.given;

public class PetClient {

    public Response addPet(Pet pet) {
        return given()
                .header("Content-Type", "application/json")
                .body(pet)
                .when()
                .post("/pet")
                .then()
                .extract()
                .response();
    }

    public Response getPetById(long petId) {
        return given()
                .when()
                .get("/pet/" + petId)
                .then()
                .extract()
                .response();
    }

    public Response updatePet(Pet pet) {
        return given()
                .header("Content-Type", "application/json")
                .body(pet)
                .when()
                .put("/pet")
                .then()
                .extract()
                .response();
    }

    public Response deletePet(long petId) {
        return given()
                .when()
                .delete("/pet/" + petId)
                .then()
                .extract()
                .response();
    }

    public Response findPetsByStatus(String status) {
        return given()
                .queryParam("status", status)
                .when()
                .get("/pet/findByStatus")
                .then()
                .extract()
                .response();
    }
}
