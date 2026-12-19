// MidnightConfig by Martin "Motschen" Prokoph
//  Single class config library - feel free to copy!
//  Based on <a href="https://github.com/Minenash/TinyConfig">...</a>
//  Credits to Minenash 

//
// MIT License
//
// Copyright (c) 2020 MidnightDust
//
// Permission is hereby granted, free of charge, to any person obtaining a copy
// of this software and associated documentation files (the "Software"), to deal
// in the Software without restriction, including without limitation the rights
// to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
// copies of the Software, and to permit persons to whom the Software is
// furnished to do so, subject to the following conditions:
//
// The above copyright notice and this permission notice shall be included in all
// copies or substantial portions of the Software.
//
// THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
// IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
// FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
// AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
// LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
// OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
// SOFTWARE.
// 
package net.untitledduckmod.platform.fabric;

//? fabric {

import net.untitledduckmod.common.helper.Ids;


//? if >= 26.1.2 {


import com.google.common.collect.Lists;
import com.google.gson.*;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.*;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.components.tabs.*;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.ConfirmLinkScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
//? if >= 26.4.1 {
/*import net.minecraft.client.gui.GuiPipeline;
*///?} else {
import net.minecraft.client.renderer.RenderPipelines;
//?}
import net.minecraft.core.registries.BuiltInRegistries;
//? if >= 26.2 {
import net.minecraft.locale.Language;
//?} else {
/*import net.minecraft.client.resources.language.I18n;
*///?}
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.Identifier;
import net.minecraft.util.StringRepresentable;
import net.minecraft.util.Util;
import net.untitledduckmod.DuckMod;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.IOException;
import java.net.URI;
import java.lang.annotation.*;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Pattern;

// MidnightConfig by Martin "Motschen" Prokoph
//  Single class config library - feel free to copy!
//  Based on <a href="https://github.com/Minenash/TinyConfig">...</a>
//  Credits to Minenash 

@SuppressWarnings("unchecked")
public abstract class TinyConfig {
    private static final Pattern INTEGER_ONLY = Pattern.compile("(-?[0-9]*)");
    private static final Pattern DECIMAL_ONLY = Pattern.compile("-?([\\d]+\\.?[\\d]*|[\\d]*\\.?[\\d]+|\\.)");
    private static final Pattern HEXADECIMAL_ONLY = Pattern.compile("(-?[#0-9a-fA-F]*)");

    private static final LinkedHashMap<String, EntryInfo> entries = new LinkedHashMap<>();
    private static boolean reloadScreen = false;

    public static class EntryInfo {
        public Entry entry;
        public Comment comment;
        public Condition[] conditions;
        public final Field field;
        public final Class<?> dataType;
        public final String modid, fieldName;
        int listIndex;
        Object defaultValue, value, function;
        String tempValue;   // The value visible in the config screen
        boolean inLimits = true;
        Component name, error;
        AbstractWidget actionButton; // color picker button / explorer button
        Tab tab;
        boolean conditionsMet = true;

        public EntryInfo(Field field, String modid) {
            this.field = field; this.modid = modid;
            if (field != null) {
                this.fieldName = field.getName();
                this.dataType = getUnderlyingType(field);
                this.entry = field.getAnnotation(Entry.class);
                this.comment = field.getAnnotation(Comment.class);
                this.conditions = field.getAnnotationsByType(Condition.class);
            } else { this.fieldName = ""; this.dataType = null; }
            if (entry != null && !entry.name().isEmpty()) this.name = Component.translatable(entry.name());
            else if (comment != null && !comment.name().isEmpty()) this.name = Component.translatable(comment.name());
        }
        public void setValue(Object value) {
            if (this.field.getType() != List.class) { this.value = value;
                this.tempValue = value.toString();
            } else { writeList(this.listIndex, value);
                this.tempValue = toTemporaryValue(); }
        }
        public String toTemporaryValue() {
            if (this.field.getType() != List.class) return this.value.toString();
            else try { return ((List<?>) this.value).get(this.listIndex).toString(); } catch (Exception ignored) {return "";}
        }
        public void updateFieldValue() {
            try {
                if (this.field.get(null) != value) entries.values().forEach(EntryInfo::updateConditions);
                this.field.set(null, this.value);
            } catch (IllegalAccessException ignored) {}
        }
        @SuppressWarnings("ConstantValue") //pertains to requiredModLoaded
        public void updateConditions() {
            boolean prevConditionState = this.conditionsMet;
            if (this.conditions.length > 0) this.conditionsMet = true;    // reset conditions
            for (Condition condition : this.conditions) {
                if (!condition.requiredModId().isEmpty() && !FabricLoader.getInstance().isModLoaded(condition.requiredModId()))
                    this.conditionsMet = false;
                String requiredOption = condition.requiredOption().contains(":") ? condition.requiredOption() : (this.modid + ":" + condition.requiredOption());
                if (entries.get(requiredOption) instanceof EntryInfo info)
                    this.conditionsMet &= List.of(condition.requiredValue()).contains(info.tempValue);
                if (!this.conditionsMet) break;
            }
            if (prevConditionState != this.conditionsMet) reloadScreen = true;
        }
        public <T> void writeList(int index, T value) {
            var list = (List<T>) this.value;
            if (index >= list.size()) list.add(value);
            else list.set(index, value);
        }
        public Tooltip getTooltip(boolean isButton) {
            String key = this.modid + ".config."+this.fieldName+(!isButton ? ".label" : "" )+".tooltip";
            return Tooltip.create(isButton && this.error != null ? this.error : hasTranslation(key) ? Component.translatable(key) : Component.empty());
        }
    }

    public static final Map<String, Class<? extends TinyConfig>> configClass = new HashMap<>();
    private static Path path;

    private static final Gson gson = new GsonBuilder()
            .excludeFieldsWithModifiers(Modifier.TRANSIENT).excludeFieldsWithModifiers(Modifier.PRIVATE)
            .addSerializationExclusionStrategy(new NonEntryExclusionStrategy())
            .registerTypeAdapter(Identifier.class, new TypeAdapter<Identifier>() {
                public void write(JsonWriter out, Identifier id) throws IOException { out.value(id.toString()); }
                public Identifier read(JsonReader in) throws IOException { return Identifier.parse(in.nextString()); }
            }).setPrettyPrinting().create();

    public static void loadValuesFromJson(String modid) {
        try { gson.fromJson(Files.newBufferedReader(path), configClass.get(modid)); }
        catch (Exception e) { write(modid); }
        entries.values().forEach(info -> {
            if (info.field != null && info.entry != null) {
                try {
                    info.value = info.field.get(null);
                    info.tempValue = info.toTemporaryValue();
                    info.updateConditions();
                } catch (IllegalAccessException ignored) {}
            }
        });
    }

    public static void init(String modid, Class<? extends TinyConfig> config) {
        path = FabricLoader.getInstance().getConfigDir().resolve(modid + ".json");
        configClass.put(modid, config);

        for (Field field : config.getFields()) {
            EntryInfo info = new EntryInfo(field, modid);
            if ((field.isAnnotationPresent(Entry.class) || field.isAnnotationPresent(Comment.class)) && !field.isAnnotationPresent(Server.class) && !field.isAnnotationPresent(Hidden.class) && FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT)
                initClient(modid, field, info);
            if (field.isAnnotationPresent(Entry.class))
                try { info.defaultValue = field.get(null);
                } catch (IllegalAccessException ignored) {}
        }
        loadValuesFromJson(modid);
    }
    @Environment(EnvType.CLIENT)
    private static void initClient(String modid, Field field, EntryInfo info) {
        Entry e = info.entry;
        String key = modid + ":" + field.getName();
        if (e != null) {
            if (info.dataType == int.class) textField(info, Integer::parseInt, INTEGER_ONLY, (int) e.min(), (int) e.max(), true);
            else if (info.dataType == float.class) textField(info, Float::parseFloat, DECIMAL_ONLY, (float) e.min(), (float) e.max(), false);
            else if (info.dataType == double.class) textField(info, Double::parseDouble, DECIMAL_ONLY, e.min(), e.max(), false);
            else if (info.dataType == String.class || info.dataType == Identifier.class) textField(info, String::length, null, Math.min(e.min(), 0), Math.max(e.max(), 1), true);
            else if (info.dataType == boolean.class) {
                Function<Object, Component> func = value -> Component.translatable((Boolean) value ? "gui.yes" : "gui.no").withStyle((Boolean) value ? ChatFormatting.GREEN : ChatFormatting.RED);
                info.function = new AbstractMap.SimpleEntry<Button.OnPress, Function<Object, Component>>(button -> {
                    info.setValue(!(Boolean) info.value); button.setMessage(func.apply(info.value));
                }, func);
            } else if (info.dataType.isEnum()) {
                List<?> values = Arrays.asList(field.getType().getEnumConstants());
                Function<Object, Component> func = value -> getEnumTranslatableText(value, modid, info);
                info.function = new AbstractMap.SimpleEntry<Button.OnPress, Function<Object, Component>>(button -> {
                    int index = values.indexOf(info.value) + 1;
                    info.setValue(values.get(index >= values.size() ? 0 : index));
                    button.setMessage(func.apply(info.value));
                }, func);
            }
        }
        entries.put(key, info);
    }
    public static Class<?> getUnderlyingType(Field field) {
        Class<?> rawType = field.getType();
        if (field.getType() == List.class)
            rawType = (Class<?>) ((ParameterizedType) field.getGenericType()).getActualTypeArguments()[0];
        try { return (Class<?>) rawType.getField("TYPE").get(null); // Tries to get primitive types from non-primitives (e.g. Boolean -> boolean)
        } catch (NoSuchFieldException | IllegalAccessException ignored) { return rawType; }
    }

    private static Component getEnumTranslatableText(Object value, String modid, EntryInfo info) {
        if (value instanceof StringRepresentable option) return Component.translatable(option.getSerializedName());

        String translationKey = "%s.config.enum.%s.%s".formatted(modid, info.dataType.getSimpleName(), info.toTemporaryValue());
        return hasTranslation(translationKey) ? Component.translatable(translationKey) : Component.literal(info.toTemporaryValue());
    }

    private static boolean hasTranslation(String key) {
        //? if >= 26.2 {
        return Language.getInstance().has(key);
        //?} else {
        /*return I18n.exists(key);
        *///?}
    }

    private static void textField(EntryInfo info, Function<String,Number> f, Pattern pattern, double min, double max, boolean cast) {
        boolean isNumber = pattern != null;
        info.function = (BiFunction<EditBox, Button, Predicate<String>>) (t, b) -> s -> {
            s = s.trim();
            if (!(s.isEmpty() || !isNumber || pattern.matcher(s).matches()) ||
                    (info.dataType == Identifier.class && Identifier.read(s).isError())) return false;

            Number value = 0; boolean inLimits = false; info.error = null;
            if (!(isNumber && s.isEmpty()) && !s.equals("-") && !s.equals(".")) {
                try { value = f.apply(s); } catch(NumberFormatException e){ return false; }
                inLimits = value.doubleValue() >= min && value.doubleValue() <= max;
                info.error = inLimits? null : Component.literal(value.doubleValue() < min ?
                        "§cMinimum " + (isNumber? "value" : "length") + (cast? " is " + (int)min : " is " + min) :
                        "§cMaximum " + (isNumber? "value" : "length") + (cast? " is " + (int)max : " is " + max)).withStyle(ChatFormatting.RED);
                t.setTooltip(info.getTooltip(true));
            }

            info.tempValue = s;
            t.setTextColor(inLimits? 0xFFFFFFFF : 0xFFFF7777);
            info.inLimits = inLimits;
            b.active = entries.values().stream().allMatch(e -> e.inLimits);

            if (inLimits) {
                if (info.dataType == Identifier.class) info.setValue(Identifier.tryParse(s));
                else info.setValue(isNumber ? value : s);
            }

            if (info.entry.isColor()) {
                if (!s.contains("#")) s = '#' + s;
                if (!HEXADECIMAL_ONLY.matcher(s).matches()) return false;
                try { info.actionButton.setMessage(Component.literal("⬛").setStyle(Style.EMPTY.withColor(Color.decode(info.tempValue).getRGB())));
                } catch (Exception ignored) {}
            }
            return true;
        };
    }

    public static TinyConfig getClass(String modid) {
        try { return configClass.get(modid).getDeclaredConstructor().newInstance(); } catch (Exception e) {throw new RuntimeException(e);}
    }
    public static void write(String modid) { getClass(modid).writeChanges(modid); }

    public void writeChanges(String modid) {
        try { if (!Files.exists(path = FabricLoader.getInstance().getConfigDir().resolve(modid + ".json"))) Files.createFile(path);
            Files.write(path, gson.toJson(getClass(modid)).getBytes());
        } catch (Exception e) { e.fillInStackTrace(); }
    }

    public void onTabInit(String tabName, MidnightConfigListWidget list, MidnightConfigScreen screen) {}

    @Environment(EnvType.CLIENT)
    public static Screen getScreen(Screen parent, String modid) {
        return new MidnightConfigScreen(parent, modid);
    }
    @Environment(EnvType.CLIENT)
    public static class MidnightConfigScreen extends Screen {
        protected MidnightConfigScreen(Screen parent, String modid) {
            super(Component.translatable(modid + ".config." + "title"));
            this.parent = parent; this.modid = modid;
            this.translationPrefix = modid + ".config.";
            this.instance = TinyConfig.getClass(modid);
            loadValuesFromJson(modid);
            entries.values().forEach(info -> {
                if (info.modid.equals(modid)) {
                    String tabId = info.entry != null ? info.entry.category() : info.comment.category();
                    String name = translationPrefix + "category." + tabId;
                    if (!hasTranslation(name) && tabId.equals("default"))
                        name = translationPrefix + "title";
                    if (!tabs.containsKey(name)) {
                        //? if >= 26.4.1 {
                        /*Tab tab = new GridLayoutTab();
                        info.tab = tab; tabs.put(name, tab);
                        *///?} else {
                        Tab tab = new GridLayoutTab(Component.translatable(name));
                        info.tab = tab; tabs.put(name, tab);
                        //?}
                    } else info.tab = tabs.get(name);
                }
            });
            //? if >= 26.4.1 {
            /*var tabNavBuilder = MenuTabBar.builder(tabManager, this.width);
            tabs.forEach((tabName, tab) -> tabNavBuilder.addTab(Component.translatable(tabName), tab));
            tabNavigation = tabNavBuilder.build();
            tabNavigation.selectTab(0, false);
            *///?} elif >= 26.2 {
            tabNavigation = MenuTabBar.builder(tabManager, this.width).addTabs(tabs.values().toArray(new Tab[0])).build();
            tabNavigation.selectTab(0, false);
            //?} else {
            /*tabNavigation = TabNavigationBar.builder(tabManager, this.width).addTabs(tabs.values().toArray(new Tab[0])).build();
            tabNavigation.selectTab(0, false);
            tabNavigation.arrangeElements();
            *///?}
            prevTab = tabManager.getCurrentTab();
        }
        public TinyConfig instance;
        public final String translationPrefix, modid;
        public final Screen parent;
        public MidnightConfigListWidget list;
        public TabManager tabManager = new TabManager(a -> {}, a -> {});
        public Map<String, Tab> tabs = new HashMap<>();
        public Tab prevTab;
        public TabNavigationBar tabNavigation;
        public Button done;
        public double scrollProgress = 0d;

