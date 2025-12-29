package com.foralands.view.menu;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.menu.WinMenu;

public class WinMenuViewer extends MenuViewer<WinMenu> {

    public WinMenuViewer(WinMenu menu) {
        super(menu);
    }

    @Override
    protected void drawBackground(GUI gui) {
        int w = 300;
        int h = 200;
        int x = (gui.getWidth() - w) / 2;
        int y = (gui.getHeight() - h) / 2;
        gui.drawRectangle(new Position(x, y), w, h, "#2E2E2E", ' ');
    }

    @Override
    protected void drawTitle(GUI gui) {
        int x = gui.getWidth() / 2 - 142;
        int y = (gui.getHeight() / 2) - 80;
        gui.drawBigText(new Position(x, y), getModel().getTitle(), "#FFFF00");
    }

    @Override
    protected void drawEntries(GUI gui) {
        int centerX = gui.getWidth() / 2;
        int startY = gui.getHeight() / 2;

        gui.drawText(new Position(centerX - 60, startY - 40), "You won... for now!", "#FFFFFF", "#2E2E2E");

        String formattedTime = formatDuration(getModel().getCompletionTimeMillis());
        gui.drawText(new Position(centerX - 70, startY - 20), "Completion Time: " + formattedTime, "#FFFFFF",
                "#2E2E2E");

        int lineHeight = 20;
        for (int i = 0; i < getModel().getNumberEntries(); i++) {
            String text = getModel().getEntry(i).getText();
            String color = getModel().isSelected(i) ? "#FFD700" : "#FFFFFF";
            String indicator = getModel().isSelected(i) ? "> " : "  ";

            gui.drawText(new Position(centerX - 40, startY + 20 + (i * lineHeight)), indicator + text, color,
                    "#2E2E2E");
        }
    }

    private String formatDuration(long millis) {
        long totalSeconds = Math.max(0, millis / 1000);
        long minutes = totalSeconds / 60;
        long seconds = totalSeconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }
}