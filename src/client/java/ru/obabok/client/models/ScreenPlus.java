package ru.obabok.client.models;

import fi.dy.masa.malilib.gui.widgets.WidgetBase;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

public class ScreenPlus extends Screen {
    protected final List<WidgetBase> widgets = new ArrayList<>();
    protected WidgetBase hoveredWidget = null;
    protected ScreenPlus(Component title) {
        super(title);
    }


    @Override
    public void render(GuiGraphics context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        this.drawWidgets(mouseX, mouseY, context);
        this.drawHoveredWidget(mouseX, mouseY, context);
    }


    public boolean onMouseClicked(double mouseX, double mouseY, int button)
    {
        for (WidgetBase widget : this.widgets)
        {
            if (widget.onMouseClicked((int) mouseX, (int) mouseY, button))
            {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        for (WidgetBase widget : this.widgets)
        {
            widget.onMouseReleased((int) mouseX, (int) mouseY, button);
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    protected void drawWidgets(int mouseX, int mouseY, GuiGraphics drawContext)
    {
        this.hoveredWidget = null;

        if (!this.widgets.isEmpty())
        {
            for (WidgetBase widget : this.widgets)
            {
                widget.render(mouseX, mouseY, false, drawContext);

                if (widget.isMouseOver(mouseX, mouseY))
                {
                    this.hoveredWidget = widget;
                }
            }
        }
    }

    protected boolean shouldRenderHoverStuff()
    {
        return minecraft.screen == this;
    }


    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if(onMouseClicked(mouseX, mouseY, button)) return true;
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        for (WidgetBase widget : this.widgets)
        {
            if (widget.onMouseScrolled((int)mouseX, (int)mouseY, horizontalAmount, verticalAmount))
            {
                return true;
            }
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    protected void drawHoveredWidget(int mouseX, int mouseY, GuiGraphics drawContext)
    {
        if (!this.shouldRenderHoverStuff())
        {
            return;
        }

        if (this.hoveredWidget != null)
        {
            this.hoveredWidget.postRenderHovered(mouseX, mouseY, false, drawContext);
        }
    }

    public <T extends WidgetBase> T addWidget(T widget)
    {
        this.widgets.add(widget);
        return widget;
    }

}
