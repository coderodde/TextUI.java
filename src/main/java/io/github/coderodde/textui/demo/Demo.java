package io.github.coderodde.textui.demo;

import io.github.coderodde.textui.VirtualTerminal;
import io.github.coderodde.textui.Window;
import io.github.coderodde.textui.WindowBorder;
import static io.github.coderodde.textui.WindowBorder.Thickness.DOUBLE;
import static io.github.coderodde.textui.WindowBorder.Thickness.SINGLE;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public final class Demo extends Application {

    @Override
    public void start(Stage stage) {
        VirtualTerminal terminal = new VirtualTerminal(30, 30, 16);
        Window wnd               = new Window(terminal, 15, 15);
        
        wnd.moveTo(5, 5);
        
        Color borderBackground = Color.BLUE;
        Color borderForeground = Color.AQUA;
        
        wnd.setWindowBorderTop(new WindowBorder(SINGLE,
                                                borderBackground,
                                                borderForeground));
        
        wnd.setWindowBorderRight(new WindowBorder(SINGLE,
                                                  borderBackground,
                                                  borderForeground));
        
        wnd.setWindowBorderBottom(new WindowBorder(DOUBLE,
                                                   borderBackground,
                                                   borderForeground));
        
        wnd.setWindowBorderLeft(new WindowBorder(DOUBLE,
                                                 borderBackground,
                                                 borderForeground));
        
        terminal.pushWindow(wnd);

        terminal.clear();
        
        StackPane root = new StackPane(terminal);

        Scene scene = new Scene(root,
                                terminal.getWidth(),
                                terminal.getHeight());

        stage.setTitle("Virtual Terminal");
        stage.setScene(scene);
        stage.setResizable(false);

        terminal.drawCharacter(3, 2, 'A');
        terminal.draw();
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}