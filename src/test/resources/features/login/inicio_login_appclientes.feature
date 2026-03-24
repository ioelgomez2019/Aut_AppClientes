# language: en
@login
Feature: Apertura de AppClientes y manejo de alerta inicial

  Scenario: Abrir app y cerrar alerta con X
    Given que el usuario abre la app AppClientes
    When espera la alerta inicial de la app
    Then cierra la alerta inicial con boton X