        // Real Time config update //
        @Override
        public void tick() {
            super.tick();
            if (prevTab != null && prevTab != tabManager.getCurrentTab()) {
                prevTab = tabManager.getCurrentTab();
                updateList(); list.setScrollAmount(0);
            }
            scrollProgress = list.scrollAmount();
            for (EntryInfo info : entries.values()) info.updateFieldValue();
            updateButtons();
            if (reloadScreen) { updateList(); reloadScreen = false; }
        }
        public void updateButtons() {
            if (this.list != null) {
                for (ButtonEntry entry : this.list.children()) {
                    if (entry.buttons != null && entry.buttons.size() > 1 && entry.info.field != null) {
                        if (entry.buttons.get(0) instanceof AbstractWidget widget)
                            if (widget.isFocused() || widget.isHovered()) widget.setTooltip(entry.info.getTooltip(true));
                        if (entry.buttons.get(1) instanceof Button button)
                            button.active = !Objects.equals(String.valueOf(entry.info.value), String.valueOf(entry.info.defaultValue)) && entry.info.conditionsMet;
                    }}}}
        @Override
        public boolean keyPressed(KeyEvent input) {
            if (this.tabNavigation.keyPressed(input)) return true;
            return super.keyPressed(input);
        }
        @Override
        public void onClose() {
            loadValuesFromJson(modid); cleanup();
            //? if >= 26.2 {
            Objects.requireNonNull(minecraft).setScreenAndShow(parent);
            //?} else {
            /*Objects.requireNonNull(minecraft).setScreen(parent);
            *///?}
        }
        private void cleanup() {
            entries.values().forEach(info -> {
                info.error = null; info.value = null; info.tempValue = null; info.actionButton = null; info.listIndex = 0; info.tab = null; info.inLimits = true;
            });
        }
        @Override
        public void init() {
            super.init();
            //? if >= 26.2 {
            tabNavigation.arrangeElements(this.width);
            //?} else {
            /*tabNavigation.updateWidth(this.width);
            tabNavigation.arrangeElements();
            *///?}
            if (tabs.size() > 1)
                this.addRenderableWidget(tabNavigation);

            this.addRenderableWidget(Button.builder(CommonComponents.GUI_CANCEL, button -> this.onClose()).bounds(this.width / 2 - 154, this.height - 26, 150, 20).build());
            done = this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, (button) -> {
                for (EntryInfo info : TinyConfig.entries.values())
                    if (info.modid.equals(modid))
                        info.updateFieldValue();
                TinyConfig.write(modid);
                onClose();
            }).bounds(this.width / 2 + 4, this.height - 26, 150, 20).build());

            this.list = new MidnightConfigListWidget(this.minecraft, this.width, this.height - 57, 24, 25);
            this.addWidget(this.list);
            updateList();
            if (tabs.size() > 1)
                list.renderHeaderSeparator = false;
        }
        public void updateList() {
            this.list.clear(); fillList();
        }
        public void fillList() {
            //? if >= 26.4.1 {
            /*String tabTitle = tabs.entrySet().stream().filter(e -> e.getValue() == prevTab).map(java.util.Map.Entry::getKey).findFirst().orElse("");
            instance.onTabInit(tabTitle.replace("%s.config.category.".formatted(modid), ""), list, this);
            *///?} else {
            instance.onTabInit(prevTab.getTabTitle().getContents() instanceof TranslatableContents translatable ? translatable.getKey().replace("%s.config.category.".formatted(modid), "") : prevTab.getTabTitle().toString(), list, this);
            //?}
            for (EntryInfo info : entries.values()) {
                info.updateConditions();
                if (!info.conditionsMet) {
                    boolean visibleButLocked = false;
                    for (Condition condition : info.conditions) {
                        visibleButLocked |= condition.visibleButLocked();
                    }
                    if (!visibleButLocked) continue;
                }
                if (info.modid.equals(modid) && (info.tab == null || info.tab == tabManager.getCurrentTab())) {
                    Component name = Objects.requireNonNullElseGet(info.name, () -> Component.translatable(translationPrefix + info.fieldName));
                    SpriteIconButton resetButton = SpriteIconButton.builder(Component.translatable("controls.reset"), (button -> {
                        info.value = info.defaultValue; info.listIndex = 0;
                        info.tempValue = info.toTemporaryValue();
                        updateList();
                    }), true).sprite(Ids.mod("icon/reset"), 12, 12).size(20, 20).build();
                    resetButton.setPosition(width - 205 + 150 + 25, 0);

                    if (info.function != null) {
                        AbstractWidget widget;
                        Entry e = info.entry;
                        if (info.function instanceof Map.Entry) { // Enums & booleans
                            var values = (Map.Entry<Button.OnPress, Function<Object, Component>>) info.function;
                            if (info.dataType.isEnum()) {
                                values.setValue(value -> getEnumTranslatableText(value, modid, info));
                            }
                            widget = Button.builder(values.getValue().apply(info.value), values.getKey()).bounds(width - 185, 0, 150, 20).tooltip(info.getTooltip(true)).build();
                        } else if (e.isSlider())
                            widget = new MidnightSliderWidget(width - 185, 0, 150, 20, Component.nullToEmpty(info.tempValue), (Double.parseDouble(info.tempValue) - e.min()) / (e.max() - e.min()), info);
                        else widget = new EditBox(font, width - 185, 0, 150, 20, Component.empty());
                        if (widget instanceof EditBox textField) {
                            textField.setMaxLength(e.width()); textField.setValue(info.tempValue);
                            Predicate<String> processor = ((BiFunction<EditBox, Button, Predicate<String>>) info.function).apply(textField, done);
                            textField.setResponder(s -> {if (!processor.test(s)) textField.setValue(info.tempValue);});
                        }
                        widget.setTooltip(info.getTooltip(true));

                        Button cycleButton = null;
                        if (info.field.getType() == List.class) {
                            cycleButton = Button.builder(Component.literal(String.valueOf(info.listIndex)).withStyle(ChatFormatting.GOLD), (button -> {
                                var values = (List<?>) info.value;
                                values.remove("");
                                info.listIndex = info.listIndex + 1;
                                if (info.listIndex > values.size()) info.listIndex = 0;
                                info.tempValue = info.toTemporaryValue();
                                if (info.listIndex == values.size()) info.tempValue = "";
                                updateList();
                            })).bounds(width - 185, 0, 20, 20).build();
                        }
                        if (e.isColor()) {
                            Button colorButton = Button.builder(Component.literal("⬛"),
                                    button -> new Thread(() -> {
                                        Color newColor = JColorChooser.showDialog(null, Component.translatable("untitledduckmod.config.colorChooser.title").getString(), Color.decode(!Objects.equals(info.tempValue, "") ? info.tempValue : "#FFFFFF"));
                                        if (newColor != null) {
                                            info.setValue("#" + Integer.toHexString(newColor.getRGB()).substring(2));
                                            updateList();
                                        }
                                    }).start()
                            ).bounds(width - 185, 0, 20, 20).build();
                            try { colorButton.setMessage(Component.literal("⬛").setStyle(Style.EMPTY.withColor(Color.decode(info.tempValue).getRGB())));
                            } catch (Exception ignored) {}
                            info.actionButton = colorButton;
                        } else if (e.selectionMode() > -1) {
                            Button explorerButton = SpriteIconButton.builder(Component.empty(),
                                    button -> new Thread(() -> {
                                        JFileChooser fileChooser = new JFileChooser(info.tempValue);
                                        fileChooser.setFileSelectionMode(e.selectionMode()); fileChooser.setDialogType(e.fileChooserType());
                                        fileChooser.setDialogTitle(Component.translatable(translationPrefix + info.fieldName + ".fileChooser").getString());
                                        if ((e.selectionMode() == JFileChooser.FILES_ONLY || e.selectionMode() == JFileChooser.FILES_AND_DIRECTORIES) && Arrays.stream(e.fileExtensions()).noneMatch("*"::equals))
                                            fileChooser.setFileFilter(new FileNameExtensionFilter(
                                                    Component.translatable(translationPrefix + info.fieldName + ".fileFilter").getString(), e.fileExtensions()));
                                        if (fileChooser.showDialog(null, null) == JFileChooser.APPROVE_OPTION) {
                                            info.setValue(fileChooser.getSelectedFile().getAbsolutePath());
                                            updateList();
                                        }
                                    }).start(), true
                            ).sprite(Ids.mod( "icon/explorer"), 12, 12).size(20, 20).build();
                            explorerButton.setPosition(width - 185, 0);
                            info.actionButton = explorerButton;
                        }
                        List<AbstractWidget> widgets = Lists.newArrayList(widget, resetButton);
                        if (info.actionButton != null) {
                            if (Util.getPlatform() == Util.OS.OSX) info.actionButton.active = false;
                            widget.setWidth(widget.getWidth() - 22); widget.setX(widget.getX() + 22);
                            widgets.add(info.actionButton);
                        } if (cycleButton != null) {
                            if (info.actionButton != null) info.actionButton.setX(info.actionButton.getX() + 22);
                            widget.setWidth(widget.getWidth() - 22); widget.setX(widget.getX() + 22);
                            widgets.add(cycleButton);
                        }
                        if (!info.conditionsMet) widgets.forEach(w -> w.active = false);
                        this.list.addButton(widgets, name, info);
                    } else this.list.addButton(List.of(), name, info);
                } list.setScrollAmount(scrollProgress);
                updateButtons();
            }
        }
        @Override
        //? if >= 26.4.1 {
        /*public void extractRenderState(GuiGraphicsExtractor context) {
            super.extractRenderState(context);
            this.list.extractRenderState(context);
            if (tabs.size() < 2) context.centeredText(font, title, width / 2, 10, 0xFFFFFFFF);
        }
        *///?} else {
        public void extractRenderState(GuiGraphicsExtractor context, int mouseX, int mouseY, float delta) {
            super.extractRenderState(context, mouseX, mouseY, delta);
            this.list.extractRenderState(context, mouseX, mouseY, delta);
            if (tabs.size() < 2) context.centeredText(font, title, width / 2, 10, 0xFFFFFFFF);
        }
        //?}
    }
    @Environment(EnvType.CLIENT)
    public static class MidnightConfigListWidget extends ContainerObjectSelectionList<ButtonEntry> {
        public boolean renderHeaderSeparator = true;
        public  MidnightConfigListWidget(Minecraft client, int width, int height, int y, int itemHeight) { super(client, width, height, y, itemHeight); }
        @Override public int scrollBarX() { return this.width -7; }

        @Override
        protected void extractListSeparators(GuiGraphicsExtractor context) {
            if (renderHeaderSeparator) super.extractListSeparators(context);
            //? if >= 26.4.1 {
            /*else context.blit(GuiPipeline.TEXTURED, this.minecraft.level == null ? Screen.FOOTER_SEPARATOR : Identifier.withDefaultNamespace("textures/gui/inworld_footer_separator.png"), this.getX(), this.getBottom(), 0, 0, this.getWidth(), 2, 32, 2);
            *///?} else {
            else context.blit(RenderPipelines.GUI_TEXTURED, this.minecraft.level == null ? Screen.FOOTER_SEPARATOR : Screen.INWORLD_FOOTER_SEPARATOR, this.getX(), this.getBottom(), 0, 0, this.getWidth(), 2, 32, 2);
            //?}
        }
        public void addButton(List<AbstractWidget> buttons, Component text, EntryInfo info) { this.addEntry(new ButtonEntry(buttons, text, info)); }
        public void clear() { this.clearEntries(); }
        @Override public int getRowWidth() { return 10000; }
    }
    public static class ButtonEntry extends ContainerObjectSelectionList.Entry<ButtonEntry> {
        private static final Font textRenderer = Minecraft.getInstance().font;
        public final Component text;
        public final List<AbstractWidget> buttons;
        public final EntryInfo info;
        public boolean centered = false;
        public MultiLineTextWidget title;

        public ButtonEntry(List<AbstractWidget> buttons, Component text, EntryInfo info) {
            this.buttons = buttons; this.text = text; this.info = info;
            if (info != null && info.comment != null) this.centered = info.comment.centered();
            int scaledWidth = Minecraft.getInstance().getWindow().getGuiScaledWidth();

            if (text != null && (!text.getString().contains("spacer") || !buttons.isEmpty())) {
                title = new MultiLineTextWidget(12, 0, text.copy(), textRenderer).setCentered(centered);
                if (info != null)
                    title.setTooltip(info.getTooltip(false));
                title.setMaxWidth(!buttons.isEmpty() ? buttons.get(buttons.size() > 2 ? buttons.size() - 1 : 0).getX() - 16 : scaledWidth - 24);
                if (centered) title.setX(scaledWidth / 2 - (title.getWidth() / 2));
            }
        }

        //? if >= 26.4.1 {
        /*public void extractContent(GuiGraphicsExtractor context, boolean hovered) {
            buttons.forEach(b -> {
                b.setY(this.getY());
                b.extractRenderState(context);
            });
            if (title != null) {
                title.setY(this.getY() + 5);
                title.extractRenderState(context);
        *///?} else {
        public void extractContent(GuiGraphicsExtractor context, int mouseX, int mouseY, boolean hovered, float tickDelta) {
            buttons.forEach(b -> {
                b.setY(this.getY());
                b.extractRenderState(context, mouseX, mouseY, tickDelta);
            });
            if (title != null) {
                title.setY(this.getY() + 5);
                title.extractRenderState(context, mouseX, mouseY, tickDelta);
        //?}

                if (info.entry != null && !this.buttons.isEmpty() && this.buttons.getFirst() instanceof AbstractWidget widget) {
                    int idMode = this.info.entry.idMode();
                    if (idMode != -1) context.item(idMode == 0 ?
                                    BuiltInRegistries.ITEM.getValue(Identifier.tryParse(this.info.tempValue)).getDefaultInstance()
                                    : BuiltInRegistries.BLOCK.getValue(Identifier.tryParse(this.info.tempValue)).asItem().getDefaultInstance(),
                            widget.getX() + widget.getWidth() - 18, this.getY() + 2);
                }
            }
        }


        @Override
        public boolean mouseClicked(MouseButtonEvent click, boolean doubled) {
            if (this.info != null && this.info.comment != null && !this.info.comment.url().isBlank())
                //? if >= 26.3 {
                ConfirmLinkScreen.confirmLinkNow(Minecraft.getInstance().gui.screen(), URI.create(this.info.comment.url()), true);
                //?} elif >= 26.2 {
                /*ConfirmLinkScreen.confirmLinkNow(Minecraft.getInstance().gui.screen(), this.info.comment.url(), true);
                *///?} else {
                /*ConfirmLinkScreen.confirmLinkNow(Minecraft.getInstance().screen, this.info.comment.url(), true);
                *///?}
            return super.mouseClicked(click, doubled);
        }

        public List<? extends GuiEventListener> children() {
            return Lists.newArrayList(buttons);
        }

        public List<? extends NarratableEntry> narratables() {
            return Lists.newArrayList(buttons);
        }
    }
    public static class MidnightSliderWidget extends AbstractSliderButton {
        private final EntryInfo info; private final Entry e;
        public MidnightSliderWidget(int x, int y, int width, int height, Component text, double value, EntryInfo info) {
            super(x, y, width, height, text, value);
            this.e = info.entry;
            this.info = info;
        }

        @Override
        public void updateMessage() { this.setMessage(Component.nullToEmpty(info.tempValue)); }

        @Override
        public void applyValue() {
            if (info.dataType == int.class) info.setValue(((Number) (e.min() + value * (e.max() - e.min()))).intValue());
            else if (info.dataType == double.class) info.setValue(Math.round((e.min() + value * (e.max() - e.min())) * (double) e.precision()) / (double) e.precision());
            else if (info.dataType == float.class) info.setValue(Math.round((e.min() + value * (e.max() - e.min())) * (float) e.precision()) / (float) e.precision());
        }
    }
    public static class NonEntryExclusionStrategy implements ExclusionStrategy {
        public boolean shouldSkipClass(Class<?> clazz) { return false; }
        public boolean shouldSkipField(FieldAttributes fieldAttributes) { return fieldAttributes.getAnnotation(Entry.class) == null; }
    }

    // 
// Entry Annotation<br>
// - <b>width</b>: The maximum character length of the {@link String}, {@link Identifier} or String/Identifier {@link List<>} field<br>
// - <b>min</b>: The minimum value of the <code>int</code>, <code>float</code> or <code>double</code> field<br>
// - <b>max</b>: The maximum value of the <code>int</code>, <code>float</code> or <code>double</code> field<br>
// - <b>name</b>: Will be used instead of the default translation key, if not empty<br>
// - <b>selectionMode</b>: The selection mode of the file picker button for {@link String} fields,
//   -1 for none, {@link JFileChooser#FILES_ONLY} for files, {@link JFileChooser#DIRECTORIES_ONLY} for directories,
//   {@link JFileChooser#FILES_AND_DIRECTORIES} for both (default: -1). Remember to set the translation key
//   <code>[modid].config.[fieldName].fileChooser.title</code> for the file picker dialog title<br>
// - <b>fileChooserType</b>: The type of the file picker button for {@link String} fields,
// can be {@link JFileChooser#OPEN_DIALOG} or {@link JFileChooser#SAVE_DIALOG} (default: {@link JFileChooser#OPEN_DIALOG}).
// Remember to set the translation key <code>[modid].config.[fieldName].fileFilter.description</code> for the file filter description
// if <code>"*"</code> is not used as file extension<br>
// - <b>fileExtensions</b>: The file extensions for the file picker button for {@link String} fields (default: <code>{"*"}</code>),
//  only works if selectionMode is {@link JFileChooser#FILES_ONLY} or {@link JFileChooser#FILES_AND_DIRECTORIES}<br>
// - <b>isColor</b>: If the field is a hexadecimal color code (default: false)<br>
// - <b>isSlider</b>: If the field is a slider (default: false)<br>
// - <b>precision</b>: The precision of the <code>float</code> or <code>double</code> field (default: 100)<br>
// - <b>category</b>: The category of the field in the config screen (default: "default")<br>
// 
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.FIELD)
    public @interface Entry {
        int width() default 400;
        double min() default Double.MIN_NORMAL;
        double max() default Double.MAX_VALUE;
        String name() default "";
        int selectionMode() default -1;        // -1 for none, 0 for file, 1 for directory, 2 for both
        int fileChooserType() default JFileChooser.OPEN_DIALOG;
        String[] fileExtensions() default {"*"};
        int idMode() default -1;               // -1 for none, 0 for item, 1 for block
        boolean isColor() default false;
        boolean isSlider() default false;
        int precision() default 100;
        String category() default "default";
        @Deprecated String requiredMod() default "";
    }

    @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.FIELD) public @interface Client {}

    // 
