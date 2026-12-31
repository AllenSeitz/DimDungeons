package com.catastrophe573.dimdungeons;

import java.util.ArrayList;
import java.util.List;

import com.catastrophe573.dimdungeons.block.BlockRegistrar;
import com.catastrophe573.dimdungeons.dimension.DungeonData;
import com.catastrophe573.dimdungeons.dimension.PersonalBuildData;
import com.catastrophe573.dimdungeons.item.ItemBuildKey;
import com.catastrophe573.dimdungeons.utils.CommandDimDungeons;
import com.catastrophe573.dimdungeons.utils.DungeonUtils;
import com.google.common.collect.Lists;

import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.LogicalSide;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.sound.PlaySoundEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.event.entity.EntityTeleportEvent;
import net.neoforged.neoforge.event.entity.living.LivingDestroyBlockEvent;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent.LeftClickBlock;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent.RightClickBlock;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.level.ExplosionEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.Shulker;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public class PlayerDungeonEvents
{
	public static final TagKey<Item> TAG_BUCKETS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "buckets"));

	@SubscribeEvent
	public void registerCommands(RegisterCommandsEvent event)
	{
		CommandDimDungeons.register(event.getDispatcher());
	}

	// for some reason this doesn't use SubscribeEvent and is instead registered from the main class
	public static void onWorldTick(LevelTickEvent.Pre event)
	{
		if (event.getLevel().isClientSide())
		{
			return;
		}

		// make sure the tick is for my custom dimension
		if (DungeonUtils.isDimensionDungeon(event.getLevel()))
		{
			DungeonData.get(event.getLevel()).tick(event.getLevel());
		}
	}

	@SubscribeEvent
	public void livingUpdate(PlayerTickEvent.Pre event)
	{
		if (event.getEntity().level().isClientSide())
		{
			return;
		}

		if (event.getEntity().isSpectator())
		{
			return; // ignore spectators, they don't need to be saved from the void
		}

		// handle standing on the void in the build world
		if (DungeonUtils.isDimensionPersonalBuild(event.getEntity().level()))
		{
			if (!DungeonUtils.isPersonalBuildChunk(event.getEntity().blockPosition()))
			{
				// player is leaving the build area (probably on elytra) and needs a correction
				ChunkPos chunk = ChunkPos.containing(event.getEntity().blockPosition());

				int nx = (chunk.x() - 4) % (ItemBuildKey.BLOCKS_APART_PER_PLOT / 16);
				int nz = (chunk.z() - 4) % (ItemBuildKey.BLOCKS_APART_PER_PLOT / 16);

				if (nx < -1 || (nx > 8 && nx < 31) || nz < -1 || (nz > 8 && nz < 31))
				{
					DungeonUtils.sendEntityHomeInBuildWorld(event.getEntity());
					return;
				}
			}

			// if the player is in the buildable area or just one chunk away then only snap them back to safety if they've fallen below the map
			if (event.getEntity().position().y < 1)
			{
				DungeonUtils.sendEntityHomeInBuildWorld(event.getEntity());
				return;
			}
		}
	}

	@EventBusSubscriber(modid = DimDungeons.MOD_ID, value = Dist.CLIENT)
	public class ClientSoundHandler
	{
		@SubscribeEvent
		public static void onPlaySound(PlaySoundEvent event)
		{
			if (event.getSound() == null)
			{
				return;
			}

			// only affect sound effects in the dungeon dimension
			if (Minecraft.getInstance().level != null && !Minecraft.getInstance().level.dimension().equals(DimDungeons.DUNGEON_DIMENSION))
			{
				return;
			}

			// remove some Ghast sounds
			Identifier soundId = event.getSound().getIdentifier();
			if ("minecraft".equals(soundId.getNamespace()) )
			{
				// completely remove scream and hurt, because they play constantly when a new level loads
				// (some structures have ghasts close to walls)
				if ( soundId.getPath().startsWith("entity.ghast.scream") || soundId.getPath().startsWith("entity.ghast.hurt") )
				{
					event.setSound(null);
				}
				if ( soundId.getPath().startsWith("entity.ghast.ambient") && Minecraft.getInstance().level.getRandom().nextLong() % 20L != 0L )
				{
					// remove 95% of ambient ghast noises
					event.setSound(null);
				}
			}
		}
	}

	@SubscribeEvent
	public void explosionStart(ExplosionEvent.Start event)
	{
	}

	@SuppressWarnings("deprecation")
	@SubscribeEvent
	public void explosionModify(ExplosionEvent.Detonate event)
	{
		// I only care about explosions in the Dungeon Dimension
		if (!DungeonUtils.isDimensionDungeon(event.getLevel()))
		{
			return;
		}

		// TODO: move the explosion-breakable blocks to a tag
		List<BlockPos> crackedBricks = Lists.newArrayList();
		for (int i = 0; i < event.getAffectedBlocks().size(); i++)
		{
			if (event.getLevel().getBlockState(event.getAffectedBlocks().get(i)).getBlock().builtInRegistryHolder().key().identifier().getPath().equals("cracked_stone_bricks"))
			{
				crackedBricks.add(event.getAffectedBlocks().get(i));
			}
			if (event.getLevel().getBlockState(event.getAffectedBlocks().get(i)).getBlock().builtInRegistryHolder().key().identifier().getPath().equals("trapped_chest"))
			{
				crackedBricks.add(event.getAffectedBlocks().get(i));
			}
			if (event.getLevel().getBlockState(event.getAffectedBlocks().get(i)).getBlock().builtInRegistryHolder().key().identifier().getPath().equals("tnt"))
			{
				crackedBricks.add(event.getAffectedBlocks().get(i));
			}
		}

		// DimDungeons.LOGGER.info("EXPLODING BRICKS: " + crackedBricks.size());
		//event.getExplosion().clearToBlow();
		event.getAffectedBlocks().clear();
		event.getAffectedBlocks().addAll(crackedBricks);
	}

	@SubscribeEvent
	// THIS FUNCTION IS CALLED ON BOTH THE CLIENT AND THE SERVER NOW (as of 26.1.2), FYI
	public void blockBreak(BreakBlockEvent event)
	{
		// the build dimension is always block-protected outside of the build space, no matter what
		if (DungeonUtils.isDimensionPersonalBuild((Level) event.getLevel()))
		{
			if (!DungeonUtils.isPersonalBuildChunk(event.getPos()))
			{
				event.setCanceled(true);
				return;
			}
		}

		// intentionally check this AFTER the build dimension
		if (!DungeonConfig.globalBlockProtection)
		{
			return; // config disabled
		}

		// next after the build world, I only care about blocks breaking in the Dungeon Dimension
		if (!DungeonUtils.isDimensionDungeon((Level) event.getLevel()))
		{
			return;
		}

		// check for a possible whitelist exception
		BlockState targetBlock = event.getLevel().getBlockState(event.getPos());
		if (DungeonConfig.blockBreakWhitelist.contains(targetBlock.getBlock()))
		{
			// DimDungeons.LOGGER.info("dimdungeons: the WHITELIST ALLOWED to break: " +targetBlock.getBlock().getTranslatedName().getString());
			return;
		}

		if (event.getPlayer().isCreative())
		{
			return;
		}

		event.setCanceled(true);
	}

	@SuppressWarnings("deprecation")
	@SubscribeEvent(priority = EventPriority.HIGHEST)
	public void blockPlace(BlockEvent.EntityPlaceEvent event)
	{
		// the build dimension is always block-protected outside of the build space, no matter what
		if (DungeonUtils.isDimensionPersonalBuild((Level) event.getLevel()))
		{
			if (!DungeonUtils.isPersonalBuildChunk(event.getPos()))
			{
				event.setCanceled(true);
				return;
			}
		}

		// intentionally check this AFTER the build dimension
		if (!DungeonConfig.globalBlockProtection)
		{
			return; // config disabled
		}

		// I only care about placing blocks in the Dungeon Dimension
		if (!DungeonUtils.isDimensionDungeon((Level) event.getLevel()))
		{
			return;
		}

		// assume this is frost walker and allow it?
		// TODO: this might need to change in 1.21, or it might no longer be important
		String whatBlock = event.getPlacedBlock().getBlock().builtInRegistryHolder().key().identifier().getPath();
		//String whyBlock = event.getBlockSnapshot().get getReplacedBlock().getBlock().builtInRegistryHolder().key().location().getPath();
		if ("water".equals(whatBlock) /*&& "water".equals(whyBlock)*/)
		{
			return; // not sure why the block isn't frosted_ice though?
		}

		event.setCanceled(true);
	}

	@SubscribeEvent(priority = EventPriority.HIGHEST)
	public void blockMultiPlace(BlockEvent.EntityMultiPlaceEvent event)
	{
		// the build dimension is always block-protected outside of the build space, no matter what
		if (DungeonUtils.isDimensionPersonalBuild((Level) event.getLevel()))
		{
			if (!DungeonUtils.isPersonalBuildChunk(event.getPos()))
			{
				event.setCanceled(true);
				return;
			}
		}

		// intentionally check this AFTER the build dimension
		if (!DungeonConfig.globalBlockProtection)
		{
			return; // config disabled
		}

		// I only care about placing blocks in the Dungeon Dimension
		if (!DungeonUtils.isDimensionDungeon((Level) event.getLevel()))
		{
			return;
		}

		event.setCanceled(true);
	}

	@SubscribeEvent
	public void anythingDestroyBlock(LivingDestroyBlockEvent event)
	{
		// the build dimension is always block-protected outside of the build space, no matter what
		if (DungeonUtils.isDimensionPersonalBuild(event.getEntity().level()))
		{
			if (!DungeonUtils.isPersonalBuildChunk(event.getPos()))
			{
				event.setCanceled(true);
				return;
			}
		}

		// intentionally check this AFTER the build dimension
		if (!DungeonConfig.globalBlockProtection)
		{
			return; // config disabled
		}

		// I only care about restricting access in the Dungeon Dimension
		if (!DungeonUtils.isDimensionDungeon(event.getEntity().level()))
		{
			return;
		}

		// check for a possible whitelist exception
		BlockState targetBlock = event.getEntity().level().getBlockState(event.getPos());
		if (DungeonConfig.blockBreakWhitelist.contains(targetBlock.getBlock()))
		{
			return;
		}

		event.setCanceled(true);
	}

	@SubscribeEvent
	public void leftClickBlock(LeftClickBlock event)
	{
		// the build dimension is always block-protected outside of the build space, no matter what
		if (DungeonUtils.isDimensionPersonalBuild(event.getLevel()))
		{
			if (!DungeonUtils.isPersonalBuildChunk(event.getPos()))
			{
				event.setCanceled(true);
				return;
			}
		}

		// intentionally check this AFTER the build dimension
		if (!DungeonConfig.globalBlockProtection)
		{
			return; // config disabled
		}

		// I only care about restricting access in the Dungeon Dimension
		if (!DungeonUtils.isDimensionDungeon(event.getEntity().level()))
		{
			return;
		}

		// check for a possible whitelist exception
		BlockState targetBlock = event.getEntity().level().getBlockState(event.getPos());
		if (DungeonConfig.blockBreakWhitelist.contains(targetBlock.getBlock()))
		{
			return;
		}

		if (event.getEntity().isCreative())
		{
			return;
		}

		event.setCanceled(true);
	}

	@SubscribeEvent
	public void rightClickBlock(PlayerInteractEvent.RightClickItem event)
	{
		// the build dimension is always block-protected outside of the build space, no matter what
		if (DungeonUtils.isDimensionPersonalBuild((Level) event.getLevel()))
		{
			if (!DungeonUtils.isPersonalBuildChunk(event.getPos()))
			{
				event.setCanceled(true);
				return;
			}
		}

		// intentionally check this AFTER the build dimension
		if (!DungeonConfig.globalBlockProtection)
		{
			return; // config disabled
		}

		// I only care about restricting access in the Dungeon Dimension
		if (!DungeonUtils.isDimensionDungeon(event.getEntity().level()))
		{
			return;
		}

		// now that we're in the dungeon dimension check for forbidden items
		if ( event.getItemStack().is(TAG_BUCKETS) )
		{
			if ( event.getItemStack().getItem() != Items.MILK_BUCKET )
			{
				event.setCanceled(true);
			}
		}
	}

	@SubscribeEvent
	public void rightClickBlock(RightClickBlock event)
	{
		BlockState targetBlock = event.getLevel().getBlockState(event.getPos());

		if (DungeonUtils.isDimensionPersonalBuild(event.getLevel()))
		{
			if (!DungeonUtils.isPersonalBuildChunk(event.getPos()))
			{
				// prevent the following security system logic from running twice
				if (event.getSide() == LogicalSide.CLIENT || event.getHand() != InteractionHand.MAIN_HAND)
				{
					return;
				}

				// one weird exception - if the block in question is a Gold Portal Block then configure the security system and still cancel the event
				if (targetBlock.getBlock() == BlockRegistrar.BLOCK_GOLD_PORTAL.get())
				{
					ItemStack itemInHand = event.getItemStack();
					if ( itemInHand.isEmpty() )
					{
						// generic message which suggests to use one of the magic items
						DungeonUtils.giveSecuritySystemPrompt(event.getEntity(), "security.dimdungeons.help_1");
					}
					else
					{
						Player player = event.getEntity();
						// each of the different magic items
						if (itemInHand.getItem() == Items.PAPER)
						{
							if (itemInHand.has(DataComponents.CUSTOM_NAME))
							{
								String playerName = itemInHand.getDisplayName().getString();
								playerName = playerName.replace("[", "");
								playerName = playerName.replace("]", "");
								playerName = playerName.replace(" ", ""); // thanks Apotheosis

								// add or remove a name from the list and print an appropriate message
								if (((PersonalBuildData)PersonalBuildData.get(DungeonUtils.getPersonalBuildWorld(event.getLevel().getServer()))).getBlacklistMode(player))
								{
									boolean wasAdded = ((PersonalBuildData)PersonalBuildData.get(DungeonUtils.getPersonalBuildWorld(event.getLevel().getServer()))).toggleNameOnGuestList(player, playerName);
									if (wasAdded)
									{
										DungeonUtils.notifyGuestListChange(event.getEntity(), "security.dimdungeons.player_added_blacklist", playerName);
									}
									else
									{
										DungeonUtils.notifyGuestListChange(event.getEntity(), "security.dimdungeons.player_removed_blacklist", playerName);
									}
								}
								else
								{
									boolean wasAdded = ((PersonalBuildData)PersonalBuildData.get(DungeonUtils.getPersonalBuildWorld(event.getLevel().getServer()))).toggleNameOnGuestList(player, playerName);
									if (wasAdded)
									{
										DungeonUtils.notifyGuestListChange(event.getEntity(), "security.dimdungeons.player_added_whitelist", playerName);
									}
									else
									{
										DungeonUtils.notifyGuestListChange(event.getEntity(), "security.dimdungeons.player_removed_whitelist", playerName);
									}
								}
							}
							else
							{
								// suggest that the player name this piece of paper
								DungeonUtils.giveSecuritySystemPrompt(event.getEntity(), "security.dimdungeons.use_paper");
							}
						}
						if (itemInHand.getItem() == Items.BOOK)
						{
							// list all players and the current mode
							ArrayList<String> guests = ((PersonalBuildData)PersonalBuildData.get(DungeonUtils.getPersonalBuildWorld(event.getLevel().getServer()))).getGuestListForPlayer(player);
							DungeonUtils.displayGuestList(player, guests);

							// also print whitelist/blacklist mode status right after
							if (((PersonalBuildData)PersonalBuildData.get(DungeonUtils.getPersonalBuildWorld(event.getLevel().getServer()))).getBlacklistMode(player))
							{
								DungeonUtils.giveSecuritySystemPrompt(event.getEntity(), "security.dimdungeons.status_blacklist");
							}
							else
							{
								DungeonUtils.giveSecuritySystemPrompt(event.getEntity(), "security.dimdungeons.status_whitelist");
							}
						}
						if (itemInHand.getItem() == Items.GRINDSTONE)
						{
							// clear all names from the guest list
							DungeonUtils.giveSecuritySystemPrompt(event.getEntity(), "security.dimdungeons.use_grindstone");
							((PersonalBuildData)PersonalBuildData.get(DungeonUtils.getPersonalBuildWorld(event.getLevel().getServer()))).clearGuestListForPlayer(player);

							// also print whitelist/blacklist mode status right after
							if (((PersonalBuildData)PersonalBuildData.get(DungeonUtils.getPersonalBuildWorld(event.getLevel().getServer()))).getBlacklistMode(player))
							{
								DungeonUtils.giveSecuritySystemPrompt(event.getEntity(), "security.dimdungeons.status_blacklist");
							}
							else
							{
								DungeonUtils.giveSecuritySystemPrompt(event.getEntity(), "security.dimdungeons.status_whitelist");
							}
						}
						if (itemInHand.getItem() == Items.WHITE_DYE)
						{
							DungeonUtils.giveSecuritySystemPrompt(event.getEntity(), "security.dimdungeons.use_white");
							((PersonalBuildData)PersonalBuildData.get(DungeonUtils.getPersonalBuildWorld(event.getLevel().getServer()))).changeBlacklistMode(player, false);
						}
						if (itemInHand.getItem() == Items.BLACK_DYE)
						{
							DungeonUtils.giveSecuritySystemPrompt(event.getEntity(), "security.dimdungeons.use_black");
							((PersonalBuildData)PersonalBuildData.get(DungeonUtils.getPersonalBuildWorld(event.getLevel().getServer()))).changeBlacklistMode(player, true);
						}
					}
				}

				event.setCanceled(true);
				return;
			}
		}

		// intentionally check this AFTER the build dimension
		if (!DungeonConfig.globalBlockProtection)
		{
			return; // config disabled
		}

		// I only care about restricting access in the Dungeon Dimension
		if (!DungeonUtils.isDimensionDungeon(event.getLevel()))
		{
			return;
		}

		// now the blacklist needs to be checked
		if (DungeonConfig.blockInteractBlacklist.contains(targetBlock.getBlock()))
		{
			// DimDungeons.LOGGER.info("Entity " + event.getEntity().getName().getString() + " was BLACKLISTED from touching: " + targetBlock.getBlock().getTranslatedName().getString());
			event.setCanceled(true);
			return;
		}

		// one other thing, if the player's hands aren't empty, then don't let them place a block? since canceling block placement happens too late?
		ItemStack itemInHand = event.getItemStack();
		if (itemInHand != null && !itemInHand.isEmpty())
		{
			if (itemInHand.getItem() instanceof BlockItem)
			{
				event.setCanceled(true);
			}
			return;
		}

		// DimDungeons.LOGGER.info("Entity " + event.getEntity().getName().getString() + " just interacted with: " + targetBlock.getBlock().getTranslatedName().getString());
	}

	@SubscribeEvent
	public void teleportStart(EntityTeleportEvent event)
	{
		// restrict player teleports
		if (event.getEntity() instanceof ServerPlayer)
		{
			if (DungeonUtils.isDimensionDungeon(event.getEntity().level()))
			{
				// TODO: teleporting over the void? cancelled
				// TODO: teleporting above y= roof level? cancelled
			}
		}

		// restrict enderman/shulker teleports
		if (event.getEntity() instanceof EnderMan || event.getEntity() instanceof Shulker)
		{
			// I only care about restricting teleports within my dimensions
			if (DungeonUtils.isDimensionDungeon(event.getEntity().level()))
			{
				event.setCanceled(true);
			}
		}
	}

	@SubscribeEvent
	public void onChorusTeleport(EntityTeleportEvent.ItemConsumption event)
	{
		ItemStack eatenItem = event.getConsumedItem();

		// could check if the eatenItem is Chorus Fruit, but it probably is

		// I only care about restricting teleports within my dimensions
		if (DungeonUtils.isDimensionDungeon(event.getEntity().level()))
		{
			event.setCanceled(true);
		}
	}

	@SubscribeEvent
	public void useItem(LivingEntityUseItemEvent.Start event)
	{
		// do not run this function on non-players
		if (!(event.getEntity() instanceof ServerPlayer))
		{
			return;
		}

		// do not continue if block protection is disabled - all code after this point is for block protection
		if (!DungeonConfig.globalBlockProtection)
		{
			return;
		}

		// do not allow picking up or placing liquids with a bucket
		if ( event.getItem().is(TAG_BUCKETS) )
		{
			if ( event.getItem().getItem() != Items.MILK_BUCKET )
			{
				event.setCanceled(true);
			}
		}
	}
}