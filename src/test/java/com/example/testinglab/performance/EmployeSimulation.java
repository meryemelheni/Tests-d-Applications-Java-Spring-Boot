package com.example.testinglab.performance;

import io.gatling.javaapi.core.*;
import io.gatling.javaapi.http.*;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.*;

public class EmployeSimulation extends Simulation {

    /*
     * SLOs (Service Level Objectives) :
     * 1. Temps de réponse max pour GET /api/employes : 300ms au 95e percentile.
     * 2. Taux d'erreur max : < 1%.
     * 3. Charge cible : 30 utilisateurs simultanés rampés sur 10 secondes.
     */

    HttpProtocolBuilder httpProtocol = http
            .baseUrl("http://localhost:8080")
            .acceptHeader("application/json")
            .contentTypeHeader("application/json");

    ScenarioBuilder scn = scenario("Consultation employés")
            .exec(http("GET Liste")
                    .get("/api/employes")
                    .check(status().is(200)))
            .pause(1)
            .exec(http("GET Employé 1")
                    .get("/api/employes/1")
                    .check(status().is(200)));

    {
        setUp(
                scn.injectOpen(rampUsers(30).during(10))
        ).protocols(httpProtocol)
         .assertions(
                global().responseTime().percentile(95).lt(300),
                global().successfulRequests().percent().gt(99.0)
         );
    }
}
