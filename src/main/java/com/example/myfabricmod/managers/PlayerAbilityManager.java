package com.example.myfabricmod.managers;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.level.Level;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Manages player data and abilities for the Magic Compass mod
 */
public class PlayerAbilityManager {
	private static final Map<UUID, PlayerAbilityData> playerData = new HashMap<>();
	
	public static class PlayerAbilityData {
		// Movement & Abilities
		public boolean flightEnabled = false;
		public float speedMultiplier = 1.0f;
		public int jumpBoost = 0;
		public boolean noFallDamage = false;
		public boolean waterBreathing = false;
		public boolean nightVision = false;
		public boolean invisibility = false;
		
		// Protection
		public boolean godMode = false;
		public boolean fireImmunity = false;
		public boolean hungerLock = false;
		public boolean healthRegen = false;
		public boolean armorDurability = false;
		public boolean potionImmunity = false;
		
		// Mining & Building
		public boolean instantBreak = false;
		public boolean veinMiner = false;
		public boolean treeChopper = false;
		public int placeRange = 0; // 0 = normal, 1-10 = extended
		public boolean autoReplant = false;
		public boolean keepInventory = false;
		
		// Inventory
		public boolean creativeMenu = false;
		public boolean infiniteDurability = false;
		public boolean itemMagnet = false;
		public int magnetRange = 5;
		
		// Time & Weather
		public boolean freezeTime = false;
		public boolean alwaysDay = false;
		public boolean alwaysNight = false;
		public boolean clearWeather = false;
		
		// Teleport & World
		public BlockPos homePos = null;
		public Level homeDimension = null;
		public List<Waypoint> waypoints = new ArrayList<>();
		public boolean chunkLoader = false;
		public boolean preventHostileMobs = false;
		public boolean preventPassiveMobs = false;
		
		// Combat
		public boolean oneHitKill = false;
		public boolean mobsIgnorePlayer = false;
		public boolean freezeMobs = false;
		public boolean autoTotem = false;
		public float rangeMultiplier = 1.0f;
		
		// Visual
		public boolean fullbright = false;
		public boolean entityESP = false;
		public boolean oreHighlight = false;
		
		// Info
		public boolean showCoords = false;
	}
	
	public static class Waypoint {
		public String name;
		public BlockPos pos;
		public String dimension;
		
		public Waypoint(String name, BlockPos pos, String dimension) {
			this.name = name;
			this.pos = pos;
			this.dimension = dimension;
		}
	}
	
	public static PlayerAbilityData getData(UUID playerId) {
		return playerData.computeIfAbsent(playerId, k -> new PlayerAbilityData());
	}
	
	// Toggle methods for each feature
	public static void toggleFlight(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.flightEnabled = !data.flightEnabled;
		Abilities abilities = player.getAbilities();
		abilities.mayfly = data.flightEnabled;
		if (!data.flightEnabled && abilities.flying) {
			abilities.flying = false;
		}
		player.onUpdateAbilities();
	}
	
	public static void setSpeed(ServerPlayer player, float multiplier) {
		PlayerAbilityData data = getData(player.getUUID());
		data.speedMultiplier = multiplier;
	}
	
	public static void setJumpBoost(ServerPlayer player, int level) {
		PlayerAbilityData data = getData(player.getUUID());
		data.jumpBoost = level;
	}
	
	public static void toggleNoFallDamage(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.noFallDamage = !data.noFallDamage;
	}
	
	public static void toggleWaterBreathing(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.waterBreathing = !data.waterBreathing;
	}
	
	public static void toggleNightVision(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.nightVision = !data.nightVision;
	}
	
	public static void toggleInvisibility(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.invisibility = !data.invisibility;
	}
	
	public static void toggleGodMode(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.godMode = !data.godMode;
		Abilities abilities = player.getAbilities();
		abilities.invulnerable = data.godMode;
		player.onUpdateAbilities();
	}
	
	public static void toggleFireImmunity(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.fireImmunity = !data.fireImmunity;
	}
	
	public static void toggleHungerLock(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.hungerLock = !data.hungerLock;
	}
	
