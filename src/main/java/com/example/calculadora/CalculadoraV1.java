/**
 * Autor: Francisco Manuel González Aguilera
 * Curso: 2º DAM 2025/2026
 * Asignatura: Desarrollo de Interfaces
 * Actividad: U01_Act2 Calculadora JavaFX
 */
/*
2. Realizar una calculadora con las siguientes características:

Que muestre la operación que se esté realizando en este momento (4567 + 30000 = ).
Que muestre el resultado en grande (34567).
Que tenga el botón = más grande que los demás, que ocupe toda la altura de la zona de botones.
Que el botón = reinicie las operaciones.
Que exista un botón de borrado, que borre lo anterior, o que reinicie la operación, lo que prefieras.
 */

package com.example.calculadora;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class CalculadoraV1 extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        String styleBotonNumbers = ("-fx-font-size: 30px; -fx-text-fill: white; -fx-background-color: rgb(47,47,47); -fx-background-radius: 50%; fx-border-radius: 50%; -fx-cursor: hand;");
        String styleBotonOperators = ("-fx-font-size: 30px; -fx-text-fill: white; -fx-background-color: #fd9100; -fx-background-radius: 50%; fx-border-radius: 50%; -fx-cursor: hand;");
        String styleBotonIgual = ("-fx-font-size: 40px; -fx-text-fill: white; -fx-background-color: #fd9100; -fx-background-radius: 20%; fx-border-radius: 20%; -fx-cursor: hand;");

        //CONTENEDOR ROOT
        VBox root = new VBox();

        //Display
        TextField display = new TextField("0");
        display.setEditable(false);

        //Resultado
        Label labelResultado = new Label();

        //Contenedor
        HBox contenedor = new HBox();

        //Boton igual
        Button botonIgual = new Button("=");

        //Teclado
        GridPane teclado = new GridPane();
        teclado.setHgap(10);
        teclado.setVgap(15);

        //Botones
        Button boton7 = new Button("7");
        Button boton8 = new Button("8");
        Button boton9 = new Button("9");
        Button botonBorrar = new Button("AC");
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


        //ESTILOS
        //Root
        root.setStyle("-fx-background-color: rgb(0,0,0);");
        //Contenedor
        contenedor.setAlignment(Pos.CENTER);
        contenedor.setStyle("-fx-background-color: rgb(0,0,0); -fx-padding: 0 10px 0 0;");
        //Display
        display.setStyle("-fx-font-size: 30px; -fx-text-fill: #5b5b5b; -fx-background-color: rgb(0,0,0);");
        //Resultado
        labelResultado.setStyle("-fx-font-size: 50px; -fx-text-fill: white");
        //Teclado
        teclado.setPadding(new Insets(20));

        //BotonIgual
        botonIgual.setStyle(styleBotonIgual);
        botonIgual.setPrefSize(120, 400);
        botonIgual.addEventFilter(MouseEvent.MOUSE_ENTERED, e -> botonIgual.setStyle("-fx-font-size: 40px; -fx-text-fill: #fd9100; -fx-background-color: #ffffff; -fx-background-radius: 20%; fx-border-radius: 20%; -fx-cursor: hand;"));
        botonIgual.addEventFilter(MouseEvent.MOUSE_EXITED, e -> botonIgual.setStyle("-fx-font-size: 30px; -fx-text-fill: white; -fx-background-color: #fd9100; -fx-background-radius: 20%; fx-border-radius: 20%; -fx-cursor: hand;"));

        // Arrays de botones por tipo
        Button[] botonesNumeros = {boton0, boton1, boton2, boton3, boton4, boton5, boton6, boton7, boton8, boton9, botonComa};
        Button[] botonesOperadores = {botonSuma, botonResta, botonMultiplicacion, botonDivision, botonBorrar};

        // Aplicar estilos a todos los botones numéricos
        for (Button boton : botonesNumeros) {
            boton.setStyle(styleBotonNumbers);
            boton.setPrefSize(90, 90);
            eventHoverNumbers(boton);
        }

        // Aplicar estilos a todos los botones operadores
        for (Button boton : botonesOperadores) {
            boton.setStyle(styleBotonOperators);
            boton.setPrefSize(90, 90);
            eventHoverOperators(boton);
        }

        //Eventos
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

        botonComa.setOnAction(event -> {
            // Con split divido la cadena en numeros usando los operadores como delimitadores
            String[] numeros = display.getText().split("[+\\-*/]");
            //Accedo a la ultima posicion del array para ver el ultimo numero introducido
            String ultimoNumero = numeros[numeros.length - 1];

            // Verificar si el último número ya tiene punto
            if (!ultimoNumero.contains(".")) {
                display.setText(display.getText() + ".");
            }
        });

        botonSuma.setOnAction(event -> {
            if(display.getText().contains("+") || display.getText().contains("-") || display.getText().contains("*") || display.getText().contains("/")) {
                display.setText(display.getText() + "");
            }else{
                display.setText(display.getText() + "+");
            }
        });

        botonResta.setOnAction(event -> {
            if(display.getText().contains("-" ) || display.getText().contains("+") || display.getText().contains("*") || display.getText().contains("/")) {
                display.setText(display.getText() + "");
            } else {
                display.setText(display.getText() + "-");
            }
        });

        botonMultiplicacion.setOnAction(event -> {
            if(display.getText().contains("*") || display.getText().contains("-") || display.getText().contains("+") || display.getText().contains("/")) {
                display.setText(display.getText() + "");
            } else {
                display.setText(display.getText() + "*");
            }
        });

        botonDivision.setOnAction(event -> {
            if(display.getText().contains("/") || display.getText().contains("-") || display.getText().contains("+") || display.getText().contains("*")) {
                display.setText(display.getText() + "");
            } else {
            display.setText(display.getText() + "/");
            }
        });

        botonIgual.setOnAction(event -> {
            String memoria = display.getText();
            double resultado = 0;

            System.out.println(memoria);
            if(memoria.contains("+")){
                String[] partes = memoria.split("\\+");
                resultado = Double.parseDouble(partes[0]) + Double.parseDouble(partes[1]);
                System.out.println(resultado);
                labelResultado.setText(String.valueOf(resultado));
                display.setText("0");


            }else if(memoria.contains("-")){
                String[] partes = memoria.split("\\-");
                resultado = Double.parseDouble(partes[0]) - Double.parseDouble(partes[1]);
                System.out.println(resultado);
                labelResultado.setText(String.valueOf(resultado));
                display.setText("0");
            }else if(memoria.contains("*")){
                String[] partes = memoria.split("\\*");
                resultado = Double.parseDouble(partes[0]) * Double.parseDouble(partes[1]);
                System.out.println(resultado);
                labelResultado.setText(String.valueOf(resultado));
                display.setText("0");
            }else if(memoria.contains("/")) {
                String[] partes = memoria.split("\\/");
                resultado = Double.parseDouble(partes[0]) / Double.parseDouble(partes[1]);
                if(Double.parseDouble(partes[1]) == 0){
                    display.setText("Error /0");
                } else {
                    System.out.println(resultado);
                    labelResultado.setText(String.valueOf(resultado));
                    display.setText("0");
                }
            }
        });

        botonBorrar.setOnAction(event -> {
            display.setText("");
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

        //Añadimos el display, labelResultado y contenedor del teclado al root
        root.getChildren().addAll(display, labelResultado);
        root.getChildren().add(contenedor);

        //Añadimos el teclado al contenedor
        contenedor.getChildren().addAll(teclado, botonIgual);

        //Escena
        Scene scene = new Scene(root, 500, 600);

        //Stage
        stage.setTitle("Calculadora");
        stage.setScene(scene);
        stage.setResizable(false); //Impide que se pueda redimensionar la ventana
        stage.show();

    }
    //MÉTODOS
    //Metodo para aplicar el mismo estilo a todos los botones numericos
    private void aplicarEstiloBotonNumbers(Button boton){
        String styleBotonNumbers = ("-fx-font-size: 30px; -fx-text-fill: white; -fx-background-color: rgb(47,47,47); -fx-background-radius: 50%; fx-border-radius: 50%; -fx-cursor: hand;");

        boton.setStyle(styleBotonNumbers);
    }
    //Metodo para aplicar el estilo a todos los botones especiales
    private void aplicarEstiloBotonOperators (Button boton){
        String styleBotonOperators = ("-fx-font-size: 30px; -fx-text-fill: white; -fx-background-color: #fd9100; -fx-background-radius: 50%; fx-border-radius: 50%; -fx-cursor: hand;");

        boton.setStyle(styleBotonOperators);
    }

    //Metodo para aplicar el estilo al pasar el ratón por encima
    private void estiloBotonHover(Button boton){

        boton.setStyle("-fx-background-color: rgb(255,255,255);-fx-text-fill: #fd9100;-fx-font-size: 30px; -fx-background-radius: 50%; fx-border-radius: 50%; -fx-cursor: hand;");
    }
    //Metodo para aplicar el evento hover a todos los botones numéricos
    private void eventHoverNumbers(Button boton){
        boton.addEventFilter(MouseEvent.MOUSE_ENTERED, e -> estiloBotonHover(boton));
        boton.addEventFilter(MouseEvent.MOUSE_EXITED, e -> aplicarEstiloBotonNumbers(boton));
    }
    //Metodo para aplicar el evento hover a todos los botones operadores
    private void eventHoverOperators(Button boton){
        boton.addEventFilter(MouseEvent.MOUSE_ENTERED, e -> estiloBotonHover(boton));
        boton.addEventFilter(MouseEvent.MOUSE_EXITED, e -> aplicarEstiloBotonOperators(boton));
    }
}
