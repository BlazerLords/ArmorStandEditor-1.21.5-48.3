/*
 * ArmorStandEditor: Bukkit plugin to allow editing armor stand attributes
 * Copyright (C) 2016-2023  RypoFalem
 *
 * GPLv2 or later
 */

package io.github.rypofalem.armorstandeditor.menu;


import io.github.rypofalem.armorstandeditor.ArmorStandEditorPlugin;
import io.github.rypofalem.armorstandeditor.Debug;
import io.github.rypofalem.armorstandeditor.PlayerEditor;


import org.bukkit.Bukkit;

import org.bukkit.Material;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;


public class Menu {
    private final Inventory menuInv;
    private final PlayerEditor pe;
    private static String name = "Armor Stand Editor Menu";
    private final Debug debug;

    public Menu(PlayerEditor pe) {
        this.pe = pe;
        this.debug = new Debug(pe.plugin);
        name = pe.plugin.getLang().getMessage("mainmenutitle", "menutitle");
        menuInv = Bukkit.createInventory(pe.getManager().getMenuHolder(), 54, name);
        fillInventory();
    }

    private void fillInventory() {

        menuInv.clear();

        ItemStack xAxis;
        ItemStack yAxis;
        ItemStack zAxis;
        ItemStack coarseAdj;
        ItemStack fineAdj;
        ItemStack rotate;
        ItemStack headPos;
        ItemStack rightArmPos;
        ItemStack bodyPos;
        ItemStack leftArmPos;
        ItemStack reset;
        ItemStack showArms;
        ItemStack visibility;
        ItemStack size;
        ItemStack rightLegPos;
        ItemStack glowing;
        ItemStack leftLegPos;
        ItemStack plate;
        ItemStack help;
        ItemStack itemFrameVisible;
        ItemStack blankSlot;
        ItemStack presetItem;

        // Variables that need to be Initialized
        ItemStack place;
        ItemStack equipment;
        ItemStack disableSlots;
        ItemStack gravity;
        ItemStack playerHead;
        ItemStack toggleVulnerabilty;

        // Slots with No Value
        blankSlot = createIcon(new ItemStack(Material.BLACK_STAINED_GLASS_PANE, 1),
                "blankslot", "");

        // Axis - X, Y, Z for Movement
        xAxis = createIcon(new ItemStack(Material.RED_CONCRETE, 1),
                "xaxis", "axis x");

        yAxis = createIcon(new ItemStack(Material.GREEN_CONCRETE, 1),
                "yaxis", "axis y");

        zAxis = createIcon(new ItemStack(Material.BLUE_CONCRETE, 1),
                "zaxis", "axis z");

        // Movement Speed
        coarseAdj = createIcon(new ItemStack(Material.SUGAR, 1),
                "coarseadj", "adj coarse");

        fineAdj = createIcon(new ItemStack(Material.REDSTONE, 1),
                "fineadj", "adj fine");

        // Reset Changes
        reset = createIcon(new ItemStack(Material.WATER_BUCKET),
                "reset", "mode reset");

        // Which Part to Move
        headPos = createIcon(new ItemStack(Material.IRON_HELMET),
                "head", "mode head");

        bodyPos = createIcon(new ItemStack(Material.IRON_CHESTPLATE),
                "body", "mode body");

        leftLegPos = createIcon(new ItemStack(Material.IRON_LEGGINGS),
                "leftleg", "mode leftleg");

        rightLegPos = createIcon(new ItemStack(Material.IRON_LEGGINGS),
                "rightleg", "mode rightleg");

        leftArmPos = createIcon(new ItemStack(Material.STICK),
                "leftarm", "mode leftarm");

        rightArmPos = createIcon(new ItemStack(Material.STICK),
                "rightarm", "mode rightarm");

        showArms = createIcon(new ItemStack(Material.STICK),
                "showarms", "mode showarms");

        presetItem = createIcon(new ItemStack(Material.BOOKSHELF), "presetmenu", "mode preset");

        // Visibility (potion)
        if (pe.getPlayer().hasPermission("asedit.togglearmorstandvisibility") ||
                pe.plugin.getArmorStandVisibility()) {
            visibility = new ItemStack(Material.POTION, 1);
            PotionMeta potionMeta = (PotionMeta) visibility.getItemMeta();
            PotionEffect effect = new PotionEffect(PotionEffectType.INVISIBILITY, 1, 0);
            if (potionMeta != null) {
                potionMeta.addCustomEffect(effect, true);
                visibility.setItemMeta(potionMeta);
            }
            createIcon(visibility, "invisible", "mode invisible");
        } else {
            visibility = blankSlot;
        }

        // Item frame visibility
        if (pe.getPlayer().hasPermission("asedit.toggleitemframevisibility") ||
                pe.plugin.getItemFrameVisibility()) {
            itemFrameVisible = new ItemStack(Material.ITEM_FRAME, 1);
            createIcon(itemFrameVisible, "itemframevisible", "mode itemframe");
        } else {
            itemFrameVisible = blankSlot;
        }

        // Invulnerability toggle
        if (pe.getPlayer().hasPermission("asedit.toggleInvulnerability")) {
            toggleVulnerabilty = createIcon(new ItemStack(Material.TOTEM_OF_UNDYING, 1),
                    "vulnerability", "mode vulnerability");
        } else {
            toggleVulnerabilty = blankSlot;
        }

        // Size toggle
        if (pe.getPlayer().hasPermission("asedit.togglesize")) {
            size = createIcon(new ItemStack(Material.PUFFERFISH, 1),
                    "size", "mode size");
        } else {
            size = blankSlot;
        }

        // Disable slots
        if (pe.getPlayer().hasPermission("asedit.disableslots")) {
            disableSlots = createIcon(new ItemStack(Material.BARRIER), "disableslots", "mode disableslots");
        } else {
            disableSlots = blankSlot;
        }

        // Gravity toggle
        if (pe.getPlayer().hasPermission("asedit.togglegravity")) {
            gravity = createIcon(new ItemStack(Material.SAND), "gravity", "mode gravity");
        } else {
            gravity = blankSlot;
        }

        // Base plate
        if (pe.getPlayer().hasPermission("asedit.togglebaseplate")) {
            plate = createIcon(new ItemStack(Material.SMOOTH_STONE_SLAB, 1),
                    "baseplate", "mode baseplate");
        } else {
            plate = blankSlot;
        }

        // Placement / movement
        if (pe.getPlayer().hasPermission("asedit.movement")) {
            place = createIcon(new ItemStack(Material.RAIL, 1),
                    "placement", "mode placement");
        } else {
            place = blankSlot;
        }

        // Rotation
        if (pe.getPlayer().hasPermission("asedit.rotation")) {
            rotate = createIcon(new ItemStack(Material.COMPASS, 1),
                    "rotate", "mode rotate");
        } else {
            rotate = blankSlot;
        }

        // Equipment
        if (pe.getPlayer().hasPermission("asedit.equipment")) {
            equipment = createIcon(new ItemStack(Material.CHEST, 1),
                    "equipment", "mode equipment");
        } else {
            equipment = blankSlot;
        }

        // Player head menu entry
        if (pe.getPlayer().hasPermission("asedit.head") || pe.plugin.getallowedToRetrieveOwnPlayerHead()) {
            playerHead = createIcon(new ItemStack(Material.PLAYER_HEAD, 1),
                    "playerheadmenu",
                    "playerhead");
        } else {
            playerHead = blankSlot;
        }

        // Glow toggle
        if (pe.getPlayer().hasPermission("asedit.togglearmorstandglow")) {
            glowing = createIcon(new ItemStack(Material.GLOW_INK_SAC, 1),
                    "armorstandglow",
                    "mode armorstandglow");
        } else {
            glowing = blankSlot;
        }

        help = createIcon(new ItemStack(Material.NETHER_STAR), "helpgui", "help");

// Раньше вы делали createIcon(...) и теряли мету головы.
// Теперь берём готовую голову и НЕ пропускаем через createIcon:

        // --- Support head (Blazerlords) ---
        ItemStack support = buildSupportHead();

        ItemStack[] items = {
                blankSlot, blankSlot, blankSlot, xAxis, yAxis, zAxis, blankSlot, blankSlot, help,
                itemFrameVisible, blankSlot, blankSlot, playerHead, headPos, reset, blankSlot, blankSlot, glowing,
                disableSlots, rotate, blankSlot, rightArmPos, bodyPos, leftArmPos, blankSlot, place, coarseAdj,
                presetItem, blankSlot, blankSlot, rightLegPos, equipment, leftLegPos, blankSlot, blankSlot, fineAdj,
                blankSlot, blankSlot, blankSlot, blankSlot, blankSlot, blankSlot, blankSlot, blankSlot, blankSlot,
                blankSlot, showArms, visibility, size, blankSlot, plate, toggleVulnerabilty, gravity, support
        };

        menuInv.setContents(items);
    }

