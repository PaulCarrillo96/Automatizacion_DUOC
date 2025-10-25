@Registro
Feature: Client request registration
  In order to request legal assistance
  As an authenticated client
  I want to register a new service request successfully

  Scenario Outline: Authenticated client creates a request from VistaCliente
    Given I open the registration home "<homeUrl>"
    And I log in with "<email>" and "<password>"
    When I go to client view
    When I navigate to the service request form
    And I select service type "<tipo>"
    And I fill the request with title "<titulo>" and description "<descripcion>"
    And I submit the request form
    Then I should see a confirmation or stay on VistaCliente

    Examples:
      | homeUrl                           | email              | password  | tipo          | titulo                 | descripcion                      |
      | http://127.0.0.1:8000/abogados/Inicio | prueba@duoc.cl     | 123456789 | consulta      | Causa de prueba        | Solicitud de asesoría jurídica   |