// Hides the entry in config screens, but still makes it accessible through the command {@code /config MOD_ID ENTRY} and directly editing the config file.
//
    @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.FIELD) public @interface Server {}

    // 
// Hides the entry entirely.
// Accessible only through directly editing the config file.
// Perfect for saving persistent internal data.
//
    @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.FIELD) public @interface Hidden {}

    // 
// Comment Annotation<br>
// - <b>{@link Comment#centered()}</b>: If the comment should be centered<br>
// - <b>{@link Comment#category()}</b>: The category of the comment in the config screen<br>
// - <b>{@link Comment#name()}</b>: Will be used instead of the default translation key, if not empty<br>
// - <b>{@link Comment#url()}</b>: The url of the comment should link to in the config screen (none if left empty)<br>
// 
    @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.FIELD) public @interface Comment {
        boolean centered() default false;
        String category() default "default";
        String name() default "";
        String url() default "";
        @Deprecated String requiredMod() default "";
    }
    // 
// Condition Annotation<br>
// - <b>{@link Condition#requiredModId()}</b>: The id of a mod that is required to be loaded.<br>
// - <b>{@link Condition#requiredOption()}</b>: The {@link Field} which will be used to check the condition. Can also access options of other MidnightLib mods ("modid:optionName").<br>
// - <b>{@link Condition#requiredValue()}</b>: The value that {@link Condition#requiredOption()} should be set to for the condition to be met.<br>
// - <b>{@link Condition#visibleButLocked()}</b>: The behaviour to take when {@link Condition#requiredModId} is not loaded
//   or {@link Condition#requiredOption()} returns a value that is not {@link Condition#requiredValue()}.<br>
//   <code>true</code> – Option is visible, but not editable<br>
//   <code>false</code> – Option is completely hidden
//
    @Retention(RetentionPolicy.RUNTIME)
    @Repeatable(Conditions.class)
    @Target(ElementType.FIELD)
    public @interface Condition {
        String requiredModId() default "";
        String requiredOption() default "";
        String[] requiredValue() default {"true"};
        boolean visibleButLocked() default false;
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.FIELD)
    public @interface Conditions {
        Condition[] value();
    }
}


//?} elif >= 1.21.11 {

