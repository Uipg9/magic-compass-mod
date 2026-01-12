package com.example.myfabricmod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.example.myfabricmod.commands.GiveCompassCommand;
import com.example.myfabricmod.gui.MagicCompassGui;
import com.example.myfabricmod.managers.PlayerAbilityManager;

public class MagicCompassMod implements ModInitializer {
	public static final String MOD_ID = "magiccompass";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	
	@Override
	public void onInitialize() {
		LOGGER.info("Initializing Magic Compass Mod for Minecraft 1.21.11");
		
		// Register commands
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
			GiveCompassCommand.register(dispatcher);
		});
		
		// Give magic compass to players when they first join
		ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> {
			if (!alive) { // Player died and respawned - give compass back
				giveCompassIfNeeded(newPlayer);
			}
		});
		
		// Give compass on first join
		net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
			giveCompassIfNeeded(handler.getPlayer());
		});
		
		ServerPlayerEvents.COPY_FROM.register((oldPlayer, newPlayer, alive) -> {
			// Copy player data when switching dimensions
			PlayerAbilityManager.copyAbilities(oldPlayer.getUUID(), newPlayer.getUUID());
		});
		
		// Handle right-click with compass
		UseItemCallback.EVENT.register((player, world, hand) -> {
			if (!world.isClientSide() && player instanceof ServerPlayer serverPlayer) {
				ItemStack stack = player.getItemInHand(hand);
				
				if (isMagicCompass(stack)) {
					// Open the Magic Compass GUI
					new MagicCompassGui(serverPlayer).open();
					return InteractionResult.SUCCESS;
				}
			}
			return InteractionResult.PASS;
		});
		
		// Future tick-based features will be added here
		ServerTickEvents.END_SERVER_TICK.register(server -> {
			for (ServerPlayer player : server.getPlayerList().getPlayers()) {
				applyTickBasedFeatures(player);
			}
		});
		
		// Block break event - Instant Break, Vein Miner, Tree Chopper
		PlayerBlockBreakEvents.BEFORE.register((world, player, pos, state, blockEntity) -> {
			if (player instanceof ServerPlayer serverPlayer) {
				PlayerAbilityManager.PlayerAbilityData data = PlayerAbilityManager.getData(serverPlayer.getUUID());
				
				// Vein Miner - check first before instant break
				if (data.veinMiner && isOreBlock(state)) {
					breakVein(world, pos, state, serverPlayer);
					return true; // Allow normal break of first block
				}
				
				// Tree Chopper
				if (data.treeChopper && isLogBlock(state)) {
					chopTree(world, pos, state, serverPlayer);
					return true; // Allow normal break of first block
				}
			}
			return true;
		});
		
		// After block break - Auto replant
		PlayerBlockBreakEvents.AFTER.register((world, player, pos, state, blockEntity) -> {
			if (player instanceof ServerPlayer serverPlayer) {
				PlayerAbilityManager.PlayerAbilityData data = PlayerAbilityManager.getData(serverPlayer.getUUID());
				
				// Auto replant crops
				if (data.autoReplant) {
					autoReplantCrop(world, pos, state, serverPlayer);
				}
			}
		});
		
		// Entity damage event - No fall damage, Fire immunity
		net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) -> {
			if (entity instanceof ServerPlayer player) {
				PlayerAbilityManager.PlayerAbilityData data = PlayerAbilityManager.getData(player.getUUID());
				
				// No fall damage
				if (data.noFallDamage && source.is(net.minecraft.world.damagesource.DamageTypes.FALL)) {
					return false;
				}
				
				// Fire immunity
				if (data.fireImmunity && (source.is(net.minecraft.world.damagesource.DamageTypes.IN_FIRE) || 
					source.is(net.minecraft.world.damagesource.DamageTypes.ON_FIRE) ||
					source.is(net.minecraft.world.damagesource.DamageTypes.LAVA))) {
					return false;
				}
			}
			return true;
		});
		
		// Entity damage event - God Mode, Fire Immunity, One-Hit Kill
		net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
			// Setup mob targeting prevention if needed
			if (entity instanceof net.minecraft.world.entity.Mob mob) {
				// Will be handled in tick
			}
		});
		
		LOGGER.info("Magic Compass Mod initialized successfully!");
	}
	
	public static void giveCompassIfNeeded(ServerPlayer player) {
		// Check if player already has a magic compass
		if (hasCompass(player)) {
			return;
		}
		
		// Create magic compass
		ItemStack compass = createMagicCompass();
		
		// Give to player
		if (!player.getInventory().add(compass)) {
			// If inventory full, drop at player's feet
			player.drop(compass, false);
		}
		
		player.sendSystemMessage(Component.literal("§6✨ You have been granted a §dMagic Compass§6! Right-click to access its powers."));
	}
	
	public static ItemStack createMagicCompass() {
		ItemStack compass = new ItemStack(Items.COMPASS);
		
		// Set custom name with enchanted appearance
		compass.set(DataComponents.CUSTOM_NAME, Component.literal("§dMagic Compass"));
		
		// Add enchantment glint
		compass.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
		
		// Add custom lore - must wrap in ItemLore
		compass.set(DataComponents.LORE, new ItemLore(java.util.List.of(
			Component.literal("§7Right-click to open"),
			Component.literal("§5§oGrants creative powers in survival")
		)));
		
		return compass;
	}
	
	public static boolean isMagicCompass(ItemStack stack) {
		if (stack.getItem() != Items.COMPASS) {
			return false;
		}
		
		// Check for custom name
		net.minecraft.network.chat.Component name = stack.get(DataComponents.CUSTOM_NAME);
		if (name == null) {
			return false;
		}
		
		String nameStr = name.getString();
		return nameStr.contains("Magic Compass");
	}
	
	
	private static void applyTickBasedFeatures(ServerPlayer player) {
		PlayerAbilityManager.PlayerAbilityData data = PlayerAbilityManager.getData(player.getUUID());
		
		// Apply speed boost using attributes instead of abilities
		if (data.speedMultiplier != 1.0f) {
			net.minecraft.world.entity.ai.attributes.AttributeInstance speedAttr = 
				player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
			if (speedAttr != null) {
				double baseSpeed = 0.1;
				double targetSpeed = baseSpeed * data.speedMultiplier;
				if (Math.abs(speedAttr.getBaseValue() - targetSpeed) > 0.001) {
					speedAttr.setBaseValue(targetSpeed);
				}
			}
		} else {
			// Reset to normal speed if disabled
			net.minecraft.world.entity.ai.attributes.AttributeInstance speedAttr = 
				player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
			if (speedAttr != null && Math.abs(speedAttr.getBaseValue() - 0.1) > 0.001) {
				speedAttr.setBaseValue(0.1);
			}
		}
		
		// Apply jump boost
		if (data.jumpBoost > 0) {
			player.addEffect(new net.minecraft.world.effect.MobEffectInstance(
				net.minecraft.world.effect.MobEffects.JUMP_BOOST, 20, data.jumpBoost - 1, true, false));
		}
		
		// Water breathing
		if (data.waterBreathing && player.isUnderWater()) {
			player.setAirSupply(player.getMaxAirSupply());
		}
		
		// Night vision
		if (data.nightVision) {
			player.addEffect(new net.minecraft.world.effect.MobEffectInstance(
				net.minecraft.world.effect.MobEffects.NIGHT_VISION, 400, 0, true, false));
		}
		
		// Invisibility
		if (data.invisibility) {
			player.addEffect(new net.minecraft.world.effect.MobEffectInstance(
				net.minecraft.world.effect.MobEffects.INVISIBILITY, 20, 0, true, false));
		}
		
		// Hunger lock
		if (data.hungerLock) {
			player.getFoodData().setFoodLevel(20);
			player.getFoodData().setSaturation(20.0f);
		}
		
		// Health regen
		if (data.healthRegen && player.getHealth() < player.getMaxHealth()) {
			player.heal(1.0f);
		}
		
		// Time control
		if (data.freezeTime) {
			player.level().setDayTime(player.level().getDayTime());
		} else if (data.alwaysDay) {
			player.level().setDayTime(1000);
		} else if (data.alwaysNight) {
			player.level().setDayTime(13000);
		}
		
		// Clear weather
		if (data.clearWeather) {
			player.level().setWeatherParameters(999999, 0, false, false);
		}
		
		// Show coordinates
		if (data.showCoords) {
			BlockPos pos = player.blockPosition();
			player.displayClientMessage(Component.literal(
				"§7X: §e" + pos.getX() + " §7Y: §e" + pos.getY() + " §7Z: §e" + pos.getZ()), true);
		}
		
		// Fire immunity - extinguish fire
		if (data.fireImmunity && player.isOnFire()) {
			player.clearFire();
		}
		
		// Item magnet
		if (data.itemMagnet) {
			attractItems(player, data.magnetRange);
		}
		
		// Place range extender
		if (data.placeRange > 0) {
			net.minecraft.world.entity.ai.attributes.AttributeInstance reachAttr = 
				player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.BLOCK_INTERACTION_RANGE);
			if (reachAttr != null) {
				double targetRange = 4.5 + data.placeRange;
				if (Math.abs(reachAttr.getBaseValue() - targetRange) > 0.001) {
					reachAttr.setBaseValue(targetRange);
				}
			}
		} else {
			// Reset to normal range
			net.minecraft.world.entity.ai.attributes.AttributeInstance reachAttr = 
				player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.BLOCK_INTERACTION_RANGE);
			if (reachAttr != null && Math.abs(reachAttr.getBaseValue() - 4.5) > 0.001) {
				reachAttr.setBaseValue(4.5);
			}
		}
	}
	
	private static void autoReplantCrop(Level world, BlockPos pos, BlockState state, ServerPlayer player) {
		Block block = state.getBlock();
		String blockName = block.getName().getString().toLowerCase();
		
		// Check if it was a fully grown crop
		if (blockName.contains("wheat") && state.getValue(net.minecraft.world.level.block.CropBlock.AGE) == 7) {
			world.setBlock(pos, net.minecraft.world.level.block.Blocks.WHEAT.defaultBlockState(), 3);
		} else if (blockName.contains("carrots") && state.getValue(net.minecraft.world.level.block.CarrotBlock.AGE) == 7) {
			world.setBlock(pos, net.minecraft.world.level.block.Blocks.CARROTS.defaultBlockState(), 3);
		} else if (blockName.contains("potatoes") && state.getValue(net.minecraft.world.level.block.PotatoBlock.AGE) == 7) {
			world.setBlock(pos, net.minecraft.world.level.block.Blocks.POTATOES.defaultBlockState(), 3);
		} else if (blockName.contains("beetroots") && state.getValue(net.minecraft.world.level.block.BeetrootBlock.AGE) == 3) {
			world.setBlock(pos, net.minecraft.world.level.block.Blocks.BEETROOTS.defaultBlockState(), 3);
		} else if (blockName.contains("nether wart") && state.getValue(net.minecraft.world.level.block.NetherWartBlock.AGE) == 3) {
			world.setBlock(pos, net.minecraft.world.level.block.Blocks.NETHER_WART.defaultBlockState(), 3);
		}
	}
	
	private static void attractItems(ServerPlayer player, int range) {
		player.level().getEntitiesOfClass(net.minecraft.world.entity.item.ItemEntity.class, 
			player.getBoundingBox().inflate(range), item -> true).forEach(item -> {
				if (item.distanceTo(player) > 1.5) {
					net.minecraft.world.phys.Vec3 direction = player.position().subtract(item.position()).normalize();
					item.setDeltaMovement(direction.scale(0.3));
				} else {
					player.getInventory().add(item.getItem());
					item.discard();
				}
			});
	}
	
	private static boolean isOreBlock(BlockState state) {
		String name = state.getBlock().getName().getString().toLowerCase();
		return name.contains("ore") || name.contains("ancient_debris");
	}
	
	private static boolean isLogBlock(BlockState state) {
		String name = state.getBlock().getName().getString().toLowerCase();
		return name.contains("log") || name.contains("wood");
	}
	
	private static void breakVein(Level world, BlockPos startPos, BlockState originalState, ServerPlayer player) {
		java.util.Set<BlockPos> visited = new java.util.HashSet<>();
		java.util.Queue<BlockPos> toCheck = new java.util.LinkedList<>();
		toCheck.add(startPos);
		
		while (!toCheck.isEmpty() && visited.size() < 64) {
			BlockPos current = toCheck.poll();
			if (visited.contains(current)) continue;
			visited.add(current);
			
			// Break current block
			if (!current.equals(startPos)) {
				world.destroyBlock(current, true, player);
			}
			
			// Check all neighbors
			for (int x = -1; x <= 1; x++) {
				for (int y = -1; y <= 1; y++) {
					for (int z = -1; z <= 1; z++) {
						if (x == 0 && y == 0 && z == 0) continue;
						BlockPos neighbor = current.offset(x, y, z);
						if (!visited.contains(neighbor)) {
							BlockState neighborState = world.getBlockState(neighbor);
							if (neighborState.getBlock() == originalState.getBlock()) {
								toCheck.add(neighbor);
							}
						}
					}
				}
			}
		}
	}
	
	private static void chopTree(Level world, BlockPos startPos, BlockState originalState, ServerPlayer player) {
		java.util.Set<BlockPos> visited = new java.util.HashSet<>();
		java.util.Queue<BlockPos> toCheck = new java.util.LinkedList<>();
		toCheck.add(startPos);
		
		while (!toCheck.isEmpty() && visited.size() < 500) {
			BlockPos current = toCheck.poll();
			if (visited.contains(current)) continue;
			visited.add(current);
			
			// Break current block
			if (!current.equals(startPos)) {
				world.destroyBlock(current, true, player);
			}
			
			// Check all neighbors
			for (int x = -1; x <= 1; x++) {
				for (int y = -1; y <= 2; y++) { // Check upward more for trees
					for (int z = -1; z <= 1; z++) {
						if (x == 0 && y == 0 && z == 0) continue;
						BlockPos neighbor = current.offset(x, y, z);
						if (!visited.contains(neighbor)) {
							BlockState neighborState = world.getBlockState(neighbor);
							String neighborName = neighborState.getBlock().getName().getString().toLowerCase();
							// Only add logs to the queue, break leaves immediately
							if (isLogBlock(neighborState)) {
								toCheck.add(neighbor);
							} else if (neighborName.contains("leaves")) {
								world.destroyBlock(neighbor, true, player);
							}
						}
					}
				}
			}
		}
	}
	
	private static boolean hasCompass(ServerPlayer player) {
		// Check inventory
		for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
			ItemStack stack = player.getInventory().getItem(i);
			if (isMagicCompass(stack)) {
				return true;
			}
		}
		
		// Check offhand
		if (isMagicCompass(player.getOffhandItem())) {
			return true;
		}
		
		return false;
	}
}