    /**
     * Создаёт иконку головы игрока Blazerlords с заданным описанием,
     * без использования Paper-специфичных API.
     */
    private ItemStack buildSupportHead() {
        ItemStack skull = new ItemStack(Material.PLAYER_HEAD, 1);
        SkullMeta meta = (SkullMeta) skull.getItemMeta();
        if (meta == null) return skull;

        // 1) Пытаемся взять base64 из конфига (идеально для offline/пиратки)
        String b64 = ArmorStandEditorPlugin.instance().getConfig().getString("supportHeadTexture", null);
        if (b64 != null && !b64.isEmpty()) {
            applyBase64(meta, b64); // заливаем текстуру напрямую
        } else {
            // 2) Фоллбэк: просто оффлайн-ник (скин может не подтянуться на пиратке, зато без ошибок)
            meta.setOwningPlayer(Bukkit.getOfflinePlayer("Blazerlords"));
        }

        // Имя + описание
        meta.setDisplayName(org.bukkit.ChatColor.LIGHT_PURPLE + "Support");
        java.util.List<String> lore = new ArrayList<>();
        lore.add(org.bukkit.ChatColor.GREEN + "Thx for support BlazerLords " + org.bukkit.ChatColor.RED + "♥");
        meta.setLore(lore);

        // ВАЖНО: не передавать null в PDC
        meta.getPersistentDataContainer().set(
                ArmorStandEditorPlugin.instance().getIconKey(),
                PersistentDataType.STRING,
                "ase help"
        );
        meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        skull.setItemMeta(meta);
        return skull;
    }


