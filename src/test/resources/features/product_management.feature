Feature: Product Management
  As a logged-in user
  I want to manage products in the system
  So that I can add and remove product listings

  Scenario: Successfully add a new product with valid data
    Given the product API is available
    When I submit a product with the following data:
      | name             | title                    | price | imageUrl                        | notes                  |
      | Wireless Headphones | Premium Sound Experience | 49.99 | https://example.com/image.jpg   | Great noise cancelling |
    Then the product should be created successfully
    And the response should contain the product name "Wireless Headphones"

  Scenario: Fail to add product with missing name
    Given the product API is available
    When I submit a product with the following data:
      | name | title           | price | imageUrl | notes |
      |      | Some Title Here | 19.99 |          |       |
    Then the product creation should fail with validation errors
    And the product error response should contain a message for field "name"

  Scenario: Fail to add product with invalid price
    Given the product API is available
    When I submit a product with the following data:
      | name        | title       | price | imageUrl | notes |
      | Test Product | Test Title  | 0     |          |       |
    Then the product creation should fail with validation errors
    And the product error response should contain a message for field "price"

  Scenario: Fail to add product with missing title
    Given the product API is available
    When I submit a product with the following data:
      | name        | title | price | imageUrl | notes |
      | Test Product |       | 9.99  |          |       |
    Then the product creation should fail with validation errors
    And the product error response should contain a message for field "title"

  Scenario: Successfully delete an existing product
    Given the product API is available
    When I submit a product with the following data:
      | name          | title        | price | imageUrl | notes        |
      | Delete Me     | To Be Deleted | 5.00  |          | temp product |
    Then the product should be created successfully
    When I delete the product by ID
    Then the product should be deleted successfully
