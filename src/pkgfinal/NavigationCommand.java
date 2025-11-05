package pkgfinal;

import javax.swing.JFrame;

public class NavigationCommand implements Command {

    private final ScreenFactory screenFactory;
    private final ScreenType target;
    private final JFrame current;

    public NavigationCommand(ScreenFactory screenFactory, ScreenType target, JFrame current) {
        this.screenFactory = screenFactory;
        this.target = target;
        this.current = current;
    }

    @Override
    public void execute() {
        JFrame next = screenFactory.create(target);
        next.setVisible(true);
        if (current != null) {
            current.dispose();
        }
    }
}
