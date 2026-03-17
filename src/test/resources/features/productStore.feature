
@testProductStore
Feature: Product - Store

  Scenario Outline: Validación del flujo de compra

    Given estoy en la página de la tienda
    And me logueo con mi correo "<email>" y clave "<clave>"
    Then valido la autenticacion "<resultadoLogin>"

    When navego a la categoria "<categoria>" y subcategoria "<subcategoria>"
    And agrego 2 unidades del primer producto al carrito
    Then valido en el popup la confirmación del producto agregado
    And valido en el popup que el monto total sea calculado correctamente

    When finalizo la compra
    Then valido el titulo de la pagina del carrito
    And vuelvo a validar el calculo de precios en el carrito

    Examples:
      | email            | clave         | categoria | subcategoria | resultadoLogin |
      | abvvs@test.com     | Test1234567#$  | Clothes   | Men          | OK             |
      | abvvs1@test.com   | Test12345678#$     | Clothes   | Men          | FAIL           |
      | abvvs@test.com     | Test1234567#$  | Autos     | Men          | OK             |