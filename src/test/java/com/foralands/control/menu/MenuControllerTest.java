package com.foralands.control.menu;

import com.foralands.Application.Game;
import com.foralands.gui.GUI;
import com.foralands.model.menu.Entry;
import com.foralands.model.menu.Menu;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class MenuControllerTest {

    private MenuControllerStub controller;
    private Menu menu;
    private Game game;

    @BeforeEach
    public void setUp() {
        menu = mock(Menu.class);
        controller = new MenuControllerStub(menu);
        game = mock(Game.class);
    }

    @Test
    public void testStepUp() throws IOException {
        controller.step(game, GUI.ACTION.UP, 100);
        verify(menu).previousEntry();
    }

    @Test
    public void testStepDown() throws IOException {
        controller.step(game, GUI.ACTION.DOWN, 100);
        verify(menu).nextEntry();
    }

    @Test
    public void testStepSelect() throws IOException {
        Entry entry = new Entry("Test");
        when(menu.getCurrentEntry()).thenReturn(entry);

        controller.step(game, GUI.ACTION.SELECT, 100);

        assert (controller.executedEntry == entry);
    }

    @Test
    public void testStepOther() throws IOException {
        controller.step(game, GUI.ACTION.NONE, 100);
        verify(menu, never()).nextEntry();
        verify(menu, never()).previousEntry();
        assert (controller.executedEntry == null);
    }

    static class MenuControllerStub extends MenuController<Menu> {
        public Entry executedEntry;

        public MenuControllerStub(Menu menu) {
            super(menu);
        }

        @Override
        protected void execute(Game game, Entry entry) {
            this.executedEntry = entry;
        }
    }
}
