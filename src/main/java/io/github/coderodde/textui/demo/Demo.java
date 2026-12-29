package io.github.coderodde.textui.demo;

import io.github.coderodde.textui.VirtualTerminal;
import io.github.coderodde.textui.Window;
import io.github.coderodde.textui.WindowBorderLine;
import static io.github.coderodde.textui.WindowBorderLine.Position.BOTTOM;
import static io.github.coderodde.textui.WindowBorderLine.Position.LEFT;
import static io.github.coderodde.textui.WindowBorderLine.Position.RIGHT;
import static io.github.coderodde.textui.WindowBorderLine.Position.TOP;
import static io.github.coderodde.textui.WindowBorderLine.Thickness.DOUBLE;
import static io.github.coderodde.textui.WindowBorderLine.Thickness.SINGLE;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public final class Demo extends Application {

    @Override
    public void start(Stage stage) {
        VirtualTerminal terminal = new VirtualTerminal(20, 20, 30);
        Window wnd               = new Window(terminal, 10, 10);
        
        wnd.moveTo(2, 2);
        
        Color borderBackground = Color.BLUE;
        Color borderForeground = Color.AQUA;
        
        wnd.setWindowBorderTop(new WindowBorderLine(TOP,
                                                    SINGLE,
                                                    borderBackground,
                                                    borderForeground));
        
        wnd.setWindowBorderRight(new WindowBorderLine(RIGHT,
                                                      SINGLE,
                                                      borderBackground,
                                                      borderForeground));
        
        wnd.setWindowBorderBottom(new WindowBorderLine(BOTTOM, 
                                                       DOUBLE,
                                                       borderBackground,
                                                       borderForeground));
        
        wnd.setWindowBorderLeft(new WindowBorderLine(LEFT,
                                                     DOUBLE,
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