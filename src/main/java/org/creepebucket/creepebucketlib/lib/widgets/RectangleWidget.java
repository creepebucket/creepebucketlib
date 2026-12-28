package org.creepebucket.creepebucketlib.lib.widgets;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.creepebucket.creepebucketlib.lib.api.Coordinate;
import org.creepebucket.creepebucketlib.lib.api.Widget;
import org.creepebucket.creepebucketlib.lib.api.widgets.Renderable;

public class RectangleWidget extends Widget implements Renderable {

    public RectangleWidget(Coordinate pos, Coordinate size) {
        super(pos, size);
    }

    @Override
    public void render(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {

        // 通常矩形作为背景使用, 在这种情况自动选择背景色
        graphics.fill(left(), top(), right(), bottom(), originalMainColor != null ? mainColorInt() : bgColorInt());
    }
}
