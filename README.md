# EcommerceStore
 A Java Spring Boot backend application with RESTful APIs to manage items, featuring in-memory storage, input validation, and easy-to-use endpoints.

Project Overview

This is a simple Java backend application that implements a RESTful API for managing a collection of items, such as e-commerce products or movies.

The project is built using Spring Boot and uses in-memory storage (ArrayList) to store items. No database or JPA is required.

This project is a sample task for a Freelance Java Developer opportunity.


Features / API Endpoints
1. Add a new item

Method: POST

URL: /itemStore

Request Body (JSON):

{
  "id":1
  "name": "Laptop",
  "description": "Gaming Laptop"
}

2. Get a single item by ID

Method: GET

URL: /itemStore/singleItem/?id=1

Example: /itemStore/singleItem/1

Response: Returns the item with the given ID

3. Get all items

Method: GET

URL: /itemStore/allItems

Response: Returns all items stored in memory
