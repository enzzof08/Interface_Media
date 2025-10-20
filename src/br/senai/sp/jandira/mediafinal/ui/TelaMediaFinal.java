package br.senai.sp.jandira.mediafinal.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TelaMediaFinal extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        stage.setWidth(600);
        stage.setHeight(500);
        stage.setResizable(false);
        stage.setTitle("Média Final");

        //Criar o painel principal (root)
        BorderPane root = new BorderPane();

        //Criar o label com o título da tela
        Label titulo = new Label();
        titulo.setText("Escola SENAI \"Prof. Vicente Amato\"");

        HBox painelSuperior = new HBox();
        painelSuperior.setStyle("-fx-background-color: orange");
        painelSuperior.getChildren().addAll(titulo);
        titulo.setStyle("-fx-font-size: 22; -fx-text-fill:white");
        titulo.setPadding(new Insets(10,0,10,10));

        //Criação do formulário
        VBox painelFormulario = new VBox();
        painelFormulario.setStyle("-fx-background-color:FF6666");
        painelFormulario.setSpacing(5);
        painelFormulario.setPadding(new Insets(10));
        Label lblNomeAluno = new Label("Nome do aluno:");
        Label lblNota1 = new Label("Nota 1:");
        Label lblNota2 = new Label("Nota 2:");
        Label lblNota3 = new Label("Nota 3:");
        Label lblNota4 = new Label("Nota 4:");
        TextField tfNomeAluno = new TextField();
        TextField tfNota1 = new TextField();
        TextField tfNota2 = new TextField();
        TextField tfNota3 = new TextField();
        TextField tfNota4 = new TextField();
        painelFormulario.getChildren().addAll(
                lblNomeAluno, tfNomeAluno,
                lblNota1 , tfNota1,
                lblNota2, tfNota2,
                lblNota3, tfNota3,
                lblNota4, tfNota4
        );

        VBox painelBotoes = new VBox();
        painelBotoes.setPadding(new Insets(0,15,0,0));
        painelBotoes.setSpacing(18);
        painelBotoes.setAlignment(Pos.CENTER);
        painelBotoes.setStyle("-fx-background-color:FF6666");
        Button btCalcularMedia = new Button("Calcular média");
        btCalcularMedia.setPrefWidth(150);
        btCalcularMedia.setPrefHeight(100);
        Button btLimpar = new Button("Limpar");
        btLimpar.setPrefWidth(150);
        btLimpar.setPrefHeight(70);
        Button btSair = new Button("Sair");
        btSair.setPrefWidth(150);
        btSair.setPrefHeight(70);
        painelBotoes.getChildren().addAll(
                btCalcularMedia,
                btLimpar,
                btSair
        );

        VBox painelResultado = new VBox();
        painelResultado.setStyle("-fx-background-color: yellow");
        Label lblResultado = new Label("Resultados");
        Label lblNomeResultado = new Label("Nome do Aluno:");
        Label lblMediaFinal = new Label("Média Final:");
        Label lblSituacao = new Label("Situação:");
        painelResultado.getChildren().addAll(
                lblResultado, lblNomeResultado,
                lblMediaFinal, lblSituacao

        );


        //Adicionando conteudo ao root
        root.setTop(painelSuperior);
        root.setCenter(painelFormulario);
        root.setRight(painelBotoes);
        root.setBottom(painelResultado);

        // Criar o objeto scene
        Scene scene = new Scene(root);

        // Colocar a cena no stage
        stage.setScene(scene);
        stage.show();
    }
}
