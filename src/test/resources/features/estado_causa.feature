Feature: View case status
  As a logged client
  I want to see the current state of my cases
  So that I can verify if my requests were saved correctly

  Scenario: Accessing Estado de la Causa from VistaCliente
    Given I open the cause home "http://127.0.0.1:8000/abogados/Inicio"
    And I login with "prueba@duoc.cl" and "123456789"
    When I go to clients view
    And I click on the case status button
    Then I should see the case status section loaded
