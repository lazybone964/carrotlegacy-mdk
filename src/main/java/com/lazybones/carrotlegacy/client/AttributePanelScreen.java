package com.lazybones.carrotlegacy.client;

import com.lazybones.carrotlegacy.CarrotLegacy;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * 属性面板：纯黑背景，只有文字，左列原版属性、右列本模组属性。
 * 按 P 打开（可在按键设置里改），ESC 关闭，滚轮上下翻。
 */
public class AttributePanelScreen extends Screen {

    private static final int BG = 0xFF000000;
    private static final int TITLE_COLOR = 0xFFFFFFFF;
    private static final int HEADER_COLOR = 0xFFFFD37A;
    private static final int TEXT_COLOR = 0xFFDCDCDC;
    private static final int VALUE_COLOR = 0xFFFFFFFF;
    private static final int HINT_COLOR = 0xFF7A7A7A;
    private static final int SCROLL_BAR_COLOR = 0xFF555555;
    private static final int SCROLL_THUMB_COLOR = 0xFFBBBBBB;

    private static final int ROW_HEIGHT = 10;
    private static final int HEADER_HEIGHT = 14;
    private static final int TOP = 18;
    private static final int PAD = 8;
    private static final int BOTTOM_RESERVE = 13;

    private final List<Entry> vanilla = new ArrayList<>();
    private final List<Entry> modded = new ArrayList<>();
    private double scroll;
    private double maxScroll;

    public AttributePanelScreen() {
        super(Component.translatable("screen.carrotlegacy.attributes"));
    }

    @Override
    protected void init() {
        vanilla.clear();
        modded.clear();
        scroll = 0;
        Player player = this.minecraft == null ? null : this.minecraft.player;
        if (player == null) return;

        List<Attribute> all = new ArrayList<>(ForgeRegistries.ATTRIBUTES.getValues());
        all.sort(Comparator.comparing(Attribute::getDescriptionId));

        for (Attribute attribute : all) {
            ResourceLocation id = ForgeRegistries.ATTRIBUTES.getKey(attribute);
            if (id == null) continue;
            boolean isVanilla = "minecraft".equals(id.getNamespace());
            boolean isMod = CarrotLegacy.MOD_ID.equals(id.getNamespace());
            if (!isVanilla && !isMod) continue;
            if (!player.getAttributes().hasAttribute(attribute)) continue;

            String name = Component.translatable(attribute.getDescriptionId()).getString();
            String value = formatValue(id, player.getAttributeValue(attribute));
            (isVanilla ? vanilla : modded).add(new Entry(name, value));
        }

        maxScroll = Math.max(0, contentHeight() - visibleHeight());
        CarrotLegacy.LOGGER.info("[carrotlegacy] attribute panel init: vanilla={} modded={} contentHeight={} visibleHeight={} maxScroll={}",
                vanilla.size(), modded.size(), contentHeight(), visibleHeight(), maxScroll);
    }

    /** 减免类显示成百分比，倍率类显示成倍率，普通数值保留两位小数 */
    private static String formatValue(ResourceLocation id, double value) {
        String path = id.getPath();
        if (path.endsWith("_resist_percent")) {
            return String.format("%.1f%%", value * 100.0D);
        }
        if (path.endsWith("_percent")) {
            return String.format("%.2f", value);
        }
        return String.format("%.2f", value);
    }

    private int contentHeight() {
        int rows = Math.max(vanilla.size(), modded.size());
        return HEADER_HEIGHT + rows * ROW_HEIGHT;
    }

    private int visibleHeight() {
        return this.height - BOTTOM_RESERVE - TOP;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        graphics.fill(0, 0, this.width, this.height, BG);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, 6, TITLE_COLOR);

        int columnWidth = (this.width - PAD * 3) / 2;
        int leftX = PAD;
        int rightX = PAD * 2 + columnWidth;

        graphics.enableScissor(0, TOP, this.width, this.height - BOTTOM_RESERVE);
        drawColumn(graphics, vanilla, leftX, columnWidth, "screen.carrotlegacy.vanilla");
        drawColumn(graphics, modded, rightX, columnWidth, "screen.carrotlegacy.mod");
        graphics.disableScissor();

        drawScrollBar(graphics);

        String hint = Component.translatable("screen.carrotlegacy.hint").getString();
        graphics.drawCenteredString(this.font, hint, this.width / 2, this.height - 10, HINT_COLOR);
    }

    private void drawColumn(GuiGraphics graphics, List<Entry> entries, int x, int width, String headerKey) {
        int y = (int) (TOP - scroll);
        graphics.drawString(this.font, Component.translatable(headerKey), x, y, HEADER_COLOR, false);
        y += HEADER_HEIGHT;
        for (Entry entry : entries) {
            graphics.drawString(this.font, entry.name, x, y, TEXT_COLOR, false);
            graphics.drawString(this.font, entry.value, x + width - this.font.width(entry.value), y, VALUE_COLOR, false);
            y += ROW_HEIGHT;
        }
    }

    private void drawScrollBar(GuiGraphics graphics) {
        if (maxScroll <= 0) return;
        int barX = this.width - 6;
        int barTop = TOP;
        int barBottom = this.height - BOTTOM_RESERVE;
        int barHeight = barBottom - barTop;
        graphics.fill(barX, barTop, barX + 2, barBottom, SCROLL_BAR_COLOR);

        double ratio = scroll / maxScroll;
        int thumbHeight = Math.max(16, (int) ((double) barHeight * barHeight / contentHeight()));
        int thumbTop = barTop + (int) ((barHeight - thumbHeight) * ratio);
        graphics.fill(barX, thumbTop, barX + 2, thumbTop + thumbHeight, SCROLL_THUMB_COLOR);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double delta) {
        maxScroll = Math.max(0, contentHeight() - visibleHeight());
        double prev = scroll;
        scroll = Mth.clamp(scroll - delta * ROW_HEIGHT * 2.0D, 0, maxScroll);
        CarrotLegacy.LOGGER.info("[carrotlegacy] panel scroll: delta={} prev={} -> {} max={}", delta, prev, scroll, maxScroll);
        return true;
    }

    /** 不暂停游戏，纯展示 */
    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private record Entry(String name, String value) {}
}
