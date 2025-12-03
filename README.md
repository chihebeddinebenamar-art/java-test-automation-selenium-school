# Java Test Automation Selenium School

A comprehensive test automation framework built with Java, Selenium WebDriver, and Cucumber BDD for educational purposes. This project demonstrates best practices in UI testing automation for web applications.

## Features

- **Page Object Model (POM)** design pattern implementation
- **Behavior Driven Development (BDD)** with Cucumber
- **Test reporting** with ExtentReports
- **WebDriver management** with centralized configuration
- **Reusable test components** and utilities
- **Structured test organization** following industry standards

## Technology Stack

- Java
- Selenium WebDriver
- Cucumber BDD
- JUnit
- Maven
- ExtentReports

## Project Structure

The framework follows a modular architecture separating concerns between:

- `src/main/java`: Core framework components (Page Objects, Utilities)
- `src/test/java`: Test execution components (Step Definitions, Test Runner, Hooks)
- `src/test/resources`: Cucumber feature files and configuration

## Key Components

- **TestBase**: Centralized WebDriver initialization and configuration
- **Hooks**: Test lifecycle management (setup/teardown)
- **Page Classes**: Encapsulated UI interactions for each page
- **Step Definitions**: Cucumber glue code mapping Gherkin steps to Java methods
- **ExtentManager**: Reporting engine configuration and management
- **CucumberRunner**: Test execution entry point

This framework serves as an educational foundation for learning test automation concepts and can be extended for real-world web application testing scenarios.