/*import com.google.common.collect.Lists;
import com.google.gson.*;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.*;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.components.tabs.GridLayoutTab;
import net.minecraft.client.gui.components.tabs.Tab;
import net.minecraft.client.gui.components.tabs.TabManager;
import net.minecraft.client.gui.components.tabs.TabNavigationBar;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.ConfirmLinkScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.Identifier;
import net.minecraft.util.StringRepresentable;
import net.minecraft.util.Util;
import net.untitledduckmod.DuckMod;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.IOException;
import java.lang.annotation.*;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Pattern;

// MidnightConfig by Martin "Motschen" Prokoph
//  Single class config library - feel free to copy!
//  Based on <a href="https://github.com/Minenash/TinyConfig">...</a>
//  Credits to Minenash 

@SuppressWarnings("unchecked")
public abstract class TinyConfig {
    private static final Pattern INTEGER_ONLY = Pattern.compile("(-?[0-9]*)");
    private static final Pattern DECIMAL_ONLY = Pattern.compile("-?([\\d]+\\.?[\\d]*|[\\d]*\\.?[\\d]+|\\.)");
    private static final Pattern HEXADECIMAL_ONLY = Pattern.compile("(-?[#0-9a-fA-F]*)");

    private static final LinkedHashMap<String, EntryInfo> entries = new LinkedHashMap<>();
    private static boolean reloadScreen = false;

    public static class EntryInfo {
        public Entry entry;
        public Comment comment;
        public Condition[] conditions;
        public final Field field;
        public final Class<?> dataType;
        public final String modid, fieldName;
        int listIndex;
        Object defaultValue, value, function;
        String tempValue;   // The value visible in the config screen
        boolean inLimits = true;
        Component name, error;
        AbstractWidget actionButton; // color picker button / explorer button
        Tab tab;
        boolean conditionsMet = true;

        public EntryInfo(Field field, String modid) {
            this.field = field; this.modid = modid;
            if (field != null) {
                this.fieldName = field.getName();
                this.dataType = getUnderlyingType(field);
                this.entry = field.getAnnotation(Entry.class);
                this.comment = field.getAnnotation(Comment.class);
                this.conditions = field.getAnnotationsByType(Condition.class);
            } else { this.fieldName = ""; this.dataType = null; }
            if (entry != null && !entry.name().isEmpty()) this.name = Component.translatable(entry.name());
            else if (comment != null && !comment.name().isEmpty()) this.name = Component.translatable(comment.name());
        }
        public void setValue(Object value) {
            if (this.field.getType() != List.class) { this.value = value;
                this.tempValue = value.toString();
            } else { writeList(this.listIndex, value);
                this.tempValue = toTemporaryValue(); }
        }
        public String toTemporaryValue() {
            if (this.field.getType() != List.class) return this.value.toString();
            else try { return ((List<?>) this.value).get(this.listIndex).toString(); } catch (Exception ignored) {return "";}
        }
        public void updateFieldValue() {
            try {
                if (this.field.get(null) != value) entries.values().forEach(EntryInfo::updateConditions);
                this.field.set(null, this.value);
            } catch (IllegalAccessException ignored) {}
        }
        @SuppressWarnings("ConstantValue") //pertains to requiredModLoaded
        public void updateConditions() {
            boolean prevConditionState = this.conditionsMet;
            if (this.conditions.length > 0) this.conditionsMet = true;    // reset conditions
            for (Condition condition : this.conditions) {
                if (!condition.requiredModId().isEmpty() && !FabricLoader.getInstance().isModLoaded(condition.requiredModId()))
                    this.conditionsMet = false;
                String requiredOption = condition.requiredOption().contains(":") ? condition.requiredOption() : (this.modid + ":" + condition.requiredOption());
                if (entries.get(requiredOption) instanceof EntryInfo info)
                    this.conditionsMet &= List.of(condition.requiredValue()).contains(info.tempValue);
                if (!this.conditionsMet) break;
            }
            if (prevConditionState != this.conditionsMet) reloadScreen = true;
        }
        public <T> void writeList(int index, T value) {
            var list = (List<T>) this.value;
            if (index >= list.size()) list.add(value);
            else list.set(index, value);
        }
        public Tooltip getTooltip(boolean isButton) {
            String key = this.modid + ".config."+this.fieldName+(!isButton ? ".label" : "" )+".tooltip";
            return Tooltip.create(isButton && this.error != null ? this.error : I18n.exists(key) ? Component.translatable(key) : Component.empty());
        }
    }

    public static final Map<String, Class<? extends TinyConfig>> configClass = new HashMap<>();
    private static Path path;

    private static final Gson gson = new GsonBuilder()
            .excludeFieldsWithModifiers(Modifier.TRANSIENT).excludeFieldsWithModifiers(Modifier.PRIVATE)
            .addSerializationExclusionStrategy(new NonEntryExclusionStrategy())
            .registerTypeAdapter(Identifier.class, new TypeAdapter<Identifier>() {
                public void write(JsonWriter out, Identifier id) throws IOException { out.value(id.toString()); }
                public Identifier read(JsonReader in) throws IOException { return Identifier.parse(in.nextString()); }
            }).setPrettyPrinting().create();

    public static void loadValuesFromJson(String modid) {
        try { gson.fromJson(Files.newBufferedReader(path), configClass.get(modid)); }
        catch (Exception e) { write(modid); }
        entries.values().forEach(info -> {
            if (info.field != null && info.entry != null) {
                try {
                    info.value = info.field.get(null);
                    info.tempValue = info.toTemporaryValue();
                    info.updateConditions();
                } catch (IllegalAccessException ignored) {}
            }
        });
    }

    public static void init(String modid, Class<? extends TinyConfig> config) {
        path = FabricLoader.getInstance().getConfigDir().resolve(modid + ".json");
        configClass.put(modid, config);

        for (Field field : config.getFields()) {
            EntryInfo info = new EntryInfo(field, modid);
            if ((field.isAnnotationPresent(Entry.class) || field.isAnnotationPresent(Comment.class)) && !field.isAnnotationPresent(Server.class) && !field.isAnnotationPresent(Hidden.class) && FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT)
                initClient(modid, field, info);
            if (field.isAnnotationPresent(Entry.class))
                try { info.defaultValue = field.get(null);
                } catch (IllegalAccessException ignored) {}
        }
        loadValuesFromJson(modid);
    }
    @Environment(EnvType.CLIENT)
    private static void initClient(String modid, Field field, EntryInfo info) {
        Entry e = info.entry;
        String key = modid + ":" + field.getName();
        if (e != null) {
            if (info.dataType == int.class) textField(info, Integer::parseInt, INTEGER_ONLY, (int) e.min(), (int) e.max(), true);
            else if (info.dataType == float.class) textField(info, Float::parseFloat, DECIMAL_ONLY, (float) e.min(), (float) e.max(), false);
            else if (info.dataType == double.class) textField(info, Double::parseDouble, DECIMAL_ONLY, e.min(), e.max(), false);
            else if (info.dataType == String.class || info.dataType == Identifier.class) textField(info, String::length, null, Math.min(e.min(), 0), Math.max(e.max(), 1), true);
            else if (info.dataType == boolean.class) {
                Function<Object, Component> func = value -> Component.translatable((Boolean) value ? "gui.yes" : "gui.no").withStyle((Boolean) value ? ChatFormatting.GREEN : ChatFormatting.RED);
                info.function = new AbstractMap.SimpleEntry<Button.OnPress, Function<Object, Component>>(button -> {
                    info.setValue(!(Boolean) info.value); button.setMessage(func.apply(info.value));
                }, func);
            } else if (info.dataType.isEnum()) {
                List<?> values = Arrays.asList(field.getType().getEnumConstants());
                Function<Object, Component> func = value -> getEnumTranslatableText(value, modid, info);
                info.function = new AbstractMap.SimpleEntry<Button.OnPress, Function<Object, Component>>(button -> {
                    int index = values.indexOf(info.value) + 1;
                    info.setValue(values.get(index >= values.size() ? 0 : index));
                    button.setMessage(func.apply(info.value));
                }, func);
            }
        }
        entries.put(key, info);
    }
    public static Class<?> getUnderlyingType(Field field) {
        Class<?> rawType = field.getType();
        if (field.getType() == List.class)
            rawType = (Class<?>) ((ParameterizedType) field.getGenericType()).getActualTypeArguments()[0];
        try { return (Class<?>) rawType.getField("TYPE").get(null); // Tries to get primitive types from non-primitives (e.g. Boolean -> boolean)
        } catch (NoSuchFieldException | IllegalAccessException ignored) { return rawType; }
    }

    private static Component getEnumTranslatableText(Object value, String modid, EntryInfo info) {
        if (value instanceof StringRepresentable option) return Component.translatable(option.getSerializedName());

        String translationKey = "%s.config.enum.%s.%s".formatted(modid, info.dataType.getSimpleName(), info.toTemporaryValue());
        return I18n.exists(translationKey) ? Component.translatable(translationKey) : Component.literal(info.toTemporaryValue());
    }

    private static void textField(EntryInfo info, Function<String,Number> f, Pattern pattern, double min, double max, boolean cast) {
        boolean isNumber = pattern != null;
        info.function = (BiFunction<EditBox, Button, Predicate<String>>) (t, b) -> s -> {
            s = s.trim();
            if (!(s.isEmpty() || !isNumber || pattern.matcher(s).matches()) ||
                    (info.dataType == Identifier.class && Identifier.read(s).isError())) return false;

            Number value = 0; boolean inLimits = false; info.error = null;
            if (!(isNumber && s.isEmpty()) && !s.equals("-") && !s.equals(".")) {
                try { value = f.apply(s); } catch(NumberFormatException e){ return false; }
                inLimits = value.doubleValue() >= min && value.doubleValue() <= max;
                info.error = inLimits? null : Component.literal(value.doubleValue() < min ?
                        "§cMinimum " + (isNumber? "value" : "length") + (cast? " is " + (int)min : " is " + min) :
                        "§cMaximum " + (isNumber? "value" : "length") + (cast? " is " + (int)max : " is " + max)).withStyle(ChatFormatting.RED);
                t.setTooltip(info.getTooltip(true));
            }

            info.tempValue = s;
            t.setTextColor(inLimits? 0xFFFFFFFF : 0xFFFF7777);
            info.inLimits = inLimits;
            b.active = entries.values().stream().allMatch(e -> e.inLimits);

            if (inLimits) {
                if (info.dataType == Identifier.class) info.setValue(Identifier.tryParse(s));
                else info.setValue(isNumber ? value : s);
            }

            if (info.entry.isColor()) {
                if (!s.contains("#")) s = '#' + s;
                if (!HEXADECIMAL_ONLY.matcher(s).matches()) return false;
                try { info.actionButton.setMessage(Component.literal("⬛").setStyle(Style.EMPTY.withColor(Color.decode(info.tempValue).getRGB())));
                } catch (Exception ignored) {}
            }
            return true;
        };
    }

    public static TinyConfig getClass(String modid) {
        try { return configClass.get(modid).getDeclaredConstructor().newInstance(); } catch (Exception e) {throw new RuntimeException(e);}
    }
    public static void write(String modid) { getClass(modid).writeChanges(modid); }

    public void writeChanges(String modid) {
        try { if (!Files.exists(path = FabricLoader.getInstance().getConfigDir().resolve(modid + ".json"))) Files.createFile(path);
            Files.write(path, gson.toJson(getClass(modid)).getBytes());
        } catch (Exception e) { e.fillInStackTrace(); }
    }

    public void onTabInit(String tabName, MidnightConfigListWidget list, MidnightConfigScreen screen) {}

    @Environment(EnvType.CLIENT)
    public static Screen getScreen(Screen parent, String modid) {
        return new MidnightConfigScreen(parent, modid);
    }
    @Environment(EnvType.CLIENT)
    public static class MidnightConfigScreen extends Screen {
        protected MidnightConfigScreen(Screen parent, String modid) {
            super(Component.translatable(modid + ".config." + "title"));
            this.parent = parent; this.modid = modid;
            this.translationPrefix = modid + ".config.";
            this.instance = TinyConfig.getClass(modid);
            loadValuesFromJson(modid);
            entries.values().forEach(info -> {
                if (info.modid.equals(modid)) {
                    String tabId = info.entry != null ? info.entry.category() : info.comment.category();
                    String name = translationPrefix + "category." + tabId;
                    if (!I18n.exists(name) && tabId.equals("default"))
                        name = translationPrefix + "title";
                    if (!tabs.containsKey(name)) {
                        Tab tab = new GridLayoutTab(Component.translatable(name));
                        info.tab = tab; tabs.put(name, tab);
                    } else info.tab = tabs.get(name);
                }
            });
            tabNavigation = TabNavigationBar.builder(tabManager, this.width).addTabs(tabs.values().toArray(new Tab[0])).build();
            tabNavigation.selectTab(0, false);
            tabNavigation.arrangeElements();
            prevTab = tabManager.getCurrentTab();
        }
        public TinyConfig instance;
        public final String translationPrefix, modid;
        public final Screen parent;
        public MidnightConfigListWidget list;
        public TabManager tabManager = new TabManager(a -> {}, a -> {});
        public Map<String, Tab> tabs = new HashMap<>();
        public Tab prevTab;
        public TabNavigationBar tabNavigation;
        public Button done;
        public double scrollProgress = 0d;

        // Real Time config update //
        @Override
        public void tick() {
            super.tick();
            if (prevTab != null && prevTab != tabManager.getCurrentTab()) {
                prevTab = tabManager.getCurrentTab();
                updateList(); list.setScrollAmount(0);
            }
            scrollProgress = list.scrollAmount();
            for (EntryInfo info : entries.values()) info.updateFieldValue();
            updateButtons();
            if (reloadScreen) { updateList(); reloadScreen = false; }
        }
        public void updateButtons() {
            if (this.list != null) {
                for (ButtonEntry entry : this.list.children()) {
                    if (entry.buttons != null && entry.buttons.size() > 1 && entry.info.field != null) {
                        if (entry.buttons.get(0) instanceof AbstractWidget widget)
                            if (widget.isFocused() || widget.isHovered()) widget.setTooltip(entry.info.getTooltip(true));
                        if (entry.buttons.get(1) instanceof Button button)
                            button.active = !Objects.equals(String.valueOf(entry.info.value), String.valueOf(entry.info.defaultValue)) && entry.info.conditionsMet;
                    }}}}
        @Override
        public boolean keyPressed(KeyEvent input) {
            if (this.tabNavigation.keyPressed(input)) return true;
            return super.keyPressed(input);
        }
        @Override
        public void onClose() {
            loadValuesFromJson(modid); cleanup();
            Objects.requireNonNull(minecraft).setScreen(parent);
        }
        private void cleanup() {
            entries.values().forEach(info -> {
                info.error = null; info.value = null; info.tempValue = null; info.actionButton = null; info.listIndex = 0; info.tab = null; info.inLimits = true;
            });
        }
        @Override
        public void init() {
            super.init();
            tabNavigation.setWidth(this.width);
            tabNavigation.arrangeElements();
            if (tabs.size() > 1)
                this.addRenderableWidget(tabNavigation);

            this.addRenderableWidget(Button.builder(CommonComponents.GUI_CANCEL, button -> this.onClose()).bounds(this.width / 2 - 154, this.height - 26, 150, 20).build());
            done = this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, (button) -> {
                for (EntryInfo info : TinyConfig.entries.values())
                    if (info.modid.equals(modid))
                        info.updateFieldValue();
                TinyConfig.write(modid);
                onClose();
            }).bounds(this.width / 2 + 4, this.height - 26, 150, 20).build());

            this.list = new MidnightConfigListWidget(this.minecraft, this.width, this.height - 57, 24, 25);
            this.addWidget(this.list);
            updateList();
            if (tabs.size() > 1)
                list.renderHeaderSeparator = false;
        }
        public void updateList() {
            this.list.clear(); fillList();
        }
        public void fillList() {
            instance.onTabInit(prevTab.getTabTitle().getContents() instanceof TranslatableContents translatable ? translatable.getKey().replace("%s.config.category.".formatted(modid), "") : prevTab.getTabTitle().toString(), list, this);
            for (EntryInfo info : entries.values()) {
                info.updateConditions();
                if (!info.conditionsMet) {
                    boolean visibleButLocked = false;
                    for (Condition condition : info.conditions) {
                        visibleButLocked |= condition.visibleButLocked();
                    }
                    if (!visibleButLocked) continue;
                }
                if (info.modid.equals(modid) && (info.tab == null || info.tab == tabManager.getCurrentTab())) {
                    Component name = Objects.requireNonNullElseGet(info.name, () -> Component.translatable(translationPrefix + info.fieldName));
                    SpriteIconButton resetButton = SpriteIconButton.builder(Component.translatable("controls.reset"), (button -> {
                        info.value = info.defaultValue; info.listIndex = 0;
                        info.tempValue = info.toTemporaryValue();
                        updateList();
                    }), true).sprite(Ids.mod("icon/reset"), 12, 12).size(20, 20).build();
                    resetButton.setPosition(width - 205 + 150 + 25, 0);

                    if (info.function != null) {
                        AbstractWidget widget;
                        Entry e = info.entry;
                        if (info.function instanceof Map.Entry) { // Enums & booleans
                            var values = (Map.Entry<Button.OnPress, Function<Object, Component>>) info.function;
                            if (info.dataType.isEnum()) {
                                values.setValue(value -> getEnumTranslatableText(value, modid, info));
                            }
                            widget = Button.builder(values.getValue().apply(info.value), values.getKey()).bounds(width - 185, 0, 150, 20).tooltip(info.getTooltip(true)).build();
                        } else if (e.isSlider())
                            widget = new MidnightSliderWidget(width - 185, 0, 150, 20, Component.nullToEmpty(info.tempValue), (Double.parseDouble(info.tempValue) - e.min()) / (e.max() - e.min()), info);
                        else widget = new EditBox(font, width - 185, 0, 150, 20, Component.empty());
                        if (widget instanceof EditBox textField) {
                            textField.setMaxLength(e.width()); textField.setValue(info.tempValue);
                            Predicate<String> processor = ((BiFunction<EditBox, Button, Predicate<String>>) info.function).apply(textField, done);
                            textField.setFilter(processor);
                        }
                        widget.setTooltip(info.getTooltip(true));

                        Button cycleButton = null;
                        if (info.field.getType() == List.class) {
                            cycleButton = Button.builder(Component.literal(String.valueOf(info.listIndex)).withStyle(ChatFormatting.GOLD), (button -> {
                                var values = (List<?>) info.value;
                                values.remove("");
                                info.listIndex = info.listIndex + 1;
                                if (info.listIndex > values.size()) info.listIndex = 0;
                                info.tempValue = info.toTemporaryValue();
                                if (info.listIndex == values.size()) info.tempValue = "";
                                updateList();
                            })).bounds(width - 185, 0, 20, 20).build();
                        }
                        if (e.isColor()) {
                            Button colorButton = Button.builder(Component.literal("⬛"),
                                    button -> new Thread(() -> {
                                        Color newColor = JColorChooser.showDialog(null, Component.translatable("untitledduckmod.config.colorChooser.title").getString(), Color.decode(!Objects.equals(info.tempValue, "") ? info.tempValue : "#FFFFFF"));
                                        if (newColor != null) {
                                            info.setValue("#" + Integer.toHexString(newColor.getRGB()).substring(2));
                                            updateList();
                                        }
                                    }).start()
                            ).bounds(width - 185, 0, 20, 20).build();
                            try { colorButton.setMessage(Component.literal("⬛").setStyle(Style.EMPTY.withColor(Color.decode(info.tempValue).getRGB())));
                            } catch (Exception ignored) {}
                            info.actionButton = colorButton;
                        } else if (e.selectionMode() > -1) {
                            Button explorerButton = SpriteIconButton.builder(Component.empty(),
                                    button -> new Thread(() -> {
                                        JFileChooser fileChooser = new JFileChooser(info.tempValue);
                                        fileChooser.setFileSelectionMode(e.selectionMode()); fileChooser.setDialogType(e.fileChooserType());
                                        fileChooser.setDialogTitle(Component.translatable(translationPrefix + info.fieldName + ".fileChooser").getString());
                                        if ((e.selectionMode() == JFileChooser.FILES_ONLY || e.selectionMode() == JFileChooser.FILES_AND_DIRECTORIES) && Arrays.stream(e.fileExtensions()).noneMatch("*"::equals))
                                            fileChooser.setFileFilter(new FileNameExtensionFilter(
                                                    Component.translatable(translationPrefix + info.fieldName + ".fileFilter").getString(), e.fileExtensions()));
                                        if (fileChooser.showDialog(null, null) == JFileChooser.APPROVE_OPTION) {
                                            info.setValue(fileChooser.getSelectedFile().getAbsolutePath());
                                            updateList();
                                        }
                                    }).start(), true
                            ).sprite(Ids.mod( "icon/explorer"), 12, 12).size(20, 20).build();
                            explorerButton.setPosition(width - 185, 0);
                            info.actionButton = explorerButton;
                        }
                        List<AbstractWidget> widgets = Lists.newArrayList(widget, resetButton);
                        if (info.actionButton != null) {
                            if (Util.getPlatform() == Util.OS.OSX) info.actionButton.active = false;
                            widget.setWidth(widget.getWidth() - 22); widget.setX(widget.getX() + 22);
                            widgets.add(info.actionButton);
                        } if (cycleButton != null) {
                            if (info.actionButton != null) info.actionButton.setX(info.actionButton.getX() + 22);
                            widget.setWidth(widget.getWidth() - 22); widget.setX(widget.getX() + 22);
                            widgets.add(cycleButton);
                        }
                        if (!info.conditionsMet) widgets.forEach(w -> w.active = false);
                        this.list.addButton(widgets, name, info);
                    } else this.list.addButton(List.of(), name, info);
                } list.setScrollAmount(scrollProgress);
                updateButtons();
            }
        }
        @Override
        public void render(GuiGraphics context, int mouseX, int mouseY, float delta) {
            super.render(context, mouseX, mouseY, delta);
            this.list.render(context, mouseX, mouseY, delta);
            if (tabs.size() < 2) context.drawCenteredString(font, title, width / 2, 10, 0xFFFFFFFF);
        }
    }
    @Environment(EnvType.CLIENT)
    public static class MidnightConfigListWidget extends ContainerObjectSelectionList<ButtonEntry> {
        public boolean renderHeaderSeparator = true;
        public  MidnightConfigListWidget(Minecraft client, int width, int height, int y, int itemHeight) { super(client, width, height, y, itemHeight); }
        @Override public int scrollBarX() { return this.width -7; }

        @Override
        protected void renderListSeparators(GuiGraphics context) {
            if (renderHeaderSeparator) super.renderListSeparators(context);
            else context.blit(RenderPipelines.GUI_TEXTURED, this.minecraft.level == null ? Screen.FOOTER_SEPARATOR : Screen.INWORLD_FOOTER_SEPARATOR, this.getX(), this.getBottom(), 0, 0, this.getWidth(), 2, 32, 2);
        }
        public void addButton(List<AbstractWidget> buttons, Component text, EntryInfo info) { this.addEntry(new ButtonEntry(buttons, text, info)); }
        public void clear() { this.clearEntries(); }
        @Override public int getRowWidth() { return 10000; }
    }
    public static class ButtonEntry extends ContainerObjectSelectionList.Entry<ButtonEntry> {
        private static final Font textRenderer = Minecraft.getInstance().font;
        public final Component text;
        public final List<AbstractWidget> buttons;
        public final EntryInfo info;
        public boolean centered = false;
        public MultiLineTextWidget title;

        public ButtonEntry(List<AbstractWidget> buttons, Component text, EntryInfo info) {
            this.buttons = buttons; this.text = text; this.info = info;
            if (info != null && info.comment != null) this.centered = info.comment.centered();
            int scaledWidth = Minecraft.getInstance().getWindow().getGuiScaledWidth();

            if (text != null && (!text.getString().contains("spacer") || !buttons.isEmpty())) {
                title = new MultiLineTextWidget(12, 0, text.copy(), textRenderer).setCentered(centered);
                if (info != null)
                    title.setTooltip(info.getTooltip(false));
                title.setMaxWidth(!buttons.isEmpty() ? buttons.get(buttons.size() > 2 ? buttons.size() - 1 : 0).getX() - 16 : scaledWidth - 24);
                if (centered) title.setX(scaledWidth / 2 - (title.getWidth() / 2));
            }
        }

        public void renderContent(GuiGraphics context, int mouseX, int mouseY, boolean hovered, float tickDelta) {
            buttons.forEach(b -> {
                b.setY(this.getY());
                b.render(context, mouseX, mouseY, tickDelta);
            });
            if (title != null) {
                title.setY(this.getY() + 5);
                title.render(context, mouseX, mouseY, tickDelta);

                if (info.entry != null && !this.buttons.isEmpty() && this.buttons.getFirst() instanceof AbstractWidget widget) {
                    int idMode = this.info.entry.idMode();
                    if (idMode != -1) context.renderItem(idMode == 0 ?
                                    BuiltInRegistries.ITEM.getValue(Identifier.tryParse(this.info.tempValue)).getDefaultInstance()
                                    : BuiltInRegistries.BLOCK.getValue(Identifier.tryParse(this.info.tempValue)).asItem().getDefaultInstance(),
                            widget.getX() + widget.getWidth() - 18, this.getY() + 2);
                }
            }
        }


        @Override
        public boolean mouseClicked(MouseButtonEvent click, boolean doubled) {
            if (this.info != null && this.info.comment != null && !this.info.comment.url().isBlank())
                ConfirmLinkScreen.confirmLinkNow(Minecraft.getInstance().screen, this.info.comment.url(), true);
            return super.mouseClicked(click, doubled);
        }

        public List<? extends GuiEventListener> children() {
            return Lists.newArrayList(buttons);
        }

        public List<? extends NarratableEntry> narratables() {
            return Lists.newArrayList(buttons);
        }
    }
    public static class MidnightSliderWidget extends AbstractSliderButton {
        private final EntryInfo info; private final Entry e;
        public MidnightSliderWidget(int x, int y, int width, int height, Component text, double value, EntryInfo info) {
            super(x, y, width, height, text, value);
            this.e = info.entry;
            this.info = info;
        }

        @Override
        public void updateMessage() { this.setMessage(Component.nullToEmpty(info.tempValue)); }

        @Override
        public void applyValue() {
            if (info.dataType == int.class) info.setValue(((Number) (e.min() + value * (e.max() - e.min()))).intValue());
            else if (info.dataType == double.class) info.setValue(Math.round((e.min() + value * (e.max() - e.min())) * (double) e.precision()) / (double) e.precision());
            else if (info.dataType == float.class) info.setValue(Math.round((e.min() + value * (e.max() - e.min())) * (float) e.precision()) / (float) e.precision());
        }
    }
    public static class NonEntryExclusionStrategy implements ExclusionStrategy {
        public boolean shouldSkipClass(Class<?> clazz) { return false; }
        public boolean shouldSkipField(FieldAttributes fieldAttributes) { return fieldAttributes.getAnnotation(Entry.class) == null; }
    }

    // 
// Entry Annotation<br>
// - <b>width</b>: The maximum character length of the {@link String}, {@link Identifier} or String/Identifier {@link List<>} field<br>
// - <b>min</b>: The minimum value of the <code>int</code>, <code>float</code> or <code>double</code> field<br>
// - <b>max</b>: The maximum value of the <code>int</code>, <code>float</code> or <code>double</code> field<br>
// - <b>name</b>: Will be used instead of the default translation key, if not empty<br>
// - <b>selectionMode</b>: The selection mode of the file picker button for {@link String} fields,
//   -1 for none, {@link JFileChooser#FILES_ONLY} for files, {@link JFileChooser#DIRECTORIES_ONLY} for directories,
//   {@link JFileChooser#FILES_AND_DIRECTORIES} for both (default: -1). Remember to set the translation key
//   <code>[modid].config.[fieldName].fileChooser.title</code> for the file picker dialog title<br>
// - <b>fileChooserType</b>: The type of the file picker button for {@link String} fields,
// can be {@link JFileChooser#OPEN_DIALOG} or {@link JFileChooser#SAVE_DIALOG} (default: {@link JFileChooser#OPEN_DIALOG}).
// Remember to set the translation key <code>[modid].config.[fieldName].fileFilter.description</code> for the file filter description
// if <code>"*"</code> is not used as file extension<br>
// - <b>fileExtensions</b>: The file extensions for the file picker button for {@link String} fields (default: <code>{"*"}</code>),
//  only works if selectionMode is {@link JFileChooser#FILES_ONLY} or {@link JFileChooser#FILES_AND_DIRECTORIES}<br>
// - <b>isColor</b>: If the field is a hexadecimal color code (default: false)<br>
// - <b>isSlider</b>: If the field is a slider (default: false)<br>
// - <b>precision</b>: The precision of the <code>float</code> or <code>double</code> field (default: 100)<br>
// - <b>category</b>: The category of the field in the config screen (default: "default")<br>
// 
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.FIELD)
    public @interface Entry {
        int width() default 400;
        double min() default Double.MIN_NORMAL;
        double max() default Double.MAX_VALUE;
        String name() default "";
        int selectionMode() default -1;        // -1 for none, 0 for file, 1 for directory, 2 for both
        int fileChooserType() default JFileChooser.OPEN_DIALOG;
        String[] fileExtensions() default {"*"};
        int idMode() default -1;               // -1 for none, 0 for item, 1 for block
        boolean isColor() default false;
        boolean isSlider() default false;
        int precision() default 100;
        String category() default "default";
        @Deprecated String requiredMod() default "";
    }

    @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.FIELD) public @interface Client {}

    // 
// Hides the entry in config screens, but still makes it accessible through the command {@code /config MOD_ID ENTRY} and directly editing the config file.
//
    @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.FIELD) public @interface Server {}

    // 
// Hides the entry entirely.
// Accessible only through directly editing the config file.
// Perfect for saving persistent internal data.
//
    @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.FIELD) public @interface Hidden {}

    // 
// Comment Annotation<br>
// - <b>{@link Comment#centered()}</b>: If the comment should be centered<br>
// - <b>{@link Comment#category()}</b>: The category of the comment in the config screen<br>
// - <b>{@link Comment#name()}</b>: Will be used instead of the default translation key, if not empty<br>
// - <b>{@link Comment#url()}</b>: The url of the comment should link to in the config screen (none if left empty)<br>
// 
    @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.FIELD) public @interface Comment {
        boolean centered() default false;
        String category() default "default";
        String name() default "";
        String url() default "";
        @Deprecated String requiredMod() default "";
    }
    // 
// Condition Annotation<br>
// - <b>{@link Condition#requiredModId()}</b>: The id of a mod that is required to be loaded.<br>
// - <b>{@link Condition#requiredOption()}</b>: The {@link Field} which will be used to check the condition. Can also access options of other MidnightLib mods ("modid:optionName").<br>
// - <b>{@link Condition#requiredValue()}</b>: The value that {@link Condition#requiredOption()} should be set to for the condition to be met.<br>
// - <b>{@link Condition#visibleButLocked()}</b>: The behaviour to take when {@link Condition#requiredModId} is not loaded
//   or {@link Condition#requiredOption()} returns a value that is not {@link Condition#requiredValue()}.<br>
//   <code>true</code> – Option is visible, but not editable<br>
//   <code>false</code> – Option is completely hidden
//
    @Retention(RetentionPolicy.RUNTIME)
    @Repeatable(Conditions.class)
    @Target(ElementType.FIELD)
    public @interface Condition {
        String requiredModId() default "";
        String requiredOption() default "";
        String[] requiredValue() default {"true"};
        boolean visibleButLocked() default false;
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.FIELD)
    public @interface Conditions {
        Condition[] value();
    }
}

*///?} elif >= 1.21.1 {

