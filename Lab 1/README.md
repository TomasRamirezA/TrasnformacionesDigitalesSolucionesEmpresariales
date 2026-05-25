# Stellar Luminosity Modeling
### Linear and Polynomial Regression from First Principles
- author: Tomas Felipe Ramirez Alvarez

## Overview

This project implements linear regression and polynomial regression models from first principles to predict stellar luminosity (L) based on stellar properties: mass (M) and temperature (T). Using real astronomical data from main-sequence stars, we model how luminosity—the total radiated power of a star—depends on its mass and effective surface temperature. The work is part of a Machine Learning Bootcamp embedded in a Digital Transformation and Enterprise Architecture course, emphasizing how machine learning is built, validated, and operated in modern cloud-based enterprise systems.

## General Objective

To design, implement, and evaluate linear and polynomial regression models from first principles in order to model stellar luminosity as a function of physical stellar properties, while gaining practical experience in gradient-based optimization and cloud-based execution.

## content
- 01_part1_linreg_1feature.ipynb
- 02_part2_polyreg.ipynb

## Technologies and Constraints

- Allowed
- Python
- NumPy
- Matplotlib (inline plots)

## Part I: Linear Regression with One Feature
- ### Objective

    Model stellar luminosity  𝐿 L as a linear function of stellar mass 𝑀 M:


-    ![alt text](imagenes/image.png)

## - Key Components

- ![alt text](imagenes/1.png) 
- ![alt text](imagenes/2.png) 
- ![alt text](imagenes/3.png) 
- ![alt text](imagenes/4.png)
- ![alt text](imagenes/5.png) 
- ![alt text](imagenes/6.png) 
- ![alt text](imagenes/7.png) 
- ![alt text](imagenes/8.png)

-----

## Notebook 2: Polynomial Regression with Feature Engineering

## - Objective
The second notebook evolves from simple linear regression to a polynomial and multivariate regression model designed to capture the physical complexity of main-sequence stars. In this exercise, we stop viewing luminosity as a simple line and begin treating it as a surface influenced by multiple variables and physical interactions.

Capture nonlinear and interaction effects using polynomial features:

![alt text](imagenes/image-1.png)

## - Key Components

- ![alt text](imagenes/1.2.png) 
- ![alt text](imagenes/1.3.png) 
- ![alt text](imagenes/1.4.png) 
- ![alt text](imagenes/1.5.png) 
- ![alt text](imagenes/1.6.png) 
- ![alt text](imagenes/1.7.png) 
- ![alt text](imagenes/1.8.png)
- ![alt text](imagenes/1.9.png)
- ![alt text](imagenes/1.10.png) 
- ![alt text](imagenes/1.11.png)

## conclusiones
- Models that include nonlinear terms achieve significantly lower error than purely linear models, confirming that the relationship between stellar mass and luminosity is not strictly proportional.

- The inclusion of the quadratic term 𝑀2 improves the model’s ability to capture the rapidly increasing luminosity of higher-mass stars.

- The interaction term M⋅T provides additional explanatory power, indicating that the effect of stellar mass on luminosity depends on stellar temperature.

- Implementing gradient descent and vectorized gradients from first principles enhances understanding of the training process and highlights the critical role of feature engineering in predictive modeling.