	public static void toggleHealthRegen(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.healthRegen = !data.healthRegen;
	}
	
	public static void toggleArmorDurability(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.armorDurability = !data.armorDurability;
	}
	
	public static void togglePotionImmunity(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.potionImmunity = !data.potionImmunity;
	}
	
	public static void toggleInstantBreak(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.instantBreak = !data.instantBreak;
	}
	
	public static void toggleVeinMiner(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.veinMiner = !data.veinMiner;
	}
	
	public static void toggleTreeChopper(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.treeChopper = !data.treeChopper;
	}
	
	public static void setPlaceRange(ServerPlayer player, int range) {
		PlayerAbilityData data = getData(player.getUUID());
		data.placeRange = Math.max(0, Math.min(10, range));
	}
	
	public static void toggleAutoReplant(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.autoReplant = !data.autoReplant;
	}
	
	public static void toggleKeepInventory(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.keepInventory = !data.keepInventory;
	}
	
	public static void toggleCreativeMenu(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.creativeMenu = !data.creativeMenu;
		Abilities abilities = player.getAbilities();
		abilities.instabuild = data.creativeMenu;
		player.onUpdateAbilities();
	}
	
	public static void toggleInfiniteDurability(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.infiniteDurability = !data.infiniteDurability;
	}
	
	public static void toggleItemMagnet(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.itemMagnet = !data.itemMagnet;
	}
	
	public static void setMagnetRange(ServerPlayer player, int range) {
		PlayerAbilityData data = getData(player.getUUID());
		data.magnetRange = Math.max(1, Math.min(20, range));
	}
	
	public static void toggleFreezeTime(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.freezeTime = !data.freezeTime;
	}
	
	public static void toggleAlwaysDay(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.alwaysDay = !data.alwaysDay;
		if (data.alwaysDay) data.alwaysNight = false;
	}
	
	public static void toggleAlwaysNight(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.alwaysNight = !data.alwaysNight;
		if (data.alwaysNight) data.alwaysDay = false;
	}
	
	public static void toggleClearWeather(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.clearWeather = !data.clearWeather;
	}
	
	public static void setHome(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.homePos = player.blockPosition();
		data.homeDimension = player.level();
	}
	
	public static void addWaypoint(ServerPlayer player, String name) {
		PlayerAbilityData data = getData(player.getUUID());
		BlockPos pos = player.blockPosition();
		String dimension = player.level().dimension().toString();
		data.waypoints.add(new Waypoint(name, pos, dimension));
	}
	
	public static void toggleChunkLoader(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.chunkLoader = !data.chunkLoader;
	}
	
	public static void togglePreventHostileMobs(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.preventHostileMobs = !data.preventHostileMobs;
	}
	
	public static void togglePreventPassiveMobs(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.preventPassiveMobs = !data.preventPassiveMobs;
	}
	
	public static void toggleOneHitKill(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.oneHitKill = !data.oneHitKill;
	}
	
	public static void toggleMobsIgnore(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.mobsIgnorePlayer = !data.mobsIgnorePlayer;
	}
	
	public static void toggleFreezeMobs(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.freezeMobs = !data.freezeMobs;
	}
	
	public static void toggleAutoTotem(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.autoTotem = !data.autoTotem;
	}
	
	public static void setRangeMultiplier(ServerPlayer player, float multiplier) {
		PlayerAbilityData data = getData(player.getUUID());
		data.rangeMultiplier = multiplier;
	}
	
	public static void toggleFullbright(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.fullbright = !data.fullbright;
	}
	
	public static void toggleEntityESP(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.entityESP = !data.entityESP;
	}
	
	public static void toggleOreHighlight(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.oreHighlight = !data.oreHighlight;
	}
	
	public static void toggleShowCoords(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.showCoords = !data.showCoords;
	}
	
	public static void copyAbilities(UUID oldPlayerId, UUID newPlayerId) {
		PlayerAbilityData oldData = playerData.get(oldPlayerId);
		if (oldData != null) {
			playerData.put(newPlayerId, oldData);
		}
	}
	
	public static void clearAll() {
		playerData.clear();
	}
}
