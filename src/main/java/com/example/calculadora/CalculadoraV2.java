package com.example.calculadora;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class CalculadoraV2 extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        String styleBoton = "-fx-font-size: 30px;";
        String guardarNumero = "";





        //CONTENEDOR ROOT
        VBox root = new VBox();


        //Display
        TextField display = new TextField();

        //Contenedor
        HBox contenedor = new HBox();

        //Boton igual
        Button botonIgual = new Button("=");



        //Teclado
        GridPane teclado = new GridPane();
        teclado.setHgap(5);
        teclado.setVgap(5);




        //Botones
        Button boton7 = new Button("7");
        Button boton8 = new Button("8");
        Button boton9 = new Button("9");
        Button botonBorrar = new Button("<-");
        Button boton4 = new Button("4");
        Button boton5 = new Button("5");
        Button boton6 = new Button("6");
        Button botonResta = new Button("-");
        Button boton1 = new Button("1");
        Button boton2 = new Button("2");
        Button boton3 = new Button("3");
        Button botonDivision = new Button("/");
        Button boton0 = new Button("0");
        Button botonComa = new Button(".");
        Button botonMultiplicacion = new Button("x");
        Button botonSuma = new Button("+");



        //Estilos

        contenedor.setAlignment(Pos.CENTER);
        contenedor.setPadding(new Insets(10));


        display.setStyle("-fx-font-size: 30px;");

        teclado.setPadding(new Insets(10));

        botonIgual.setStyle(styleBoton);
        botonIgual.setPrefSize(100, 335);

        boton1.setStyle(styleBoton);
        boton1.setPrefSize(80, 80);

        boton2.setStyle(styleBoton);
        boton2.setPrefSize(80, 80);

        boton3.setStyle(styleBoton);
        boton3.setPrefSize(80, 80);

        botonBorrar.setStyle(styleBoton);
        botonBorrar.setPrefSize(80, 80);

        boton4.setStyle(styleBoton);
        boton4.setPrefSize(80, 80);

        boton5.setStyle(styleBoton);
        boton5.setPrefSize(80, 80);

        boton6.setStyle(styleBoton);
        boton6.setPrefSize(80, 80);

        botonResta.setStyle(styleBoton);
        botonResta.setPrefSize(80, 80);

        boton7.setStyle(styleBoton);
        boton7.setPrefSize(80, 80);

        boton8.setStyle(styleBoton);
        boton8.setPrefSize(80, 80);

        boton9.setStyle(styleBoton);
        boton9.setPrefSize(80, 80);

        botonDivision.setStyle(styleBoton);
        botonDivision.setPrefSize(80, 80);

        boton0.setStyle(styleBoton);
        boton0.setPrefSize(80, 80);

        botonComa.setStyle(styleBoton);
        botonComa.setPrefSize(80, 80);

        botonMultiplicacion.setStyle(styleBoton);
        botonMultiplicacion.setPrefSize(80, 80);

        botonSuma.setStyle(styleBoton);
        botonSuma.setPrefSize(80, 80);



        boton1.setOnAction(event -> {
            display.setText(display.getText() + "1");
        });
        boton2.setOnAction(event -> {
            display.setText(display.getText() + "2");
        });
        boton3.setOnAction(event -> {
            display.setText(display.getText() + "3");
        });
        boton4.setOnAction(event -> {
            display.setText(display.getText() + "4");
        });
        boton5.setOnAction(event -> {
            display.setText(display.getText() + "5");
        });
        boton6.setOnAction(event -> {
            display.setText(display.getText() + "6");
        });
        boton7.setOnAction(event -> {
            display.setText(display.getText() + "7");
        });
        boton8.setOnAction(event -> {
            display.setText(display.getText() + "8");
        });
        boton9.setOnAction(event -> {
            display.setText(display.getText() + "9");
        });
        boton0.setOnAction(event -> {
            display.setText(display.getText() + "0");
        });
        //Para controlar que no se pueda poner 2 simbolos repetidos, si ya contiene el simbolo voy a hacer que se borre
        botonComa.setOnAction(event -> {
            if(display.getText().contains(".")){
                display.setText(display.getText().replace(".", ""));
            }else {
                display.setText(display.getText() + ".");
            }
        });

        botonSuma.setOnAction(event -> {
            if(display.getText().contains("+")){
                display.setText(display.getText().replace("+", ""));
            } else {
                display.setText(display.getText() + "+");
            }
        });

        botonResta.setOnAction(event -> {
            if(display.getText().contains("-")){
                display.setText(display.getText().replace("-", ""));
            }else {
                display.setText(display.getText() + "-");
            }
        });

        botonMultiplicacion.setOnAction(event -> {
            if(display.getText().contains("*")){
                display.setText(display.getText().replace("*", ""));
            } else {
                display.setText(display.getText() + "*");
            }
        });

        botonDivision.setOnAction(event -> {
            if(display.getText().contains("/")){
                display.setText(display.getText().replace("/", ""));
            } else {
            display.setText(display.getText() + "/");
            }
        });

        //Botón Borrar
        botonBorrar.setOnAction(event -> {
            display.setText("");
        });

        //Botón Igual
        botonIgual.setOnAction(event -> {
            try {
                String expresion = display.getText();

                // Si no hay expresión, no hacer nada
                if (expresion.isEmpty()) return;

                // Evaluar expresión simple con múltiples operaciones
                double resultado = evaluarExpresionSimple(expresion);
                display.setText(String.valueOf(resultado));

            } catch (Exception e) {
                display.setText("Error");
            }
        });

        //Añadimos los botones al teclado
        teclado.add(boton7, 0, 0);
        teclado.add(boton8, 1, 0);
        teclado.add(boton9, 2, 0);
        teclado.add(botonBorrar, 3, 0);
        teclado.add(boton4, 0, 1);
        teclado.add(boton5, 1, 1);
        teclado.add(boton6, 2, 1);
        teclado.add(botonResta, 3, 1);
        teclado.add(boton1, 0, 2);
        teclado.add(boton2, 1, 2);
        teclado.add(boton3, 2, 2);
        teclado.add(botonSuma, 3, 2);
        teclado.add(boton0, 0, 3);
        teclado.add(botonComa, 1, 3);
        teclado.add(botonMultiplicacion, 2, 3);
        teclado.add(botonDivision, 3, 3);





        //Añadimos el display y teclado al root
        root.getChildren().addAll(display);
        root.getChildren().add(contenedor);

        //Añadimos el teclado al contenedor
        contenedor.getChildren().addAll(teclado, botonIgual);


        //Escena
        Scene scene = new Scene(root, 500, 500);
        //Stage
        stage.setTitle("Calculadora");
        stage.setScene(scene);
        stage.setResizable(false); //Impide que se pueda redimensionar la ventana
        stage.show();
    }
    // Metodo simple para evaluar expresiones
    private double evaluarExpresionSimple(String expresion) {
        // Para expresiones simples como a+b+c o a*b+c
        String[] numeros;
        double resultado;

        if (expresion.contains("+")) {
            numeros = expresion.split("\\+");
            resultado = 0;
            for (String num : numeros) {
                resultado += evaluarExpresionSimple(num); // Evaluar cada parte por si tiene más operaciones
            }
        } else if (expresion.contains("-")) {
            numeros = expresion.split("\\-");
            resultado = evaluarExpresionSimple(numeros[0]);
            for (int i = 1; i < numeros.length; i++) {
                resultado -= evaluarExpresionSimple(numeros[i]);
            }
        } else if (expresion.contains("*")) {
            numeros = expresion.split("\\*");
            resultado = 1;
            for (String num : numeros) {
                resultado *= evaluarExpresionSimple(num);
            }
        } else if (expresion.contains("/")) {
            numeros = expresion.split("\\/");
            resultado = evaluarExpresionSimple(numeros[0]);
            for (int i = 1; i < numeros.length; i++) {
                resultado /= evaluarExpresionSimple(numeros[i]);
            }
        } else {
            // Si no hay operadores, es un número simple
            return Double.parseDouble(expresion);
        }

        return resultado;
    }
}
