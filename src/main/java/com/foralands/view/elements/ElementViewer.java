package com.foralands.view.elements;

import com.foralands.gui.GUI;
import com.foralands.model.game.elements.Element;
import com.foralands.view.Viewer;


public interface ElementViewer<T extends Element>{
    public void drawElement(T element, GUI gui);
}
