package com.example.myfabricmod.gui;

import eu.pb4.sgui.api.ClickType;
import eu.pb4.sgui.api.elements.GuiElementInterface;
import eu.pb4.sgui.api.gui.SimpleGui;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemLore;

import com.example.myfabricmod.managers.PlayerAbilityManager;
import com.example.myfabricmod.managers.PlayerAbilityManager.PlayerAbilityData;

/**
 * Magic Compass GUI with multiple pages
 */
public class MagicCompassGui extends SimpleGui {
	
	private int currentPage = 0;
	private static final int TOTAL_PAGES = 6;
	private static final String[] PAGE_TITLES = {
		"§5✨ Movement & Abilities",
		"§6🛡️ Protection",
		"§2⛏️ Mining & Building",
		"§e📦 Inventory",
		"§b🕐 Time & World",
		"§c⚔️ Combat & Visual"
	};
	
	public MagicCompassGui(ServerPlayer player) {
		super(MenuType.GENERIC_9x6, player, false);
		updateTitle();
		setupGui();
	}
	
	private void updateTitle() {
		this.setTitle(Component.literal(PAGE_TITLES[currentPage] + " §8(" + (currentPage + 1) + "/" + TOTAL_PAGES + ")"));
	}
	
	private void setupGui() {
		// Clear all slots
		for (int i = 0; i < 54; i++) {
			this.clearSlot(i);
		}
		
		PlayerAbilityData data = PlayerAbilityManager.getData(getPlayer().getUUID());
		
		// Setup page content based on current page
		switch (currentPage) {
			case 0: setupMovementPage(data); break;
			case 1: setupProtectionPage(data); break;
			case 2: setupMiningPage(data); break;
			case 3: setupInventoryPage(data); break;
			case 4: setupTimeWorldPage(data); break;
			case 5: setupCombatVisualPage(data); break;
		}
		
		// Navigation buttons
		if (currentPage > 0) {
			this.setSlot(45, createNavButton(Items.ARROW, "§e◀ Previous Page", "§7Go to page " + currentPage));
		} else {
			this.setSlot(45, createBorder());
		}
		
		if (currentPage < TOTAL_PAGES - 1) {
			this.setSlot(53, createNavButton(Items.ARROW, "§eNext Page ▶", "§7Go to page " + (currentPage + 2)));
		} else {
			this.setSlot(53, createBorder());
		}
		
		// Close button (center bottom)
		this.setSlot(49, createCloseButton());
		
		// Fill remaining bottom row with borders
		for (int i : new int[]{46, 47, 48, 50, 51, 52}) {
			this.setSlot(i, createBorder());
		}
	}
	
	private void setupMovementPage(PlayerAbilityData data) {
		this.setSlot(10, createToggleItem(Items.FEATHER, "§bFlight", data.flightEnabled,
			"§7Allows you to fly in survival", "§7Double-jump to start flying"));
		
		this.setSlot(11, createToggleItem(Items.SUGAR, "§fSpeed Boost", data.speedMultiplier > 1.0f,
			"§7Current: §e" + data.speedMultiplier + "x", "§7Click to cycle: 1x → 2x → 3x → 5x → 1x"));
		
		this.setSlot(12, createToggleItem(Items.RABBIT_FOOT, "§aJump Boost", data.jumpBoost > 0,
			"§7Current Level: §e" + data.jumpBoost, "§7Click to cycle: 0 → 1 → 2 → 3 → 5 → 0"));
		
		this.setSlot(13, createToggleItem(Items.SLIME_BALL, "§2No Fall Damage", data.noFallDamage,
			"§7Never take fall damage"));
		
		this.setSlot(14, createToggleItem(Items.HEART_OF_THE_SEA, "§9Water Breathing", data.waterBreathing,
			"§7Breathe underwater forever", "§7Never lose oxygen"));
		
		this.setSlot(15, createToggleItem(Items.GLOWSTONE_DUST, "§eNight Vision", data.nightVision,
			"§7See perfectly in darkness"));
		
		this.setSlot(16, createToggleItem(Items.GLASS, "§fInvisibility", data.invisibility,
			"§7Become invisible to mobs"));
	}
	
