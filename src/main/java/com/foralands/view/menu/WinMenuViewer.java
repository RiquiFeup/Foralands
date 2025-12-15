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
        gui.drawRectangle(new Position(20, 10), 40, 15, "#2E2E2E", ' ');
    }

    @Override
    protected void drawTitle(GUI gui) {
        gui.drawText(new Position(31, 12), getModel().getTitle(), "#FFFF00", "#2E2E2E");
    }

    @Override
    protected void drawEntries(GUI gui) {
        gui.drawText(new Position(30, 15), "You won... for now!", "#FFFFFF", "#2E2E2E");

        String formattedTime = formatDuration(getModel().getCompletionTimeMillis());
        gui.drawText(new Position(28, 18), "Completion Time: " + formattedTime, "#FFFFFF", "#2E2E2E");

        for (int i = 0; i < getModel().getNumberEntries(); i++) {
            String text = getModel().getEntry(i).getText();
            String color = getModel().isSelected(i) ? "#FFD700" : "#FFFFFF";
            String indicator = getModel().isSelected(i) ? "> " : "  ";

            gui.drawText(new Position(33, 22 + i), indicator + text, color, "#2E2E2E");
        }
    }

    private String formatDuration(long millis) {
        long totalSeconds = Math.max(0, millis / 1000);
        long minutes = totalSeconds / 60;
        long seconds = totalSeconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }
}