# Product Explorer

## Project Overview

Product Explorer is an Android application developed using Kotlin and Jetpack Compose. It allows users to browse products retrieved from the DummyJSON API, search for products, and save their favourite products locally.

The application demonstrates API integration, JSON parsing, local database storage, and the MVVM architecture.

## Features

- **Browse Products:** Retrieve and display products from the DummyJSON API.
- **Search Products:** Search the loaded products by title.
- **Favourite Products:** Add products to favourites and remove them when no longer needed.
- **Local Storage:** Save favourite products using Room Database.
- **Data Persistence:** Favourite products remain saved even after closing and reopening the application.
- **Loading and Error Handling:** Display loading indicators and error messages when retrieving products.

## Technologies Used

- Kotlin
- Android Studio
- Jetpack Compose
- Material 3
- Retrofit
- Gson
- Room Database
- Kotlin Coroutines
- StateFlow
- MVVM Architecture

## API Integration

The application retrieves product information from the DummyJSON API.

API Base URL:

`https://dummyjson.com/`

Endpoint:

`GET /products`

The API response is converted into Kotlin data classes using Gson.

## Local Database

Room Database is used to store favourite products locally.

The database includes:

- **ProductEntity:** Defines the product information stored in the database.
- **ProductDao:** Provides database operations such as inserting, retrieving, and deleting favourite products.
- **ProductDatabase:** Creates and manages the local database.

## Architecture

The application follows the Model-View-ViewModel (MVVM) architecture.

- **UI Layer:** Jetpack Compose displays products and handles user interactions.
- **ViewModel:** Manages application state and coordinates user actions.
- **Repository:** Connects the remote API and local database.
- **Data Layer:** Contains Retrofit API services, data models, Room entities, DAO, and database.

## Project Learning Objectives

This project demonstrates practical understanding of:

1. Fetching data from a REST API using Retrofit.
2. Parsing JSON responses using Gson.
3. Managing asynchronous operations using Kotlin Coroutines.
4. Creating and managing a local database using Room.
5. Implementing reactive UI state using StateFlow.
6. Applying MVVM architecture in an Android application.
7. Building user interfaces with Jetpack Compose.

## Developer

Developed as part of the Android Application Development coursework.