	private void setupProtectionPage(PlayerAbilityData data) {
		this.setSlot(10, createToggleItem(Items.GOLDEN_APPLE, "§6God Mode", data.godMode,
			"§7Complete invulnerability", "§7No damage from anything"));
		
		this.setSlot(11, createToggleItem(Items.FIRE_CHARGE, "§cFire Immunity", data.fireImmunity,
			"§7Immune to fire & lava damage"));
		
		this.setSlot(12, createToggleItem(Items.COOKED_BEEF, "§eHunger Lock", data.hungerLock,
			"§7Hunger bar stays full"));
		
		this.setSlot(13, createToggleItem(Items.POTION, "§dHealth Regen", data.healthRegen,
			"§7Rapid health regeneration"));
		
		this.setSlot(14, createToggleItem(Items.DIAMOND_CHESTPLATE, "§bArmor Durability Lock", data.armorDurability,
			"§7Armor never loses durability"));
		
		this.setSlot(15, createToggleItem(Items.MILK_BUCKET, "§fPotion Immunity", data.potionImmunity,
			"§7Immune to negative effects"));
	}
	
	private void setupMiningPage(PlayerAbilityData data) {
		this.setSlot(10, createToggleItem(Items.DIAMOND_PICKAXE, "§dInstant Break", data.instantBreak,
			"§7Break blocks instantly", "§7One-hit mining"));
		
		this.setSlot(11, createToggleItem(Items.DIAMOND_ORE, "§bVein Miner", data.veinMiner,
			"§7Break entire ore veins at once", "§7Works with all ores"));
		
		this.setSlot(12, createToggleItem(Items.OAK_LOG, "§6Tree Chopper", data.treeChopper,
			"§7Cut entire trees with one break"));
		
		this.setSlot(13, createToggleItem(Items.ENDER_PEARL, "§5Place Range Extender", data.placeRange > 0,
			"§7Current Range: §e+" + data.placeRange + " blocks", "§7Click to cycle: 0 → 3 → 5 → 10 → 0"));
		
		this.setSlot(14, createToggleItem(Items.WHEAT_SEEDS, "§aAuto Replant", data.autoReplant,
			"§7Automatically replant crops"));
		
		this.setSlot(15, createToggleItem(Items.CHEST, "§eKeep Inventory", data.keepInventory,
			"§7Never lose items on death"));
		
		this.setSlot(16, createToggleItem(Items.IRON_PICKAXE, "§7Infinite Durability", data.infiniteDurability,
			"§7Tools & armor never break"));
	}
	
	private void setupInventoryPage(PlayerAbilityData data) {
		this.setSlot(10, createToggleItem(Items.CRAFTING_TABLE, "§eCreative Menu", data.creativeMenu,
			"§7Access creative inventory"));
		
		this.setSlot(11, createToggleItem(Items.HOPPER, "§6Item Magnet", data.itemMagnet,
			"§7Attract items from distance", "§7Current Range: §e" + data.magnetRange + " blocks"));
	}
	
	private void setupTimeWorldPage(PlayerAbilityData data) {
		this.setSlot(10, createToggleItem(Items.CLOCK, "§eFreezeTime", data.freezeTime,
			"§7Stop day/night cycle"));
		
		this.setSlot(11, createToggleItem(Items.SUNFLOWER, "§6Always Day", data.alwaysDay,
			"§7Lock to daytime"));
		
		this.setSlot(12, createToggleItem(Items.BLUE_ORCHID, "§9Always Night", data.alwaysNight,
			"§7Lock to nighttime"));
		
		this.setSlot(13, createToggleItem(Items.LILY_PAD, "§bClear Weather", data.clearWeather,
			"§7Always clear skies"));
		
		this.setSlot(14, createActionItem(Items.RED_BED, "§cSet Home", 
			"§7Set your home location", "§7Click to save current position"));
		
		this.setSlot(15, createActionItem(Items.ENDER_EYE, "§5Teleport Home", 
			"§7Teleport to your home", "§7Must set home first"));
		
		this.setSlot(16, createToggleItem(Items.BEACON, "§eChunk Loader", data.chunkLoader,
			"§7Keep chunks loaded"));
		
		this.setSlot(19, createToggleItem(Items.ZOMBIE_HEAD, "§cPrevent Hostile Mobs", data.preventHostileMobs,
			"§7Stop hostile mob spawns"));
		
		this.setSlot(20, createToggleItem(Items.PIG_SPAWN_EGG, "§aPrevent Passive Mobs", data.preventPassiveMobs,
			"§7Stop passive mob spawns"));
		
		this.setSlot(21, createActionItem(Items.TNT, "§4Clear All Entities", 
			"§7Remove all dropped items", "§7and mobs nearby"));
	}
	
