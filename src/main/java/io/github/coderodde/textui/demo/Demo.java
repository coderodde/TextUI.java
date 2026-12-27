package io.github.coderodde.textui.demo;

import io.github.coderodde.textui.VirtualTerminal;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public final class Demo extends Application {

    @Override
    public void start(Stage stage) {
        VirtualTerminal terminal = new VirtualTerminal(80, 25, 16);

        terminal.clear();
        
        StackPane root = new StackPane(terminal);

        Scene scene = new Scene(root,
                                terminal.getWidth(),
                                terminal.getHeight());

        stage.setTitle("Virtual Terminal");
        stage.setScene(scene);
        stage.setResizable(false);

        terminal.drawCharacter(3, 2, 'A');

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}