/*import com.google.common.collect.Lists;
import com.google.gson.*;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.*;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.components.tabs.GridLayoutTab;
import net.minecraft.client.gui.components.tabs.Tab;
import net.minecraft.client.gui.components.tabs.TabManager;
import net.minecraft.client.gui.components.tabs.TabNavigationBar;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.ConfirmLinkScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.Identifier;
import net.minecraft.util.StringRepresentable;
import net.minecraft.Util;
import net.untitledduckmod.DuckMod;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.IOException;
import java.lang.annotation.*;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Pattern;

// MidnightConfig by Martin "Motschen" Prokoph
//  Single class config library - feel free to copy!
//  Based on <a href="https://github.com/Minenash/TinyConfig">...</a>
//  Credits to Minenash 

@SuppressWarnings("unchecked")
public abstract class TinyConfig {
    private static final Pattern INTEGER_ONLY = Pattern.compile("(-?[0-9]*)");
    private static final Pattern DECIMAL_ONLY = Pattern.compile("-?([\\d]+\\.?[\\d]*|[\\d]*\\.?[\\d]+|\\.)");
    private static final Pattern HEXADECIMAL_ONLY = Pattern.compile("(-?[#0-9a-fA-F]*)");

    private static final LinkedHashMap<String, EntryInfo> entries = new LinkedHashMap<>();
    private static boolean reloadScreen = false;

    public static class EntryInfo {
        public Entry entry;
        public Comment comment;
        public Condition[] conditions;
        public final Field field;
        public final Class<?> dataType;
        public final String modid, fieldName;
        int listIndex;
        Object defaultValue, value, function;
        String tempValue;   // The value visible in the config screen
        boolean inLimits = true;
        Component name, error;
        AbstractWidget actionButton; // color picker button / explorer button
        Tab tab;
        boolean conditionsMet = true;

        public EntryInfo(Field field, String modid) {
            this.field = field; this.modid = modid;
            if (field != null) {
                this.fieldName = field.getName();
                this.dataType = getUnderlyingType(field);
                this.entry = field.getAnnotation(Entry.class);
                this.comment = field.getAnnotation(Comment.class);
                this.conditions = field.getAnnotationsByType(Condition.class);
            } else { this.fieldName = ""; this.dataType = null; }
            if (entry != null && !entry.name().isEmpty()) this.name = Component.translatable(entry.name());
            else if (comment != null && !comment.name().isEmpty()) this.name = Component.translatable(comment.name());
        }
        public void setValue(Object value) {
            if (this.field.getType() != List.class) { this.value = value;
                this.tempValue = value.toString();
            } else { writeList(this.listIndex, value);
                this.tempValue = toTemporaryValue(); }
        }
        public String toTemporaryValue() {
            if (this.field.getType() != List.class) return this.value.toString();
            else try { return ((List<?>) this.value).get(this.listIndex).toString(); } catch (Exception ignored) {return "";}
        }
        public void updateFieldValue() {
            try {
                if (this.field.get(null) != value) entries.values().forEach(EntryInfo::updateConditions);
                this.field.set(null, this.value);
            } catch (IllegalAccessException ignored) {}
        }
        @SuppressWarnings("ConstantValue") //pertains to requiredModLoaded
        public void updateConditions() {
            boolean prevConditionState = this.conditionsMet;
            if (this.conditions.length > 0) this.conditionsMet = true;    // reset conditions
            for (Condition condition : this.conditions) {
                if (!condition.requiredModId().isEmpty() && !FabricLoader.getInstance().isModLoaded(condition.requiredModId()))
                    this.conditionsMet = false;
                String requiredOption = condition.requiredOption().contains(":") ? condition.requiredOption() : (this.modid + ":" + condition.requiredOption());
                if (entries.get(requiredOption) instanceof EntryInfo info)
                    this.conditionsMet &= List.of(condition.requiredValue()).contains(info.tempValue);
                if (!this.conditionsMet) break;
            }
            if (prevConditionState != this.conditionsMet) reloadScreen = true;
        }
        public <T> void writeList(int index, T value) {
            var list = (List<T>) this.value;
            if (index >= list.size()) list.add(value);
            else list.set(index, value);
        }
        public Tooltip getTooltip(boolean isButton) {
            String key = this.modid + ".config."+this.fieldName+(!isButton ? ".label" : "" )+".tooltip";
            return Tooltip.create(isButton && this.error != null ? this.error : I18n.exists(key) ? Component.translatable(key) : Component.empty());
        }
    }

    public static final Map<String, Class<? extends TinyConfig>> configClass = new HashMap<>();
    private static Path path;

    private static final Gson gson = new GsonBuilder()
            .excludeFieldsWithModifiers(Modifier.TRANSIENT).excludeFieldsWithModifiers(Modifier.PRIVATE)
            .addSerializationExclusionStrategy(new NonEntryExclusionStrategy())
            .registerTypeAdapter(Identifier.class, new TypeAdapter<Identifier>() {
                public void write(JsonWriter out, Identifier id) throws IOException { out.value(id.toString()); }
                public Identifier read(JsonReader in) throws IOException { return Identifier.parse(in.nextString()); }
            }).setPrettyPrinting().create();

    public static void loadValuesFromJson(String modid) {
        try { gson.fromJson(Files.newBufferedReader(path), configClass.get(modid)); }
        catch (Exception e) { write(modid); }
        entries.values().forEach(info -> {
            if (info.field != null && info.entry != null) {
                try {
                    info.value = info.field.get(null);
                    info.tempValue = info.toTemporaryValue();
                    info.updateConditions();
                } catch (IllegalAccessException ignored) {}
            }
        });
    }

    public static void init(String modid, Class<? extends TinyConfig> config) {
        path = FabricLoader.getInstance().getConfigDir().resolve(modid + ".json");
        configClass.put(modid, config);

        for (Field field : config.getFields()) {
            EntryInfo info = new EntryInfo(field, modid);
            if ((field.isAnnotationPresent(Entry.class) || field.isAnnotationPresent(Comment.class)) && !field.isAnnotationPresent(Server.class) && !field.isAnnotationPresent(Hidden.class) && FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT)
                initClient(modid, field, info);
            if (field.isAnnotationPresent(Entry.class))
                try { info.defaultValue = field.get(null);
                } catch (IllegalAccessException ignored) {}
        }
        loadValuesFromJson(modid);
    }
    @Environment(EnvType.CLIENT)
    private static void initClient(String modid, Field field, EntryInfo info) {
        Entry e = info.entry;
        String key = modid + ":" + field.getName();
        if (e != null) {
            if (info.dataType == int.class) textField(info, Integer::parseInt, INTEGER_ONLY, (int) e.min(), (int) e.max(), true);
            else if (info.dataType == float.class) textField(info, Float::parseFloat, DECIMAL_ONLY, (float) e.min(), (float) e.max(), false);
            else if (info.dataType == double.class) textField(info, Double::parseDouble, DECIMAL_ONLY, e.min(), e.max(), false);
            else if (info.dataType == String.class || info.dataType == Identifier.class) textField(info, String::length, null, Math.min(e.min(), 0), Math.max(e.max(), 1), true);
            else if (info.dataType == boolean.class) {
                Function<Object, Component> func = value -> Component.translatable((Boolean) value ? "gui.yes" : "gui.no").withStyle((Boolean) value ? ChatFormatting.GREEN : ChatFormatting.RED);
                info.function = new AbstractMap.SimpleEntry<Button.OnPress, Function<Object, Component>>(button -> {
                    info.setValue(!(Boolean) info.value); button.setMessage(func.apply(info.value));
                }, func);
            } else if (info.dataType.isEnum()) {
                List<?> values = Arrays.asList(field.getType().getEnumConstants());
                Function<Object, Component> func = value -> getEnumTranslatableText(value, modid, info);
                info.function = new AbstractMap.SimpleEntry<Button.OnPress, Function<Object, Component>>(button -> {
                    int index = values.indexOf(info.value) + 1;
                    info.setValue(values.get(index >= values.size() ? 0 : index));
                    button.setMessage(func.apply(info.value));
                }, func);
            }
        }
        entries.put(key, info);
    }
    public static Class<?> getUnderlyingType(Field field) {
        Class<?> rawType = field.getType();
        if (field.getType() == List.class)
            rawType = (Class<?>) ((ParameterizedType) field.getGenericType()).getActualTypeArguments()[0];
        try { return (Class<?>) rawType.getField("TYPE").get(null); // Tries to get primitive types from non-primitives (e.g. Boolean -> boolean)
        } catch (NoSuchFieldException | IllegalAccessException ignored) { return rawType; }
    }

    private static Component getEnumTranslatableText(Object value, String modid, EntryInfo info) {
        if (value instanceof StringRepresentable option) return Component.translatable(option.getSerializedName());

        String translationKey = "%s.config.enum.%s.%s".formatted(modid, info.dataType.getSimpleName(), info.toTemporaryValue());
        return I18n.exists(translationKey) ? Component.translatable(translationKey) : Component.literal(info.toTemporaryValue());
    }

    private static void textField(EntryInfo info, Function<String,Number> f, Pattern pattern, double min, double max, boolean cast) {
        boolean isNumber = pattern != null;
        info.function = (BiFunction<EditBox, Button, Predicate<String>>) (t, b) -> s -> {
            s = s.trim();
            if (!(s.isEmpty() || !isNumber || pattern.matcher(s).matches()) ||
                    (info.dataType == Identifier.class && Identifier.read(s).isError())) return false;

            Number value = 0; boolean inLimits = false; info.error = null;
            if (!(isNumber && s.isEmpty()) && !s.equals("-") && !s.equals(".")) {
                try { value = f.apply(s); } catch(NumberFormatException e){ return false; }
                inLimits = value.doubleValue() >= min && value.doubleValue() <= max;
                info.error = inLimits? null : Component.literal(value.doubleValue() < min ?
                        "§cMinimum " + (isNumber? "value" : "length") + (cast? " is " + (int)min : " is " + min) :
                        "§cMaximum " + (isNumber? "value" : "length") + (cast? " is " + (int)max : " is " + max)).withStyle(ChatFormatting.RED);
                t.setTooltip(info.getTooltip(true));
            }

            info.tempValue = s;
            t.setTextColor(inLimits? 0xFFFFFFFF : 0xFFFF7777);
            info.inLimits = inLimits;
            b.active = entries.values().stream().allMatch(e -> e.inLimits);

            if (inLimits) {
                if (info.dataType == Identifier.class) info.setValue(Identifier.tryParse(s));
                else info.setValue(isNumber ? value : s);
            }

            if (info.entry.isColor()) {
                if (!s.contains("#")) s = '#' + s;
                if (!HEXADECIMAL_ONLY.matcher(s).matches()) return false;
                try { info.actionButton.setMessage(Component.literal("⬛").setStyle(Style.EMPTY.withColor(Color.decode(info.tempValue).getRGB())));
                } catch (Exception ignored) {}
            }
            return true;
        };
    }

    public static TinyConfig getClass(String modid) {
        try { return configClass.get(modid).getDeclaredConstructor().newInstance(); } catch (Exception e) {throw new RuntimeException(e);}
    }
    public static void write(String modid) { getClass(modid).writeChanges(modid); }

    public void writeChanges(String modid) {
        try { if (!Files.exists(path = FabricLoader.getInstance().getConfigDir().resolve(modid + ".json"))) Files.createFile(path);
            Files.write(path, gson.toJson(getClass(modid)).getBytes());
        } catch (Exception e) { e.fillInStackTrace(); }
    }

    public void onTabInit(String tabName, MidnightConfigListWidget list, MidnightConfigScreen screen) {}

    @Environment(EnvType.CLIENT)
    public static Screen getScreen(Screen parent, String modid) {
        return new MidnightConfigScreen(parent, modid);
    }
    @Environment(EnvType.CLIENT)
    public static class MidnightConfigScreen extends Screen {
        protected MidnightConfigScreen(Screen parent, String modid) {
            super(Component.translatable(modid + ".config." + "title"));
            this.parent = parent; this.modid = modid;
            this.translationPrefix = modid + ".config.";
            this.instance = TinyConfig.getClass(modid);
            loadValuesFromJson(modid);
            entries.values().forEach(info -> {
                if (info.modid.equals(modid)) {
                    String tabId = info.entry != null ? info.entry.category() : info.comment.category();
                    String name = translationPrefix + "category." + tabId;
                    if (!I18n.exists(name) && tabId.equals("default"))
                        name = translationPrefix + "title";
                    if (!tabs.containsKey(name)) {
                        Tab tab = new GridLayoutTab(Component.translatable(name));
                        info.tab = tab; tabs.put(name, tab);
                    } else info.tab = tabs.get(name);
                }
            });
            tabNavigation = TabNavigationBar.builder(tabManager, this.width).addTabs(tabs.values().toArray(new Tab[0])).build();
            tabNavigation.selectTab(0, false);
            tabNavigation.arrangeElements();
            prevTab = tabManager.getCurrentTab();
        }
        public TinyConfig instance;
        public final String translationPrefix, modid;
        public final Screen parent;
        public MidnightConfigListWidget list;
        public TabManager tabManager = new TabManager(a -> {}, a -> {});
        public Map<String, Tab> tabs = new HashMap<>();
        public Tab prevTab;
        public TabNavigationBar tabNavigation;
        public Button done;
        public double scrollProgress = 0d;

        // Real Time config update //
        @Override
        public void tick() {
            super.tick();
            if (prevTab != null && prevTab != tabManager.getCurrentTab()) {
                prevTab = tabManager.getCurrentTab();
                updateList(); list.setScrollAmount(0);
            }
            scrollProgress = list.getScrollAmount();
            for (EntryInfo info : entries.values()) info.updateFieldValue();
            updateButtons();
            if (reloadScreen) { updateList(); reloadScreen = false; }
        }
        public void updateButtons() {
            if (this.list != null) {
                for (ButtonEntry entry : this.list.children()) {
                    if (entry.buttons != null && entry.buttons.size() > 1 && entry.info.field != null) {
                        if (entry.buttons.get(0) instanceof AbstractWidget widget)
                            if (widget.isFocused() || widget.isHovered()) widget.setTooltip(entry.info.getTooltip(true));
                        if (entry.buttons.get(1) instanceof Button button)
                            button.active = !Objects.equals(String.valueOf(entry.info.value), String.valueOf(entry.info.defaultValue)) && entry.info.conditionsMet;
                    }}}}
        @Override
        public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
            if (this.tabNavigation.keyPressed(keyCode, scanCode, modifiers)) return true;
            return super.keyPressed(keyCode, scanCode, modifiers);
        }
        @Override
        public void onClose() {
            loadValuesFromJson(modid); cleanup();
            Objects.requireNonNull(minecraft).setScreen(parent);
        }
        private void cleanup() {
            entries.values().forEach(info -> {
                info.error = null; info.value = null; info.tempValue = null; info.actionButton = null; info.listIndex = 0; info.tab = null; info.inLimits = true;
            });
        }
        @Override
        public void init() {
            super.init();
            tabNavigation.setWidth(this.width);
            tabNavigation.arrangeElements();
            if (tabs.size() > 1)
                this.addRenderableWidget(tabNavigation);

            this.addRenderableWidget(Button.builder(CommonComponents.GUI_CANCEL, button -> this.onClose()).bounds(this.width / 2 - 154, this.height - 26, 150, 20).build());
            done = this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, (button) -> {
                for (EntryInfo info : TinyConfig.entries.values())
                    if (info.modid.equals(modid))
                        info.updateFieldValue();
                TinyConfig.write(modid);
                onClose();
            }).bounds(this.width / 2 + 4, this.height - 26, 150, 20).build());

            this.list = new MidnightConfigListWidget(this.minecraft, this.width, this.height - 57, 24, 25);
            this.addWidget(this.list);
            updateList();
            if (tabs.size() > 1)
                list.renderHeaderSeparator = false;
        }
        public void updateList() {
            this.list.clear(); fillList();
        }
        public void fillList() {
            instance.onTabInit(prevTab.getTabTitle().getContents() instanceof TranslatableContents translatable ? translatable.getKey().replace("%s.config.category.".formatted(modid), "") : prevTab.getTabTitle().toString(), list, this);
            for (EntryInfo info : entries.values()) {
                info.updateConditions();
                if (!info.conditionsMet) {
                    boolean visibleButLocked = false;
                    for (Condition condition : info.conditions) {
                        visibleButLocked |= condition.visibleButLocked();
                    }
                    if (!visibleButLocked) continue;
                }
                if (info.modid.equals(modid) && (info.tab == null || info.tab == tabManager.getCurrentTab())) {
                    Component name = Objects.requireNonNullElseGet(info.name, () -> Component.translatable(translationPrefix + info.fieldName));
                    SpriteIconButton resetButton = SpriteIconButton.builder(Component.translatable("controls.reset"), (button -> {
                        info.value = info.defaultValue; info.listIndex = 0;
                        info.tempValue = info.toTemporaryValue();
                        updateList();
                    }), true).sprite(Ids.mod("icon/reset"), 12, 12).size(20, 20).build();
                    resetButton.setPosition(width - 205 + 150 + 25, 0);

                    if (info.function != null) {
                        AbstractWidget widget;
                        Entry e = info.entry;
                        if (info.function instanceof Map.Entry) { // Enums & booleans
                            var values = (Map.Entry<Button.OnPress, Function<Object, Component>>) info.function;
                            if (info.dataType.isEnum()) {
                                values.setValue(value -> getEnumTranslatableText(value, modid, info));
                            }
                            widget = Button.builder(values.getValue().apply(info.value), values.getKey()).bounds(width - 185, 0, 150, 20).tooltip(info.getTooltip(true)).build();
                        } else if (e.isSlider())
                            widget = new MidnightSliderWidget(width - 185, 0, 150, 20, Component.nullToEmpty(info.tempValue), (Double.parseDouble(info.tempValue) - e.min()) / (e.max() - e.min()), info);
                        else widget = new EditBox(font, width - 185, 0, 150, 20, Component.empty());
                        if (widget instanceof EditBox textField) {
                            textField.setMaxLength(e.width()); textField.setValue(info.tempValue);
                            Predicate<String> processor = ((BiFunction<EditBox, Button, Predicate<String>>) info.function).apply(textField, done);
                            textField.setFilter(processor);
                        }
                        widget.setTooltip(info.getTooltip(true));

                        Button cycleButton = null;
                        if (info.field.getType() == List.class) {
                            cycleButton = Button.builder(Component.literal(String.valueOf(info.listIndex)).withStyle(ChatFormatting.GOLD), (button -> {
                                var values = (List<?>) info.value;
                                values.remove("");
                                info.listIndex = info.listIndex + 1;
                                if (info.listIndex > values.size()) info.listIndex = 0;
                                info.tempValue = info.toTemporaryValue();
                                if (info.listIndex == values.size()) info.tempValue = "";
                                updateList();
                            })).bounds(width - 185, 0, 20, 20).build();
                        }
                        if (e.isColor()) {
                            Button colorButton = Button.builder(Component.literal("⬛"),
                                    button -> new Thread(() -> {
                                        Color newColor = JColorChooser.showDialog(null, Component.translatable("untitledduckmod.config.colorChooser.title").getString(), Color.decode(!Objects.equals(info.tempValue, "") ? info.tempValue : "#FFFFFF"));
                                        if (newColor != null) {
                                            info.setValue("#" + Integer.toHexString(newColor.getRGB()).substring(2));
                                            updateList();
                                        }
                                    }).start()
                            ).bounds(width - 185, 0, 20, 20).build();
                            try { colorButton.setMessage(Component.literal("⬛").setStyle(Style.EMPTY.withColor(Color.decode(info.tempValue).getRGB())));
                            } catch (Exception ignored) {}
                            info.actionButton = colorButton;
                        } else if (e.selectionMode() > -1) {
                            Button explorerButton = SpriteIconButton.builder(Component.empty(),
                                    button -> new Thread(() -> {
                                        JFileChooser fileChooser = new JFileChooser(info.tempValue);
                                        fileChooser.setFileSelectionMode(e.selectionMode()); fileChooser.setDialogType(e.fileChooserType());
                                        fileChooser.setDialogTitle(Component.translatable(translationPrefix + info.fieldName + ".fileChooser").getString());
                                        if ((e.selectionMode() == JFileChooser.FILES_ONLY || e.selectionMode() == JFileChooser.FILES_AND_DIRECTORIES) && Arrays.stream(e.fileExtensions()).noneMatch("*"::equals))
                                            fileChooser.setFileFilter(new FileNameExtensionFilter(
                                                    Component.translatable(translationPrefix + info.fieldName + ".fileFilter").getString(), e.fileExtensions()));
                                        if (fileChooser.showDialog(null, null) == JFileChooser.APPROVE_OPTION) {
                                            info.setValue(fileChooser.getSelectedFile().getAbsolutePath());
                                            updateList();
                                        }
                                    }).start(), true
                            ).sprite(Ids.mod( "icon/explorer"), 12, 12).size(20, 20).build();
                            explorerButton.setPosition(width - 185, 0);
                            info.actionButton = explorerButton;
                        }
                        List<AbstractWidget> widgets = Lists.newArrayList(widget, resetButton);
                        if (info.actionButton != null) {
                            if (Util.getPlatform() == Util.OS.OSX) info.actionButton.active = false;
                            widget.setWidth(widget.getWidth() - 22); widget.setX(widget.getX() + 22);
                            widgets.add(info.actionButton);
                        } if (cycleButton != null) {
                            if (info.actionButton != null) info.actionButton.setX(info.actionButton.getX() + 22);
                            widget.setWidth(widget.getWidth() - 22); widget.setX(widget.getX() + 22);
                            widgets.add(cycleButton);
                        }
                        if (!info.conditionsMet) widgets.forEach(w -> w.active = false);
                        this.list.addButton(widgets, name, info);
                    } else this.list.addButton(List.of(), name, info);
                } list.setScrollAmount(scrollProgress);
                updateButtons();
            }
        }
        @Override
        public void render(GuiGraphics context, int mouseX, int mouseY, float delta) {
            super.render(context, mouseX, mouseY, delta);
            this.list.render(context, mouseX, mouseY, delta);
            if (tabs.size() < 2) context.drawCenteredString(font, title, width / 2, 10, 0xFFFFFFFF);
        }
    }
    @Environment(EnvType.CLIENT)
    public static class MidnightConfigListWidget extends ContainerObjectSelectionList<ButtonEntry> {
        public boolean renderHeaderSeparator = true;
        public  MidnightConfigListWidget(Minecraft client, int width, int height, int y, int itemHeight) { super(client, width, height, y, itemHeight); }
        @Override public int getScrollbarPosition() { return this.width -7; }

        @Override
        protected void renderListSeparators(GuiGraphics context) {
            if (renderHeaderSeparator) super.renderListSeparators(context);
            else context.blit(this.minecraft.level == null ? Screen.FOOTER_SEPARATOR : Screen.INWORLD_FOOTER_SEPARATOR, this.getX(), this.getBottom(), 0, 0, this.getWidth(), 2, 32, 2);
        }
        public void addButton(List<AbstractWidget> buttons, Component text, EntryInfo info) { this.addEntry(new ButtonEntry(buttons, text, info)); }
        public void clear() { this.clearEntries(); }
        @Override public int getRowWidth() { return 10000; }
    }
    public static class ButtonEntry extends ContainerObjectSelectionList.Entry<ButtonEntry> {
        private static final Font textRenderer = Minecraft.getInstance().font;
        public final Component text;
        public final List<AbstractWidget> buttons;
        public final EntryInfo info;
        public boolean centered = false;
        public MultiLineTextWidget title;

        public ButtonEntry(List<AbstractWidget> buttons, Component text, EntryInfo info) {
            this.buttons = buttons; this.text = text; this.info = info;
            if (info != null && info.comment != null) this.centered = info.comment.centered();
            int scaledWidth = Minecraft.getInstance().getWindow().getGuiScaledWidth();

            if (text != null && (!text.getString().contains("spacer") || !buttons.isEmpty())) {
                title = new MultiLineTextWidget(12, 0, text.copy(), textRenderer).setCentered(centered);
                if (info != null)
                    title.setTooltip(info.getTooltip(false));
                title.setMaxWidth(!buttons.isEmpty() ? buttons.get(buttons.size() > 2 ? buttons.size() - 1 : 0).getX() - 16 : scaledWidth - 24);
                if (centered) title.setX(scaledWidth / 2 - (title.getWidth() / 2));
            }
        }

        public void render(GuiGraphics context, int index, int top, int left, int width, int height, int mouseX, int mouseY, boolean hovered, float tickDelta) {
            buttons.forEach(b -> {
                b.setY(top);
                b.render(context, mouseX, mouseY, tickDelta);
            });
            if (title != null) {
                title.setY(top + 5);
                title.render(context, mouseX, mouseY, tickDelta);

                if (info.entry != null && !this.buttons.isEmpty() && this.buttons.getFirst() instanceof AbstractWidget widget) {
                    int idMode = this.info.entry.idMode();
                    if (idMode != -1) context.renderItem(idMode == 0 ?
                                    BuiltInRegistries.ITEM.get(Identifier.tryParse(this.info.tempValue)).getDefaultInstance()
                                    : BuiltInRegistries.BLOCK.get(Identifier.tryParse(this.info.tempValue)).asItem().getDefaultInstance(),
                            widget.getX() + widget.getWidth() - 18, top + 2);
                }
            }
        }


        @Override
        public boolean mouseClicked(double mouseX, double mouseY, int button) {
            if (this.info != null && this.info.comment != null && !this.info.comment.url().isBlank())
                ConfirmLinkScreen.confirmLinkNow(Minecraft.getInstance().screen, this.info.comment.url(), true);
            return super.mouseClicked(mouseX, mouseY, button);
        }

        public List<? extends GuiEventListener> children() {
            return Lists.newArrayList(buttons);
        }

        public List<? extends NarratableEntry> narratables() {
            return Lists.newArrayList(buttons);
        }
    }
    public static class MidnightSliderWidget extends AbstractSliderButton {
        private final EntryInfo info; private final Entry e;
        public MidnightSliderWidget(int x, int y, int width, int height, Component text, double value, EntryInfo info) {
            super(x, y, width, height, text, value);
            this.e = info.entry;
            this.info = info;
        }

        @Override
        public void updateMessage() { this.setMessage(Component.nullToEmpty(info.tempValue)); }

        @Override
        public void applyValue() {
            if (info.dataType == int.class) info.setValue(((Number) (e.min() + value * (e.max() - e.min()))).intValue());
            else if (info.dataType == double.class) info.setValue(Math.round((e.min() + value * (e.max() - e.min())) * (double) e.precision()) / (double) e.precision());
            else if (info.dataType == float.class) info.setValue(Math.round((e.min() + value * (e.max() - e.min())) * (float) e.precision()) / (float) e.precision());
        }
    }
    public static class NonEntryExclusionStrategy implements ExclusionStrategy {
        public boolean shouldSkipClass(Class<?> clazz) { return false; }
        public boolean shouldSkipField(FieldAttributes fieldAttributes) { return fieldAttributes.getAnnotation(Entry.class) == null; }
    }

    // 
// Entry Annotation<br>
// - <b>width</b>: The maximum character length of the {@link String}, {@link Identifier} or String/Identifier {@link List<>} field<br>
// - <b>min</b>: The minimum value of the <code>int</code>, <code>float</code> or <code>double</code> field<br>
// - <b>max</b>: The maximum value of the <code>int</code>, <code>float</code> or <code>double</code> field<br>
// - <b>name</b>: Will be used instead of the default translation key, if not empty<br>
// - <b>selectionMode</b>: The selection mode of the file picker button for {@link String} fields,
//   -1 for none, {@link JFileChooser#FILES_ONLY} for files, {@link JFileChooser#DIRECTORIES_ONLY} for directories,
//   {@link JFileChooser#FILES_AND_DIRECTORIES} for both (default: -1). Remember to set the translation key
//   <code>[modid].config.[fieldName].fileChooser.title</code> for the file picker dialog title<br>
// - <b>fileChooserType</b>: The type of the file picker button for {@link String} fields,
// can be {@link JFileChooser#OPEN_DIALOG} or {@link JFileChooser#SAVE_DIALOG} (default: {@link JFileChooser#OPEN_DIALOG}).
// Remember to set the translation key <code>[modid].config.[fieldName].fileFilter.description</code> for the file filter description
// if <code>"*"</code> is not used as file extension<br>
// - <b>fileExtensions</b>: The file extensions for the file picker button for {@link String} fields (default: <code>{"*"}</code>),
//  only works if selectionMode is {@link JFileChooser#FILES_ONLY} or {@link JFileChooser#FILES_AND_DIRECTORIES}<br>
// - <b>isColor</b>: If the field is a hexadecimal color code (default: false)<br>
// - <b>isSlider</b>: If the field is a slider (default: false)<br>
// - <b>precision</b>: The precision of the <code>float</code> or <code>double</code> field (default: 100)<br>
// - <b>category</b>: The category of the field in the config screen (default: "default")<br>
// 
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.FIELD)
    public @interface Entry {
        int width() default 400;
        double min() default Double.MIN_NORMAL;
        double max() default Double.MAX_VALUE;
        String name() default "";
        int selectionMode() default -1;        // -1 for none, 0 for file, 1 for directory, 2 for both
        int fileChooserType() default JFileChooser.OPEN_DIALOG;
        String[] fileExtensions() default {"*"};
        int idMode() default -1;               // -1 for none, 0 for item, 1 for block
        boolean isColor() default false;
        boolean isSlider() default false;
        int precision() default 100;
        String category() default "default";
        @Deprecated String requiredMod() default "";
    }

    @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.FIELD) public @interface Client {}

    // 
// Hides the entry in config screens, but still makes it accessible through the command {@code /config MOD_ID ENTRY} and directly editing the config file.
//
    @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.FIELD) public @interface Server {}

    // 
// Hides the entry entirely.
// Accessible only through directly editing the config file.
// Perfect for saving persistent internal data.
//
    @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.FIELD) public @interface Hidden {}

    // 
// Comment Annotation<br>
// - <b>{@link Comment#centered()}</b>: If the comment should be centered<br>
// - <b>{@link Comment#category()}</b>: The category of the comment in the config screen<br>
// - <b>{@link Comment#name()}</b>: Will be used instead of the default translation key, if not empty<br>
// - <b>{@link Comment#url()}</b>: The url of the comment should link to in the config screen (none if left empty)<br>
// 
    @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.FIELD) public @interface Comment {
        boolean centered() default false;
        String category() default "default";
        String name() default "";
        String url() default "";
        @Deprecated String requiredMod() default "";
    }
    // 
// Condition Annotation<br>
// - <b>{@link Condition#requiredModId()}</b>: The id of a mod that is required to be loaded.<br>
// - <b>{@link Condition#requiredOption()}</b>: The {@link Field} which will be used to check the condition. Can also access options of other MidnightLib mods ("modid:optionName").<br>
// - <b>{@link Condition#requiredValue()}</b>: The value that {@link Condition#requiredOption()} should be set to for the condition to be met.<br>
// - <b>{@link Condition#visibleButLocked()}</b>: The behaviour to take when {@link Condition#requiredModId} is not loaded
//   or {@link Condition#requiredOption()} returns a value that is not {@link Condition#requiredValue()}.<br>
//   <code>true</code> – Option is visible, but not editable<br>
//   <code>false</code> – Option is completely hidden
//
    @Retention(RetentionPolicy.RUNTIME)
    @Repeatable(Conditions.class)
    @Target(ElementType.FIELD)
    public @interface Condition {
        String requiredModId() default "";
        String requiredOption() default "";
        String[] requiredValue() default {"true"};
        boolean visibleButLocked() default false;
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.FIELD)
    public @interface Conditions {
        Condition[] value();
    }
}

*///?} else {
/*import com.google.common.collect.Lists;
import com.google.gson.*;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.*;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.components.tabs.GridLayoutTab;
import net.minecraft.client.gui.components.tabs.Tab;
import net.minecraft.client.gui.components.tabs.TabManager;
import net.minecraft.client.gui.components.tabs.TabNavigationBar;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.ConfirmLinkScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.Identifier;
import net.minecraft.util.StringRepresentable;
import net.minecraft.Util;
import net.untitledduckmod.DuckMod;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.IOException;
import java.lang.annotation.*;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Pattern;

// MidnightConfig by Martin "Motschen" Prokoph
//  Single class config library - feel free to copy!
//  Based on <a href="https://github.com/Minenash/TinyConfig">...</a>
//  Credits to Minenash 

@SuppressWarnings("unchecked")
public abstract class TinyConfig {
    private static final Pattern INTEGER_ONLY = Pattern.compile("(-?[0-9]*)");
    private static final Pattern DECIMAL_ONLY = Pattern.compile("-?([\\d]+\\.?[\\d]*|[\\d]*\\.?[\\d]+|\\.)");
    private static final Pattern HEXADECIMAL_ONLY = Pattern.compile("(-?[#0-9a-fA-F]*)");

    private static final LinkedHashMap<String, EntryInfo> entries = new LinkedHashMap<>();
    private static boolean reloadScreen = false;

    public static class EntryInfo {
        public Entry entry;
        public Comment comment;
        public Condition[] conditions;
        public final Field field;
        public final Class<?> dataType;
        public final String modid, fieldName;
        int listIndex;
        Object defaultValue, value, function;
        String tempValue;   // The value visible in the config screen
        boolean inLimits = true;
        Component name, error;
        AbstractWidget actionButton; // color picker button / explorer button
        Tab tab;
        boolean conditionsMet = true;

        public EntryInfo(Field field, String modid) {
            this.field = field; this.modid = modid;
            if (field != null) {
                this.fieldName = field.getName();
                this.dataType = getUnderlyingType(field);
                this.entry = field.getAnnotation(Entry.class);
                this.comment = field.getAnnotation(Comment.class);
                this.conditions = field.getAnnotationsByType(Condition.class);
            } else { this.fieldName = ""; this.dataType = null; }
            if (entry != null && !entry.name().isEmpty()) this.name = Component.translatable(entry.name());
            else if (comment != null && !comment.name().isEmpty()) this.name = Component.translatable(comment.name());
        }
        public void setValue(Object value) {
            if (this.field.getType() != List.class) { this.value = value;
                this.tempValue = value.toString();
            } else { writeList(this.listIndex, value);
                this.tempValue = toTemporaryValue(); }
        }
        public String toTemporaryValue() {
            if (this.field.getType() != List.class) return this.value.toString();
            else try { return ((List<?>) this.value).get(this.listIndex).toString(); } catch (Exception ignored) {return "";}
        }
        public void updateFieldValue() {
            try {
                if (this.field.get(null) != value) entries.values().forEach(EntryInfo::updateConditions);
                this.field.set(null, this.value);
            } catch (IllegalAccessException ignored) {}
        }
        @SuppressWarnings("ConstantValue") //pertains to requiredModLoaded
        public void updateConditions() {
            boolean prevConditionState = this.conditionsMet;
            if (this.conditions.length > 0) this.conditionsMet = true;    // reset conditions
            for (Condition condition : this.conditions) {
                if (!condition.requiredModId().isEmpty() && !FabricLoader.getInstance().isModLoaded(condition.requiredModId()))
                    this.conditionsMet = false;
                String requiredOption = condition.requiredOption().contains(":") ? condition.requiredOption() : (this.modid + ":" + condition.requiredOption());
                EntryInfo info = entries.get(requiredOption);
                if (info != null)
                    this.conditionsMet &= List.of(condition.requiredValue()).contains(info.tempValue);
                if (!this.conditionsMet) break;
            }
            if (prevConditionState != this.conditionsMet) reloadScreen = true;
        }
        public <T> void writeList(int index, T value) {
            var list = (List<T>) this.value;
            if (index >= list.size()) list.add(value);
            else list.set(index, value);
        }
        public Tooltip getTooltip(boolean isButton) {
            String key = this.modid + ".config."+this.fieldName+(!isButton ? ".label" : "" )+".tooltip";
            return Tooltip.create(isButton && this.error != null ? this.error : I18n.exists(key) ? Component.translatable(key) : Component.empty());
        }
    }

    public static final Map<String, Class<? extends TinyConfig>> configClass = new HashMap<>();
    private static Path path;

    private static final Gson gson = new GsonBuilder()
            .excludeFieldsWithModifiers(Modifier.TRANSIENT).excludeFieldsWithModifiers(Modifier.PRIVATE)
            .addSerializationExclusionStrategy(new NonEntryExclusionStrategy())
            .registerTypeAdapter(Identifier.class, new TypeAdapter<Identifier>() {
                public void write(JsonWriter out, Identifier id) throws IOException { out.value(id.toString()); }
                public Identifier read(JsonReader in) throws IOException { return Identifier.tryParse(in.nextString()); }
            }).setPrettyPrinting().create();

    public static void loadValuesFromJson(String modid) {
        try { gson.fromJson(Files.newBufferedReader(path), configClass.get(modid)); }
        catch (Exception e) { write(modid); }
        entries.values().forEach(info -> {
            if (info.field != null && info.entry != null) {
                try {
                    info.value = info.field.get(null);
                    info.tempValue = info.toTemporaryValue();
                    info.updateConditions();
                } catch (IllegalAccessException ignored) {}
            }
        });
    }

    public static void init(String modid, Class<? extends TinyConfig> config) {
        path = FabricLoader.getInstance().getConfigDir().resolve(modid + ".json");
        configClass.put(modid, config);

        for (Field field : config.getFields()) {
            EntryInfo info = new EntryInfo(field, modid);
            if ((field.isAnnotationPresent(Entry.class) || field.isAnnotationPresent(Comment.class)) && !field.isAnnotationPresent(Server.class) && !field.isAnnotationPresent(Hidden.class) && FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT)
                initClient(modid, field, info);
            if (field.isAnnotationPresent(Entry.class))
                try { info.defaultValue = field.get(null);
                } catch (IllegalAccessException ignored) {}
        }
        loadValuesFromJson(modid);
    }
    @Environment(EnvType.CLIENT)
    private static void initClient(String modid, Field field, EntryInfo info) {
        Entry e = info.entry;
        String key = modid + ":" + field.getName();
        if (e != null) {
            if (info.dataType == int.class) textField(info, Integer::parseInt, INTEGER_ONLY, (int) e.min(), (int) e.max(), true);
            else if (info.dataType == float.class) textField(info, Float::parseFloat, DECIMAL_ONLY, (float) e.min(), (float) e.max(), false);
            else if (info.dataType == double.class) textField(info, Double::parseDouble, DECIMAL_ONLY, e.min(), e.max(), false);
            else if (info.dataType == String.class || info.dataType == Identifier.class) textField(info, String::length, null, Math.min(e.min(), 0), Math.max(e.max(), 1), true);
            else if (info.dataType == boolean.class) {
                Function<Object, Component> func = value -> Component.translatable((Boolean) value ? "gui.yes" : "gui.no").withStyle((Boolean) value ? ChatFormatting.GREEN : ChatFormatting.RED);
                info.function = new AbstractMap.SimpleEntry<Button.OnPress, Function<Object, Component>>(button -> {
                    info.setValue(!(Boolean) info.value); button.setMessage(func.apply(info.value));
                }, func);
            } else if (info.dataType.isEnum()) {
                List<?> values = Arrays.asList(field.getType().getEnumConstants());
                Function<Object, Component> func = value -> getEnumTranslatableText(value, modid, info);
                info.function = new AbstractMap.SimpleEntry<Button.OnPress, Function<Object, Component>>(button -> {
                    int index = values.indexOf(info.value) + 1;
                    info.setValue(values.get(index >= values.size() ? 0 : index));
                    button.setMessage(func.apply(info.value));
                }, func);
            }
        }
        entries.put(key, info);
    }
    public static Class<?> getUnderlyingType(Field field) {
        Class<?> rawType = field.getType();
        if (field.getType() == List.class)
            rawType = (Class<?>) ((ParameterizedType) field.getGenericType()).getActualTypeArguments()[0];
        try { return (Class<?>) rawType.getField("TYPE").get(null); // Tries to get primitive types from non-primitives (e.g. Boolean -> boolean)
        } catch (NoSuchFieldException | IllegalAccessException ignored) { return rawType; }
    }

    private static Component getEnumTranslatableText(Object value, String modid, EntryInfo info) {
        if (value instanceof StringRepresentable option) return Component.translatable(option.getSerializedName());

        String translationKey = "%s.config.enum.%s.%s".formatted(modid, info.dataType.getSimpleName(), info.toTemporaryValue());
        return I18n.exists(translationKey) ? Component.translatable(translationKey) : Component.literal(info.toTemporaryValue());
    }

    private static void textField(EntryInfo info, Function<String,Number> f, Pattern pattern, double min, double max, boolean cast) {
        boolean isNumber = pattern != null;
        info.function = (BiFunction<EditBox, Button, Predicate<String>>) (t, b) -> s -> {
            s = s.trim();
            if (!(s.isEmpty() || !isNumber || pattern.matcher(s).matches()) ||
                    (info.dataType == Identifier.class && Identifier.tryParse(s) == null)) return false;

            Number value = 0; boolean inLimits = false; info.error = null;
            if (!(isNumber && s.isEmpty()) && !s.equals("-") && !s.equals(".")) {
                try { value = f.apply(s); } catch(NumberFormatException e){ return false; }
                inLimits = value.doubleValue() >= min && value.doubleValue() <= max;
                info.error = inLimits? null : Component.literal(value.doubleValue() < min ?
                        "§cMinimum " + (isNumber? "value" : "length") + (cast? " is " + (int)min : " is " + min) :
                        "§cMaximum " + (isNumber? "value" : "length") + (cast? " is " + (int)max : " is " + max)).withStyle(ChatFormatting.RED);
                t.setTooltip(info.getTooltip(true));
            }

            info.tempValue = s;
            t.setTextColor(inLimits? 0xFFFFFFFF : 0xFFFF7777);
            info.inLimits = inLimits;
            b.active = entries.values().stream().allMatch(e -> e.inLimits);

            if (inLimits) {
                if (info.dataType == Identifier.class) info.setValue(Identifier.tryParse(s));
                else info.setValue(isNumber ? value : s);
            }

            if (info.entry.isColor()) {
                if (!s.contains("#")) s = '#' + s;
                if (!HEXADECIMAL_ONLY.matcher(s).matches()) return false;
                try { info.actionButton.setMessage(Component.literal("⬛").setStyle(Style.EMPTY.withColor(Color.decode(info.tempValue).getRGB())));
                } catch (Exception ignored) {}
            }
            return true;
        };
    }

    public static TinyConfig getClass(String modid) {
        try { return configClass.get(modid).getDeclaredConstructor().newInstance(); } catch (Exception e) {throw new RuntimeException(e);}
    }
    public static void write(String modid) { getClass(modid).writeChanges(modid); }

    public void writeChanges(String modid) {
        try { if (!Files.exists(path = FabricLoader.getInstance().getConfigDir().resolve(modid + ".json"))) Files.createFile(path);
            Files.write(path, gson.toJson(getClass(modid)).getBytes());
        } catch (Exception e) { e.fillInStackTrace(); }
    }

    public void onTabInit(String tabName, MidnightConfigListWidget list, MidnightConfigScreen screen) {}

    @Environment(EnvType.CLIENT)
    public static Screen getScreen(Screen parent, String modid) {
        return new MidnightConfigScreen(parent, modid);
    }
    @Environment(EnvType.CLIENT)
    public static class MidnightConfigScreen extends Screen {
        protected MidnightConfigScreen(Screen parent, String modid) {
            super(Component.translatable(modid + ".config." + "title"));
            this.parent = parent; this.modid = modid;
            this.translationPrefix = modid + ".config.";
            this.instance = TinyConfig.getClass(modid);
            loadValuesFromJson(modid);
            entries.values().forEach(info -> {
                if (info.modid.equals(modid)) {
                    String tabId = info.entry != null ? info.entry.category() : info.comment.category();
                    String name = translationPrefix + "category." + tabId;
                    if (!I18n.exists(name) && tabId.equals("default"))
                        name = translationPrefix + "title";
                    if (!tabs.containsKey(name)) {
                        Tab tab = new GridLayoutTab(Component.translatable(name));
                        info.tab = tab; tabs.put(name, tab);
                    } else info.tab = tabs.get(name);
                }
            });
            tabNavigation = TabNavigationBar.builder(tabManager, this.width).addTabs(tabs.values().toArray(new Tab[0])).build();
            tabNavigation.selectTab(0, false);
            tabNavigation.arrangeElements();
            prevTab = tabManager.getCurrentTab();
        }
        public TinyConfig instance;
        public final String translationPrefix, modid;
        public final Screen parent;
        public MidnightConfigListWidget list;
        public TabManager tabManager = new TabManager(a -> {}, a -> {});
        public Map<String, Tab> tabs = new HashMap<>();
        public Tab prevTab;
        public TabNavigationBar tabNavigation;
        public Button done;
        public double scrollProgress = 0d;

        // Real Time config update //
        @Override
        public void tick() {
            super.tick();
            if (prevTab != null && prevTab != tabManager.getCurrentTab()) {
                prevTab = tabManager.getCurrentTab();
                updateList(); list.setScrollAmount(0);
            }
            scrollProgress = list.getScrollAmount();
            for (EntryInfo info : entries.values()) info.updateFieldValue();
            updateButtons();
            if (reloadScreen) { updateList(); reloadScreen = false; }
        }
        public void updateButtons() {
            if (this.list != null) {
                for (ButtonEntry entry : this.list.children()) {
                    if (entry.buttons != null && entry.buttons.size() > 1 && entry.info.field != null) {
                        AbstractWidget widget = entry.buttons.get(0);
                        if (widget.isFocused() || widget.isHovered()) widget.setTooltip(entry.info.getTooltip(true));
                        if (entry.buttons.get(1) instanceof Button button)
                            button.active = !Objects.equals(String.valueOf(entry.info.value), String.valueOf(entry.info.defaultValue)) && entry.info.conditionsMet;
                    }}}}
        @Override
        public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
            if (this.tabNavigation.keyPressed(keyCode, scanCode, modifiers)) return true;
            return super.keyPressed(keyCode, scanCode, modifiers);
        }
        @Override
        public void onClose() {
            loadValuesFromJson(modid); cleanup();
            Objects.requireNonNull(minecraft).setScreen(parent);
        }
        private void cleanup() {
            entries.values().forEach(info -> {
                info.error = null; info.value = null; info.tempValue = null; info.actionButton = null; info.listIndex = 0; info.tab = null; info.inLimits = true;
            });
        }
        @Override
        public void init() {
            super.init();
            tabNavigation.setWidth(this.width);
            tabNavigation.arrangeElements();
            if (tabs.size() > 1)
                this.addRenderableWidget(tabNavigation);

            this.addRenderableWidget(Button.builder(CommonComponents.GUI_CANCEL, button -> this.onClose()).bounds(this.width / 2 - 154, this.height - 26, 150, 20).build());
            done = this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, (button) -> {
                for (EntryInfo info : TinyConfig.entries.values())
                    if (info.modid.equals(modid))
                        info.updateFieldValue();
                TinyConfig.write(modid);
                onClose();
            }).bounds(this.width / 2 + 4, this.height - 26, 150, 20).build());

            this.list = new MidnightConfigListWidget(this.minecraft, this.width, this.height - 57, 24, 25);
            this.addWidget(this.list);
            updateList();
            if (tabs.size() > 1)
                list.renderHeaderSeparator = false;
        }
        public void updateList() {
            this.list.clear(); fillList();
        }
        public void fillList() {
            instance.onTabInit(prevTab.getTabTitle().getContents() instanceof TranslatableContents translatable ? translatable.getKey().replace("%s.config.category.".formatted(modid), "") : prevTab.getTabTitle().toString(), list, this);
            for (EntryInfo info : entries.values()) {
                info.updateConditions();
                if (!info.conditionsMet) {
                    boolean visibleButLocked = false;
                    for (Condition condition : info.conditions) {
                        visibleButLocked |= condition.visibleButLocked();
                    }
                    if (!visibleButLocked) continue;
                }
                if (info.modid.equals(modid) && (info.tab == null || info.tab == tabManager.getCurrentTab())) {
                    Component name = Objects.requireNonNullElseGet(info.name, () -> Component.translatable(translationPrefix + info.fieldName));
                    Button resetButton = Button.builder(Component.translatable("controls.reset"), (button -> {
                        info.value = info.defaultValue; info.listIndex = 0;
                        info.tempValue = info.toTemporaryValue();
                        updateList();
                    })).bounds(width - 205 + 150 + 25, 0, 20, 20).build();

                    if (info.function != null) {
                        AbstractWidget widget;
                        Entry e = info.entry;
                        if (info.function instanceof Map.Entry) { // Enums & booleans
                            var values = (Map.Entry<Button.OnPress, Function<Object, Component>>) info.function;
                            if (info.dataType.isEnum()) {
                                values.setValue(value -> getEnumTranslatableText(value, modid, info));
                            }
                            widget = Button.builder(values.getValue().apply(info.value), values.getKey()).bounds(width - 185, 0, 150, 20).tooltip(info.getTooltip(true)).build();
                        } else if (e.isSlider())
                            widget = new MidnightSliderWidget(width - 185, 0, 150, 20, Component.nullToEmpty(info.tempValue), (Double.parseDouble(info.tempValue) - e.min()) / (e.max() - e.min()), info);
                        else widget = new EditBox(font, width - 185, 0, 150, 20, Component.empty());
                        if (widget instanceof EditBox textField) {
                            textField.setMaxLength(e.width()); textField.setValue(info.tempValue);
                            Predicate<String> processor = ((BiFunction<EditBox, Button, Predicate<String>>) info.function).apply(textField, done);
                            textField.setFilter(processor);
                        }
                        widget.setTooltip(info.getTooltip(true));

                        Button cycleButton = null;
                        if (info.field.getType() == List.class) {
                            cycleButton = Button.builder(Component.literal(String.valueOf(info.listIndex)).withStyle(ChatFormatting.GOLD), (button -> {
                                var values = (List<?>) info.value;
                                values.remove("");
                                info.listIndex = info.listIndex + 1;
                                if (info.listIndex > values.size()) info.listIndex = 0;
                                info.tempValue = info.toTemporaryValue();
                                if (info.listIndex == values.size()) info.tempValue = "";
                                updateList();
                            })).bounds(width - 185, 0, 20, 20).build();
                        }
                        if (e.isColor()) {
                            Button colorButton = Button.builder(Component.literal("⬛"),
                                    button -> new Thread(() -> {
                                        Color newColor = JColorChooser.showDialog(null, Component.translatable("untitledduckmod.config.colorChooser.title").getString(), Color.decode(!Objects.equals(info.tempValue, "") ? info.tempValue : "#FFFFFF"));
                                        if (newColor != null) {
                                            info.setValue("#" + Integer.toHexString(newColor.getRGB()).substring(2));
                                            updateList();
                                        }
                                    }).start()
                            ).bounds(width - 185, 0, 20, 20).build();
                            try { colorButton.setMessage(Component.literal("⬛").setStyle(Style.EMPTY.withColor(Color.decode(info.tempValue).getRGB())));
                            } catch (Exception ignored) {}
                            info.actionButton = colorButton;
                        } else if (e.selectionMode() > -1) {
                            Button explorerButton = Button.builder(Component.empty(),
                                    button -> new Thread(() -> {
                                        JFileChooser fileChooser = new JFileChooser(info.tempValue);
                                        fileChooser.setFileSelectionMode(e.selectionMode()); fileChooser.setDialogType(e.fileChooserType());
                                        fileChooser.setDialogTitle(Component.translatable(translationPrefix + info.fieldName + ".fileChooser").getString());
                                        if ((e.selectionMode() == JFileChooser.FILES_ONLY || e.selectionMode() == JFileChooser.FILES_AND_DIRECTORIES) && Arrays.stream(e.fileExtensions()).noneMatch("*"::equals))
                                            fileChooser.setFileFilter(new FileNameExtensionFilter(
                                                    Component.translatable(translationPrefix + info.fieldName + ".fileFilter").getString(), e.fileExtensions()));
                                        if (fileChooser.showDialog(null, null) == JFileChooser.APPROVE_OPTION) {
                                            info.setValue(fileChooser.getSelectedFile().getAbsolutePath());
                                            updateList();
                                        }
                                    }).start()
                            ).bounds(width - 185, 0, 20, 20).build();
                            info.actionButton = explorerButton;
                        }
                        List<AbstractWidget> widgets = Lists.newArrayList(widget, resetButton);
                        if (info.actionButton != null) {
                            if (Util.getPlatform() == Util.OS.OSX) info.actionButton.active = false;
                            widget.setWidth(widget.getWidth() - 22); widget.setX(widget.getX() + 22);
                            widgets.add(info.actionButton);
                        } if (cycleButton != null) {
                            if (info.actionButton != null) info.actionButton.setX(info.actionButton.getX() + 22);
                            widget.setWidth(widget.getWidth() - 22); widget.setX(widget.getX() + 22);
                            widgets.add(cycleButton);
                        }
                        if (!info.conditionsMet) widgets.forEach(w -> w.active = false);
                        this.list.addButton(widgets, name, info);
                    } else this.list.addButton(List.of(), name, info);
                } list.setScrollAmount(scrollProgress);
                updateButtons();
            }
        }
        @Override
        public void render(GuiGraphics context, int mouseX, int mouseY, float delta) {
            super.render(context, mouseX, mouseY, delta);
            this.list.render(context, mouseX, mouseY, delta);
            if (tabs.size() < 2) context.drawCenteredString(font, title, width / 2, 10, 0xFFFFFFFF);
        }
    }
    @Environment(EnvType.CLIENT)
    public static class MidnightConfigListWidget extends ContainerObjectSelectionList<ButtonEntry> {
        public boolean renderHeaderSeparator = true;
        public  MidnightConfigListWidget(Minecraft client, int width, int height, int y, int itemHeight) { super(client, width, height, y, itemHeight, 0); }
        @Override public int getScrollbarPosition() { return this.width -7; }
        public void addButton(List<AbstractWidget> buttons, Component text, EntryInfo info) { this.addEntry(new ButtonEntry(buttons, text, info)); }
        public void clear() { this.clearEntries(); }
        @Override public int getRowWidth() { return 10000; }
    }
    public static class ButtonEntry extends ContainerObjectSelectionList.Entry<ButtonEntry> {
        private static final Font textRenderer = Minecraft.getInstance().font;
        public final Component text;
        public final List<AbstractWidget> buttons;
        public final EntryInfo info;
        public boolean centered = false;
        public MultiLineTextWidget title;

        public ButtonEntry(List<AbstractWidget> buttons, Component text, EntryInfo info) {
            this.buttons = buttons; this.text = text; this.info = info;
            if (info != null && info.comment != null) this.centered = info.comment.centered();
            int scaledWidth = Minecraft.getInstance().getWindow().getGuiScaledWidth();

            if (text != null && (!text.getString().contains("spacer") || !buttons.isEmpty())) {
                title = new MultiLineTextWidget(12, 0, text.copy(), textRenderer).setCentered(centered);
                if (info != null)
                    title.setTooltip(info.getTooltip(false));
                title.setMaxWidth(!buttons.isEmpty() ? buttons.get(buttons.size() > 2 ? buttons.size() - 1 : 0).getX() - 16 : scaledWidth - 24);
                if (centered) title.setX(scaledWidth / 2 - (title.getWidth() / 2));
            }
        }

        public void render(GuiGraphics context, int index, int top, int left, int width, int height, int mouseX, int mouseY, boolean hovered, float tickDelta) {
            buttons.forEach(b -> {
                b.setY(top);
                b.render(context, mouseX, mouseY, tickDelta);
            });
            if (title != null) {
                title.setY(top + 5);
                title.render(context, mouseX, mouseY, tickDelta);

                if (info.entry != null && !this.buttons.isEmpty() && this.buttons.get(0) != null) {
                    AbstractWidget widget = this.buttons.get(0);
                    int idMode = this.info.entry.idMode();
                    if (idMode != -1) context.renderItem(idMode == 0 ?
                                    BuiltInRegistries.ITEM.get(Identifier.tryParse(this.info.tempValue)).getDefaultInstance()
                                    : BuiltInRegistries.BLOCK.get(Identifier.tryParse(this.info.tempValue)).asItem().getDefaultInstance(),
                            widget.getX() + widget.getWidth() - 18, top + 2);
                }
            }
        }


        @Override
        public boolean mouseClicked(double mouseX, double mouseY, int button) {
            if (this.info != null && this.info.comment != null && !this.info.comment.url().isBlank())
                ConfirmLinkScreen.confirmLinkNow(this.info.comment.url(), Minecraft.getInstance().screen, true);
            return super.mouseClicked(mouseX, mouseY, button);
        }

        public List<? extends GuiEventListener> children() {
            return Lists.newArrayList(buttons);
        }

        public List<? extends NarratableEntry> narratables() {
            return Lists.newArrayList(buttons);
        }
    }
    public static class MidnightSliderWidget extends AbstractSliderButton {
        private final EntryInfo info; private final Entry e;
        public MidnightSliderWidget(int x, int y, int width, int height, Component text, double value, EntryInfo info) {
            super(x, y, width, height, text, value);
            this.e = info.entry;
            this.info = info;
        }

        @Override
        public void updateMessage() { this.setMessage(Component.nullToEmpty(info.tempValue)); }

        @Override
        public void applyValue() {
            if (info.dataType == int.class) info.setValue(((Number) (e.min() + value * (e.max() - e.min()))).intValue());
            else if (info.dataType == double.class) info.setValue(Math.round((e.min() + value * (e.max() - e.min())) * (double) e.precision()) / (double) e.precision());
            else if (info.dataType == float.class) info.setValue(Math.round((e.min() + value * (e.max() - e.min())) * (float) e.precision()) / (float) e.precision());
        }
    }
    public static class NonEntryExclusionStrategy implements ExclusionStrategy {
        public boolean shouldSkipClass(Class<?> clazz) { return false; }
        public boolean shouldSkipField(FieldAttributes fieldAttributes) { return fieldAttributes.getAnnotation(Entry.class) == null; }
    }

    // 
// Entry Annotation<br>
// - <b>width</b>: The maximum character length of the {@link String}, {@link Identifier} or String/Identifier {@link List<>} field<br>
// - <b>min</b>: The minimum value of the <code>int</code>, <code>float</code> or <code>double</code> field<br>
// - <b>max</b>: The maximum value of the <code>int</code>, <code>float</code> or <code>double</code> field<br>
// - <b>name</b>: Will be used instead of the default translation key, if not empty<br>
// - <b>selectionMode</b>: The selection mode of the file picker button for {@link String} fields,
//   -1 for none, {@link JFileChooser#FILES_ONLY} for files, {@link JFileChooser#DIRECTORIES_ONLY} for directories,
//   {@link JFileChooser#FILES_AND_DIRECTORIES} for both (default: -1). Remember to set the translation key
//   <code>[modid].config.[fieldName].fileChooser.title</code> for the file picker dialog title<br>
// - <b>fileChooserType</b>: The type of the file picker button for {@link String} fields,
// can be {@link JFileChooser#OPEN_DIALOG} or {@link JFileChooser#SAVE_DIALOG} (default: {@link JFileChooser#OPEN_DIALOG}).
// Remember to set the translation key <code>[modid].config.[fieldName].fileFilter.description</code> for the file filter description
// if <code>"*"</code> is not used as file extension<br>
// - <b>fileExtensions</b>: The file extensions for the file picker button for {@link String} fields (default: <code>{"*"}</code>),
//  only works if selectionMode is {@link JFileChooser#FILES_ONLY} or {@link JFileChooser#FILES_AND_DIRECTORIES}<br>
// - <b>isColor</b>: If the field is a hexadecimal color code (default: false)<br>
// - <b>isSlider</b>: If the field is a slider (default: false)<br>
// - <b>precision</b>: The precision of the <code>float</code> or <code>double</code> field (default: 100)<br>
// - <b>category</b>: The category of the field in the config screen (default: "default")<br>
// 
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.FIELD)
    public @interface Entry {
        int width() default 400;
        double min() default Double.MIN_NORMAL;
        double max() default Double.MAX_VALUE;
        String name() default "";
        int selectionMode() default -1;        // -1 for none, 0 for file, 1 for directory, 2 for both
        int fileChooserType() default JFileChooser.OPEN_DIALOG;
        String[] fileExtensions() default {"*"};
        int idMode() default -1;               // -1 for none, 0 for item, 1 for block
        boolean isColor() default false;
        boolean isSlider() default false;
        int precision() default 100;
        String category() default "default";
        @Deprecated String requiredMod() default "";
    }

    @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.FIELD) public @interface Client {}

    // 
// Hides the entry in config screens, but still makes it accessible through the command {@code /config MOD_ID ENTRY} and directly editing the config file.
//
    @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.FIELD) public @interface Server {}

    // 
// Hides the entry entirely.
// Accessible only through directly editing the config file.
// Perfect for saving persistent internal data.
//
    @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.FIELD) public @interface Hidden {}

    // 
// Comment Annotation<br>
// - <b>{@link Comment#centered()}</b>: If the comment should be centered<br>
// - <b>{@link Comment#category()}</b>: The category of the comment in the config screen<br>
// - <b>{@link Comment#name()}</b>: Will be used instead of the default translation key, if not empty<br>
// - <b>{@link Comment#url()}</b>: The url of the comment should link to in the config screen (none if left empty)<br>
// 
    @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.FIELD) public @interface Comment {
        boolean centered() default false;
        String category() default "default";
        String name() default "";
        String url() default "";
        @Deprecated String requiredMod() default "";
    }
    // 
// Condition Annotation<br>
// - <b>{@link Condition#requiredModId()}</b>: The id of a mod that is required to be loaded.<br>
// - <b>{@link Condition#requiredOption()}</b>: The {@link Field} which will be used to check the condition. Can also access options of other MidnightLib mods ("modid:optionName").<br>
// - <b>{@link Condition#requiredValue()}</b>: The value that {@link Condition#requiredOption()} should be set to for the condition to be met.<br>
// - <b>{@link Condition#visibleButLocked()}</b>: The behaviour to take when {@link Condition#requiredModId} is not loaded
//   or {@link Condition#requiredOption()} returns a value that is not {@link Condition#requiredValue()}.<br>
//   <code>true</code> – Option is visible, but not editable<br>
//   <code>false</code> – Option is completely hidden
//
    @Retention(RetentionPolicy.RUNTIME)
    @Repeatable(Conditions.class)
    @Target(ElementType.FIELD)
    public @interface Condition {
        String requiredModId() default "";
        String requiredOption() default "";
        String[] requiredValue() default {"true"};
        boolean visibleButLocked() default false;
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.FIELD)
    public @interface Conditions {
        Condition[] value();
    }
}

*///?}
//?}