	private void setupCombatVisualPage(PlayerAbilityData data) {
		this.setSlot(10, createToggleItem(Items.NETHERITE_SWORD, "§4One-Hit Kill", data.oneHitKill,
			"§7Kill any mob instantly"));
		
		this.setSlot(11, createToggleItem(Items.PLAYER_HEAD, "§7Mobs Ignore You", data.mobsIgnorePlayer,
			"§7Mobs won't target you"));
		
		this.setSlot(12, createToggleItem(Items.PACKED_ICE, "§bFreeze Mobs", data.freezeMobs,
			"§7Stop all mob movement"));
		
		this.setSlot(13, createToggleItem(Items.TOTEM_OF_UNDYING, "§eAuto Totem", data.autoTotem,
			"§7Auto-equip totem when needed"));
		
		this.setSlot(14, createToggleItem(Items.BOW, "§6Range Boost", data.rangeMultiplier > 1.0f,
			"§7Current: §e" + data.rangeMultiplier + "x", "§7Click to cycle: 1x → 2x → 3x → 5x → 1x"));
		
		this.setSlot(19, createToggleItem(Items.TORCH, "§eFullbright", data.fullbright,
			"§7Maximum brightness everywhere"));
		
		this.setSlot(20, createToggleItem(Items.ENDER_EYE, "§5Entity ESP", data.entityESP,
			"§7Highlight entities through walls", "§c[Client-side features limited]"));
		
		this.setSlot(21, createToggleItem(Items.EMERALD_ORE, "§aOre Highlighter", data.oreHighlight,
			"§7Highlight ores through walls", "§c[Client-side features limited]"));
		
		this.setSlot(22, createToggleItem(Items.MAP, "§bShow Coordinates", data.showCoords,
			"§7Display XYZ in action bar"));
	}
	
	
	private ItemStack createToggleItem(net.minecraft.world.item.Item item, String name, boolean enabled, String... lore) {
		ItemStack stack = new ItemStack(item);
		
		String status = enabled ? "§a§l[ON]" : "§c§l[OFF]";
		stack.set(net.minecraft.core.component.DataComponents.CUSTOM_NAME, 
			Component.literal(name + " " + status));
		
		java.util.List<Component> loreList = new java.util.ArrayList<>();
		for (String line : lore) {
			loreList.add(Component.literal(line));
		}
		loreList.add(Component.literal(""));
		loreList.add(Component.literal((enabled ? "§7Click to §c§lDISABLE" : "§7Click to §a§lENABLE")));
		
		stack.set(net.minecraft.core.component.DataComponents.LORE, new ItemLore(loreList));
		
		if (enabled) {
			stack.set(net.minecraft.core.component.DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
		}
		
		return stack;
	}
	
	private ItemStack createActionItem(net.minecraft.world.item.Item item, String name, String... lore) {
		ItemStack stack = new ItemStack(item);
		stack.set(net.minecraft.core.component.DataComponents.CUSTOM_NAME, Component.literal(name));
		
		java.util.List<Component> loreList = new java.util.ArrayList<>();
		for (String line : lore) {
			loreList.add(Component.literal(line));
		}
		
		stack.set(net.minecraft.core.component.DataComponents.LORE, new ItemLore(loreList));
		return stack;
	}
	
	private ItemStack createNavButton(net.minecraft.world.item.Item item, String name, String lore) {
		ItemStack stack = new ItemStack(item);
		stack.set(net.minecraft.core.component.DataComponents.CUSTOM_NAME, Component.literal(name));
		stack.set(net.minecraft.core.component.DataComponents.LORE, 
			new ItemLore(java.util.List.of(Component.literal(lore))));
		return stack;
	}
	
	private ItemStack createBorder() {
		ItemStack border = new ItemStack(Items.GRAY_STAINED_GLASS_PANE);
		border.set(net.minecraft.core.component.DataComponents.CUSTOM_NAME, Component.literal(" "));
		return border;
	}
	
	private ItemStack createCloseButton() {
		ItemStack stack = new ItemStack(Items.BARRIER);
		stack.set(net.minecraft.core.component.DataComponents.CUSTOM_NAME, 
			Component.literal("§c§lClose"));
		stack.set(net.minecraft.core.component.DataComponents.LORE, 
			new ItemLore(java.util.List.of(Component.literal("§7Click to close this menu"))));
		return stack;
	}
	
	@Override
	public boolean onClick(int index, ClickType type, net.minecraft.world.inventory.ClickType action, GuiElementInterface element) {
		if (index < 0) return false;
		
		ServerPlayer player = (ServerPlayer) getPlayer();
		PlayerAbilityData data = PlayerAbilityManager.getData(player.getUUID());
		
		// Navigation
		if (index == 45 && currentPage > 0) {
			currentPage--;
			updateTitle();
			setupGui();
			return true;
		}
		if (index == 53 && currentPage < TOTAL_PAGES - 1) {
			currentPage++;
			updateTitle();
			setupGui();
			return true;
		}
		if (index == 49) {
			this.close();
			return true;
		}
		
		// Page 0: Movement & Abilities
		if (currentPage == 0) {
			switch (index) {
				case 10: // Flight
					PlayerAbilityManager.toggleFlight(player);
					player.sendSystemMessage(Component.literal("§5✨ Flight " + (data.flightEnabled ? "§aenabled" : "§cdisabled")));
					break;
				case 11: // Speed
					float[] speeds = {1.0f, 2.0f, 3.0f, 5.0f};
					int speedIndex = 0;
					for (int i = 0; i < speeds.length; i++) {
						if (data.speedMultiplier == speeds[i]) {
							speedIndex = (i + 1) % speeds.length;
							break;
						}
					}
					PlayerAbilityManager.setSpeed(player, speeds[speedIndex]);
					player.sendSystemMessage(Component.literal("§5✨ Speed set to §e" + speeds[speedIndex] + "x"));
					break;
				case 12: // Jump
					int[] jumps = {0, 1, 2, 3, 5};
					int jumpIndex = 0;
					for (int i = 0; i < jumps.length; i++) {
						if (data.jumpBoost == jumps[i]) {
							jumpIndex = (i + 1) % jumps.length;
							break;
						}
					}
					PlayerAbilityManager.setJumpBoost(player, jumps[jumpIndex]);
					player.sendSystemMessage(Component.literal("§5✨ Jump Boost set to §e" + jumps[jumpIndex]));
					break;
				case 13: // No Fall Damage
					PlayerAbilityManager.toggleNoFallDamage(player);
					player.sendSystemMessage(Component.literal("§5✨ No Fall Damage " + (data.noFallDamage ? "§aenabled" : "§cdisabled")));
					break;
				case 14: // Water Breathing
					PlayerAbilityManager.toggleWaterBreathing(player);
					player.sendSystemMessage(Component.literal("§5✨ Water Breathing " + (data.waterBreathing ? "§aenabled" : "§cdisabled")));
					break;
				case 15: // Night Vision
					PlayerAbilityManager.toggleNightVision(player);
					player.sendSystemMessage(Component.literal("§5✨ Night Vision " + (data.nightVision ? "§aenabled" : "§cdisabled")));
					break;
				case 16: // Invisibility
					PlayerAbilityManager.toggleInvisibility(player);
					player.sendSystemMessage(Component.literal("§5✨ Invisibility " + (data.invisibility ? "§aenabled" : "§cdisabled")));
					break;
			}
		}
		
		// Page 1: Protection
		else if (currentPage == 1) {
			switch (index) {
				case 10: // God Mode
					PlayerAbilityManager.toggleGodMode(player);
					player.sendSystemMessage(Component.literal("§5✨ God Mode " + (data.godMode ? "§aenabled" : "§cdisabled")));
					break;
				case 11: // Fire Immunity
					PlayerAbilityManager.toggleFireImmunity(player);
					player.sendSystemMessage(Component.literal("§5✨ Fire Immunity " + (data.fireImmunity ? "§aenabled" : "§cdisabled")));
					break;
				case 12: // Hunger Lock
					PlayerAbilityManager.toggleHungerLock(player);
					player.sendSystemMessage(Component.literal("§5✨ Hunger Lock " + (data.hungerLock ? "§aenabled" : "§cdisabled")));
					break;
				case 13: // Health Regen
					PlayerAbilityManager.toggleHealthRegen(player);
					player.sendSystemMessage(Component.literal("§5✨ Health Regen " + (data.healthRegen ? "§aenabled" : "§cdisabled")));
					break;
				case 14: // Armor Durability
					PlayerAbilityManager.toggleArmorDurability(player);
					player.sendSystemMessage(Component.literal("§5✨ Armor Durability Lock " + (data.armorDurability ? "§aenabled" : "§cdisabled")));
					break;
				case 15: // Potion Immunity
					PlayerAbilityManager.togglePotionImmunity(player);
					player.sendSystemMessage(Component.literal("§5✨ Potion Immunity " + (data.potionImmunity ? "§aenabled" : "§cdisabled")));
					break;
			}
		}
		
		// Page 2: Mining & Building
		else if (currentPage == 2) {
			switch (index) {
				case 10: // Instant Break
					PlayerAbilityManager.toggleInstantBreak(player);
					player.sendSystemMessage(Component.literal("§5✨ Instant Break " + (data.instantBreak ? "§aenabled" : "§cdisabled")));
					break;
				case 11: // Vein Miner
					PlayerAbilityManager.toggleVeinMiner(player);
					player.sendSystemMessage(Component.literal("§5✨ Vein Miner " + (data.veinMiner ? "§aenabled" : "§cdisabled")));
					break;
				case 12: // Tree Chopper
					PlayerAbilityManager.toggleTreeChopper(player);
					player.sendSystemMessage(Component.literal("§5✨ Tree Chopper " + (data.treeChopper ? "§aenabled" : "§cdisabled")));
					break;
				case 13: // Place Range
					int[] ranges = {0, 3, 5, 10};
					int rangeIndex = 0;
					for (int i = 0; i < ranges.length; i++) {
						if (data.placeRange == ranges[i]) {
							rangeIndex = (i + 1) % ranges.length;
							break;
						}
					}
					PlayerAbilityManager.setPlaceRange(player, ranges[rangeIndex]);
					player.sendSystemMessage(Component.literal("§5✨ Place Range set to §e+" + ranges[rangeIndex]));
					break;
				case 14: // Auto Replant
					PlayerAbilityManager.toggleAutoReplant(player);
					player.sendSystemMessage(Component.literal("§5✨ Auto Replant " + (data.autoReplant ? "§aenabled" : "§cdisabled")));
					break;
				case 15: // Keep Inventory
					PlayerAbilityManager.toggleKeepInventory(player);
					player.sendSystemMessage(Component.literal("§5✨ Keep Inventory " + (data.keepInventory ? "§aenabled" : "§cdisabled")));
					break;
				case 16: // Infinite Durability
					PlayerAbilityManager.toggleInfiniteDurability(player);
					player.sendSystemMessage(Component.literal("§5✨ Infinite Durability " + (data.infiniteDurability ? "§aenabled" : "§cdisabled")));
					break;
			}
		}
		
		// Page 3: Inventory
		else if (currentPage == 3) {
			switch (index) {
				case 10: // Creative Menu
					PlayerAbilityManager.toggleCreativeMenu(player);
					player.sendSystemMessage(Component.literal("§5✨ Creative Menu " + (data.creativeMenu ? "§aenabled" : "§cdisabled")));
					break;
				case 11: // Item Magnet
					PlayerAbilityManager.toggleItemMagnet(player);
					player.sendSystemMessage(Component.literal("§5✨ Item Magnet " + (data.itemMagnet ? "§aenabled" : "§cdisabled")));
					break;
			}
		}
		
		// Page 4: Time & World
		else if (currentPage == 4) {
			switch (index) {
				case 10: // Freeze Time
					PlayerAbilityManager.toggleFreezeTime(player);
					player.sendSystemMessage(Component.literal("§5✨ Freeze Time " + (data.freezeTime ? "§aenabled" : "§cdisabled")));
					break;
				case 11: // Always Day
					PlayerAbilityManager.toggleAlwaysDay(player);
					player.sendSystemMessage(Component.literal("§5✨ Always Day " + (data.alwaysDay ? "§aenabled" : "§cdisabled")));
					break;
				case 12: // Always Night
					PlayerAbilityManager.toggleAlwaysNight(player);
					player.sendSystemMessage(Component.literal("§5✨ Always Night " + (data.alwaysNight ? "§aenabled" : "§cdisabled")));
					break;
				case 13: // Clear Weather
					PlayerAbilityManager.toggleClearWeather(player);
					player.sendSystemMessage(Component.literal("§5✨ Clear Weather " + (data.clearWeather ? "§aenabled" : "§cdisabled")));
					break;
				case 14: // Set Home
					PlayerAbilityManager.setHome(player);
					player.sendSystemMessage(Component.literal("§5✨ Home set at §e" + player.blockPosition().toShortString()));
					setupGui();
					return true;
				case 15: // Teleport Home
					if (data.homePos != null) {
						player.teleportTo(data.homePos.getX() + 0.5, data.homePos.getY(), data.homePos.getZ() + 0.5);
						player.sendSystemMessage(Component.literal("§5✨ Teleported home!"));
					} else {
						player.sendSystemMessage(Component.literal("§c✗ No home set! Use 'Set Home' first."));
					}
					return true;
				case 16: // Chunk Loader
					PlayerAbilityManager.toggleChunkLoader(player);
					player.sendSystemMessage(Component.literal("§5✨ Chunk Loader " + (data.chunkLoader ? "§aenabled" : "§cdisabled")));
					break;
				case 19: // Prevent Hostile Mobs
					PlayerAbilityManager.togglePreventHostileMobs(player);
					player.sendSystemMessage(Component.literal("§5✨ Prevent Hostile Mobs " + (data.preventHostileMobs ? "§aenabled" : "§cdisabled")));
					break;
				case 20: // Prevent Passive Mobs
					PlayerAbilityManager.togglePreventPassiveMobs(player);
					player.sendSystemMessage(Component.literal("§5✨ Prevent Passive Mobs " + (data.preventPassiveMobs ? "§aenabled" : "§cdisabled")));
					break;
				case 21: // Clear Entities
					player.level().getAllEntities().forEach(entity -> {
						if (entity != player && entity.distanceTo(player) < 50) {
							if (!(entity instanceof ServerPlayer)) {
								entity.discard();
							}
						}
					});
					player.sendSystemMessage(Component.literal("§5✨ Cleared nearby entities!"));
					return true;
			}
		}
		
		// Page 5: Combat & Visual
		else if (currentPage == 5) {
			switch (index) {
				case 10: // One Hit Kill
					PlayerAbilityManager.toggleOneHitKill(player);
					player.sendSystemMessage(Component.literal("§5✨ One-Hit Kill " + (data.oneHitKill ? "§aenabled" : "§cdisabled")));
					break;
				case 11: // Mobs Ignore
					PlayerAbilityManager.toggleMobsIgnore(player);
					player.sendSystemMessage(Component.literal("§5✨ Mobs Ignore " + (data.mobsIgnorePlayer ? "§aenabled" : "§cdisabled")));
					break;
				case 12: // Freeze Mobs
					PlayerAbilityManager.toggleFreezeMobs(player);
					player.sendSystemMessage(Component.literal("§5✨ Freeze Mobs " + (data.freezeMobs ? "§aenabled" : "§cdisabled")));
					break;
				case 13: // Auto Totem
					PlayerAbilityManager.toggleAutoTotem(player);
					player.sendSystemMessage(Component.literal("§5✨ Auto Totem " + (data.autoTotem ? "§aenabled" : "§cdisabled")));
					break;
				case 14: // Range Boost
					float[] rangeMultipliers = {1.0f, 2.0f, 3.0f, 5.0f};
					int rangeIdx = 0;
					for (int i = 0; i < rangeMultipliers.length; i++) {
						if (data.rangeMultiplier == rangeMultipliers[i]) {
							rangeIdx = (i + 1) % rangeMultipliers.length;
							break;
						}
					}
					PlayerAbilityManager.setRangeMultiplier(player, rangeMultipliers[rangeIdx]);
					player.sendSystemMessage(Component.literal("§5✨ Range Boost set to §e" + rangeMultipliers[rangeIdx] + "x"));
					break;
				case 19: // Fullbright
					PlayerAbilityManager.toggleFullbright(player);
					player.sendSystemMessage(Component.literal("§5✨ Fullbright " + (data.fullbright ? "§aenabled" : "§cdisabled")));
					break;
				case 20: // Entity ESP
					PlayerAbilityManager.toggleEntityESP(player);
					player.sendSystemMessage(Component.literal("§5✨ Entity ESP " + (data.entityESP ? "§aenabled §7(limited)" : "§cdisabled")));
					break;
				case 21: // Ore Highlight
					PlayerAbilityManager.toggleOreHighlight(player);
					player.sendSystemMessage(Component.literal("§5✨ Ore Highlighter " + (data.oreHighlight ? "§aenabled §7(limited)" : "§cdisabled")));
					break;
				case 22: // Show Coords
					PlayerAbilityManager.toggleShowCoords(player);
					player.sendSystemMessage(Component.literal("§5✨ Show Coordinates " + (data.showCoords ? "§aenabled" : "§cdisabled")));
					break;
			}
		}
		
		setupGui();
		return true;
	}
}