    /** Вольём кастомную текстуру (base64) в голову через GameProfile; работает на Spigot/Paper любых версий */
    private void applyBase64(SkullMeta meta, String base64) {
        try {
            Class<?> gameProfileClass = Class.forName("com.mojang.authlib.GameProfile");
            Class<?> propertyClass     = Class.forName("com.mojang.authlib.properties.Property");

            Object profile = gameProfileClass
                    .getConstructor(java.util.UUID.class, String.class)
                    .newInstance(java.util.UUID.randomUUID(), "Blazerlords");

            Object props = gameProfileClass.getMethod("getProperties").invoke(profile);
            props.getClass().getMethod("put", String.class, propertyClass)
                    .invoke(props, "textures",
                            propertyClass.getConstructor(String.class, String.class)
                                    .newInstance("textures", base64));

            java.lang.reflect.Field f = meta.getClass().getDeclaredField("profile");
            f.setAccessible(true);
            f.set(meta, profile);
        } catch (Exception ignored) {
            // если что-то пойдёт не так — просто останемся без кастомной текстуры
        }
    }



    private ItemStack createIcon(ItemStack icon, String path, String command) {
        return createIcon(icon, path, command, null);
    }

    private ItemStack createIcon(ItemStack icon, String path, String command, String option) {
        ItemMeta meta = icon.getItemMeta();
        assert meta != null;
        meta.getPersistentDataContainer().set(ArmorStandEditorPlugin.instance().getIconKey(),
                PersistentDataType.STRING, "ase " + command);
        meta.setDisplayName(getIconName(path, option));
        ArrayList<String> loreList = new ArrayList<>();
        loreList.add(getIconDescription(path, option));
        meta.setLore(loreList);
        meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        icon.setItemMeta(meta);
        return icon;
    }

    private String getIconName(String path, String option) {
        return pe.plugin.getLang().getMessage(path, "iconname", option);
    }

    private String getIconDescription(String path, String option) {
        return pe.plugin.getLang().getMessage(path + ".description", "icondescription", option);
    }

    public void openMenu() {
        if (pe.getPlayer().hasPermission("asedit.basic")) {
            fillInventory();
            debug.log("Player '" + pe.getPlayer().getDisplayName() + "' has opened the Main ASE Menu");
            pe.getPlayer().openInventory(menuInv);
        }
    }

    public static String getName() {
        return name;
    }
}
