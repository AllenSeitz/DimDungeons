package com.catastrophe573.dimdungeons;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.ModConfigSpec.ConfigValue;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import org.apache.commons.lang3.tuple.Pair;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

// thank you gigaherz for showing me an example of a Forge config
public class DungeonConfig
{
	public static final int DEFAULT_CONFIG_VERSION = 6;

	public static final int DEFAULT_BASIC_DUNGEON_SIZE = 25;
	public static final int DEFAULT_ADVANCED_DUNGEON_SIZE = 46;

	public static final int DEFAULT_NUMBER_OF_THEMES = 3;
	public static final int MAXIMUM_NUMBER_OF_THEMES = 99;
	public static final int MAX_ENEMY_DEFINITIONS = 99;
	public static final int DEFAULT_THEME_DUNGEON_SIZE = 14;
	public static final int DEFAULT_CHANCE_FOR_THEME_KEYS = 4;

	public static final int DEFAULT_HARDCORE_RADIUS = 5;

	public static final int DEFAULT_PORTAL_TICKS = 40;
	public static final int DEFAULT_BUILD_SPEED = 5;

	public static final ServerConfig SERVER;
	public static final ModConfigSpec SERVER_SPEC;

	static
	{
		final Pair<ServerConfig, ModConfigSpec> specPair = new ModConfigSpec.Builder().configure(ServerConfig::new);
		SERVER_SPEC = specPair.getRight();
		SERVER = specPair.getLeft();
	}

	public static final ClientConfig CLIENT;
	public static final ModConfigSpec CLIENT_SPEC;

	static
	{
		final Pair<ClientConfig, ModConfigSpec> specPair = new ModConfigSpec.Builder().configure(ClientConfig::new);
		CLIENT_SPEC = specPair.getRight();
		CLIENT = specPair.getLeft();
	}

	public static final CommonConfig COMMON;
	public static final ModConfigSpec COMMON_SPEC;

	static
	{
		final Pair<CommonConfig, ModConfigSpec> specPair = new ModConfigSpec.Builder().configure(CommonConfig::new);
		COMMON_SPEC = specPair.getRight();
		COMMON = specPair.getLeft();
	}

	public static final EnemyConfig ENEMIES;
	public static final ModConfigSpec ENEMIES_SPEC;

	static
	{
		final Pair<EnemyConfig, ModConfigSpec> specPair = new ModConfigSpec.Builder().configure(EnemyConfig::new);
		ENEMIES_SPEC = specPair.getRight();
		ENEMIES = specPair.getLeft();
	}

	// server options
	public static int configVersion = DEFAULT_CONFIG_VERSION;
	public static boolean globalBlockProtection = true;
	public static boolean hardcoreMode = false;
	public static int hardcoreMultiplayerRadius = DEFAULT_HARDCORE_RADIUS;
	public static boolean disablePersonalDimSecurity = false;
	public static boolean disableAllDungeons = false;
	public static boolean disablePersonalBuildDimension = false;
	public static boolean enableDebugCheats = false;
	public static int portalCooldownTicks = DEFAULT_PORTAL_TICKS;
	public static int keyEnscriberDowngradeChanceFull = 100;
	public static int keyEnscriberDowngradeChanceUsed = 100;
	public static int keyEnscriberDowngradeChanceDamaged = 100;
	public static String logLevel = "error";
	public static String worldborderToRespect = "dimdungeons:dungeon_dimension";
	public static int chanceForThemeKeys = DEFAULT_CHANCE_FOR_THEME_KEYS;
	public static Set<Block> blockBreakWhitelist = Sets.newHashSet();
	public static Set<Block> blockInteractBlacklist = Sets.newHashSet();
	public static Set<Block> blockDropBlacklist = Sets.newHashSet();
	public static int dungeonBuildSpeed = 5;

	// client options
	public static boolean showParticles = true;
	public static boolean playPortalSounds = true;

	// common options
	public static List<? extends List<String>> basicEntrances;
	public static List<? extends List<String>> basicFourways;
	public static List<? extends List<String>> basicThreeways;
	public static List<? extends List<String>> basicHallways;
	public static List<? extends List<String>> basicCorners;
	public static List<? extends List<String>> basicEnds;
	public static List<? extends List<String>> advancedEntrances;
	public static List<? extends List<String>> advancedFourways;
	public static List<? extends List<String>> advancedThreeways;
	public static List<? extends List<String>> advancedHallways;
	public static List<? extends List<String>> advancedCorners;
	public static List<? extends List<String>> advancedEnds;
	public static List<? extends List<String>> advancedLarge;

	public static List<? extends String> basicEnemySet1;
	public static List<? extends String> basicEnemySet2;
	public static List<? extends String> advancedEnemySet1;
	public static List<? extends String> advancedEnemySet2;
	public static double basicEnemyHealthScaling = 1.0f;
	public static double advancedEnemyHealthScaling = 2.0f;
	public static int numberOfThemes = DEFAULT_NUMBER_OF_THEMES;

	// potion effect is part of EnemyDefinition
	public static class PotionEffectDefinition
	{
		public String effectId = "";    // "minecraft:strength", or empty = do not use
		public int effectLevel = 1;
		public int effectChance = 100;  // 0-100 percent chance to apply
	}

	// enemy definition structure used in the enemy config
	public static class EnemyDefinition
	{
		public String baseEntity = "";
		public double healthScaling = 1.0;
		public double speedScaling = 1.0;
		public double meleeScaling = 1.0;
		public double scaleScaling = 1.0;
		public String mainWeapon = "";
		public String customName = "";
		public List<PotionEffectDefinition> potionEffects;

		public EnemyDefinition()
		{
			potionEffects = new ArrayList<>();
			potionEffects.add(new PotionEffectDefinition());
			potionEffects.add(new PotionEffectDefinition());
			potionEffects.add(new PotionEffectDefinition());
		}
	}

	// list of 99 enemies from the enemy config (that can be used in enemy sets)
	public static List<EnemyDefinition> enemyDefinitions;

	// theme options
	public static class ThemeStructure
	{
		public List<? extends List<String>> themeEntrances;
		public List<? extends List<String>> themeFourways;
		public List<? extends List<String>> themeThreeways;
		public List<? extends List<String>> themeHallways;
		public List<? extends List<String>> themeCorners;
		public List<? extends List<String>> themeEnds;
		public List<? extends String> themeEnemySet1;
		public List<? extends String> themeEnemySet2;
		public double themeEnemyHealthScaling;
		public int themeDungeonSize;
	}

	// actual theme options
	public static List<ThemeStructure> themeSettings;

	public static class ServerConfig
	{
		public final ConfigValue<Integer> configVersion;

		public final ModConfigSpec.BooleanValue globalBlockProtection;
		public final ModConfigSpec.BooleanValue hardcoreMode;
		public final ConfigValue<Integer> hardcoreMultiplayerRadius;
		public final ModConfigSpec.BooleanValue disablePersonalDimSecurity;
		public final ModConfigSpec.BooleanValue disableAllDungeons;
		public final ModConfigSpec.BooleanValue disablePersonalBuildDimension;
		public final ModConfigSpec.BooleanValue enableDebugCheats;
		public final ConfigValue<Integer> portalCooldownTicks;
		public final ConfigValue<Integer> keyEnscriberDowngradeChanceFull;
		public final ConfigValue<Integer> keyEnscriberDowngradeChanceUsed;
		public final ConfigValue<Integer> keyEnscriberDowngradeChanceDamaged;
		public final ConfigValue<String> logLevel;
		public final ConfigValue<String> worldborderToRespect;
		public final ConfigValue<Integer> chanceForThemeKeys;
		public final ConfigValue<Integer> dungeonBuildSpeed;

		public final ModConfigSpec.ConfigValue<List<? extends String>> breakingWhitelist;
		public final ModConfigSpec.ConfigValue<List<? extends String>> interactionBlacklist;
		public final ModConfigSpec.ConfigValue<List<? extends String>> blockDropBlacklist;

		ServerConfig(ModConfigSpec.Builder builder)
		{
			// these are the blocks that the vanilla design does not want the player to 'open', right click, or use
			List<String> hardcodedDefaultInteractionBlacklist = Lists.newArrayList();

			// most of these are crafting stations I don't want the player to use inside the dungeon
			// dispensers, hoppers, droppers, and redstone are the most urgently blacklisted blocks since they define puzzles
			hardcodedDefaultInteractionBlacklist.add("minecraft:dispenser");
			hardcodedDefaultInteractionBlacklist.add("minecraft:dropper");
			hardcodedDefaultInteractionBlacklist.add("minecraft:hopper");
			hardcodedDefaultInteractionBlacklist.add("minecraft:anvil");
			hardcodedDefaultInteractionBlacklist.add("minecraft:chipped_anvil");
			hardcodedDefaultInteractionBlacklist.add("minecraft:damaged_anvil");
			hardcodedDefaultInteractionBlacklist.add("minecraft:note_block");
			hardcodedDefaultInteractionBlacklist.add("minecraft:repeater");
			hardcodedDefaultInteractionBlacklist.add("minecraft:comparator");
			hardcodedDefaultInteractionBlacklist.add("minecraft:redstone_wire");
			hardcodedDefaultInteractionBlacklist.add("minecraft:beacon");
			hardcodedDefaultInteractionBlacklist.add("minecraft:crafting_table");
			hardcodedDefaultInteractionBlacklist.add("minecraft:enchanting_table");
			hardcodedDefaultInteractionBlacklist.add("minecraft:loom");
			hardcodedDefaultInteractionBlacklist.add("minecraft:smoker");
			hardcodedDefaultInteractionBlacklist.add("minecraft:blast_furnace");
			hardcodedDefaultInteractionBlacklist.add("minecraft:cartography_table");
			hardcodedDefaultInteractionBlacklist.add("minecraft:fletching_table");
			hardcodedDefaultInteractionBlacklist.add("minecraft:smithing_table");
			hardcodedDefaultInteractionBlacklist.add("minecraft:grindstone");
			hardcodedDefaultInteractionBlacklist.add("minecraft:stonecutter");
			hardcodedDefaultInteractionBlacklist.add("minecraft:respawn_anchor");
			hardcodedDefaultInteractionBlacklist.add("minecraft:lodestone");
			hardcodedDefaultInteractionBlacklist.add("minecraft:beehive");
			hardcodedDefaultInteractionBlacklist.add("minecraft:bee_nest");
			hardcodedDefaultInteractionBlacklist.add("minecraft:decorated_pot");

			// or I could add support for mixing tags and block ids in the blacklist
			hardcodedDefaultInteractionBlacklist.add("minecraft:black_bed");
			hardcodedDefaultInteractionBlacklist.add("minecraft:blue_bed");
			hardcodedDefaultInteractionBlacklist.add("minecraft:brown_bed");
			hardcodedDefaultInteractionBlacklist.add("minecraft:cyan_bed");
			hardcodedDefaultInteractionBlacklist.add("minecraft:gray_bed");
			hardcodedDefaultInteractionBlacklist.add("minecraft:green_bed");
			hardcodedDefaultInteractionBlacklist.add("minecraft:light_blue_bed");
			hardcodedDefaultInteractionBlacklist.add("minecraft:light_gray_bed");
			hardcodedDefaultInteractionBlacklist.add("minecraft:lime_bed");
			hardcodedDefaultInteractionBlacklist.add("minecraft:magenta_bed");
			hardcodedDefaultInteractionBlacklist.add("minecraft:orange_bed");
			hardcodedDefaultInteractionBlacklist.add("minecraft:pink_bed");
			hardcodedDefaultInteractionBlacklist.add("minecraft:purple_bed");
			hardcodedDefaultInteractionBlacklist.add("minecraft:red_bed");
			hardcodedDefaultInteractionBlacklist.add("minecraft:white_bed");
			hardcodedDefaultInteractionBlacklist.add("minecraft:yellow_bed");

			// also a good argument for tags
			hardcodedDefaultInteractionBlacklist.add("minecraft:flower_pot");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_dandelion");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_poppy");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_blue_orchid");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_allium");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_azure_bluet");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_red_tulip");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_orange_tulip");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_white_tulip");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_pink_tulip");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_oxeye_daisy");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_cornflower");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_lily_of_the_valley");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_wither_rose");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_oak_sapling");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_spruce_sapling");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_birch_sapling");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_jungle_sapling");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_acacia_sapling");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_dark_oak_sapling");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_red_mushroom");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_brown_mushroom");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_fern");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_dead_bush");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_cactus");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_bamboo");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_crimson_fungus");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_warped_fungus");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_crimson_roots");
			hardcodedDefaultInteractionBlacklist.add("minecraft:potted_warped_roots");

			// by default nothing should be breakable. but gravestone/death chest-type mods need this special exception
			List<String> hardcodedDefaultBreakingWhitelist = Lists.newArrayList();
			hardcodedDefaultBreakingWhitelist.add("gravestone:gravestone");
			hardcodedDefaultBreakingWhitelist.add("minecraft:suspicious_sand");
			hardcodedDefaultBreakingWhitelist.add("minecraft:suspicious_gravel");
			hardcodedDefaultBreakingWhitelist.add("minecraft:decorated_pot");

			// default "do not drop items" blocks
			List<String> hardcodedDefaultNoDropsBlacklist = Lists.newArrayList();
			hardcodedDefaultNoDropsBlacklist.add("minecraft:cracked_stone_bricks");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:trapped_chest");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:scaffolding");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:acacia_wall_sign");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:oak_wall_sign");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:birch_wall_sign");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:spruce_wall_sign");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:jungle_wall_sign");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:dark_oak_wall_sign");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:bamboo_wall_sign");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:cherry_wall_sign");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:crimson_wall_sign");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:warped_wall_sign");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:mangrove_wall_sign");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:pale_oak_wall_sign");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:white_carpet");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:orange_carpet");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:magenta_carpet");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:light_blue_carpet");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:yellow_carpet");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:lime_carpet");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:pink_carpet");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:gray_carpet");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:light_gray_carpet");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:cyan_carpet");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:purple_carpet");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:blue_carpet");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:brown_carpet");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:green_carpet");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:red_carpet");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:black_carpet");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:black_carpet");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:decorated_pot");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:acacia_pressure_plate");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:oak_pressure_plate");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:spruce_pressure_plate");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:birch_pressure_plate");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:jungle_pressure_plate");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:dark_oak_pressure_plate");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:mangrove_pressure_plate");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:cherry_pressure_plate");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:pale_oak_pressure_plate");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:bamboo_pressure_plate");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:crimson_pressure_plate");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:warped_pressure_plate");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:stone_pressure_plate");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:polished_blackstone_pressure_plate");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:heavy_weighted_pressure_plate");
			hardcodedDefaultNoDropsBlacklist.add("minecraft:light_weighted_pressure_plate");

			// list of server options and comments
			builder.comment("Options for general mod behavior.").push("general");

			configVersion = builder.comment("You shouldn't manually change the version number.").translation("config.dimdungeons.configVersion").define("configVersion", DEFAULT_CONFIG_VERSION);

			globalBlockProtection = builder.comment("If set to FALSE the block protection on the dungeon dimension will be disabled, making the options in the next section useless.").translation("config.dimdungeons.globalBlockProtection").define("globalBlockProtection", true);
			hardcoreMode = builder.comment("If set to TRUE then dungeon keys are consumed whenever a player enters a dungeon portal.").translation("config.dimdungeons.hardcoreMode").define("hardcoreMode", false);
			hardcoreMultiplayerRadius = builder.comment("If hardcore mode is enabled then players within this radius will also enter the dungeon when the key is consumed.").translation("config.dimdungeons.hardcoreMultiplayerRadius").define("hardcoreMultiplayerRadius", DEFAULT_HARDCORE_RADIUS);
			disablePersonalDimSecurity = builder.comment("If set to TRUE then the permissions on the personal build dimension are ignored.").translation("config.dimdungeons.hardcoreMode").define("disablePersonalDimSecurity", false);
			disableAllDungeons = builder.comment("If set to TRUE then portals leading to the dungeon dimension will never open.").translation("config.dimdungeons.disableAllDungeons").define("disableAllDungeons", false);
			disablePersonalBuildDimension = builder.comment("If set to TRUE then portals leading to the personal build dimension will never open.").translation("config.dimdungeons.disablePersonalBuildDimension").define("disablePersonalBuildDimension", false);
			enableDebugCheats = builder.comment("If set to TRUE some cheats are available.").translation("config.dimdungeons.enableDebugCheats").define("enableDebugCheats", false);
			portalCooldownTicks = builder.comment("How many ticks the portal blocks cooldown for.").translation("config.dimdungeons.portalCooldownTicks").define("portalCooldownTicks", DEFAULT_PORTAL_TICKS);
			keyEnscriberDowngradeChanceFull = builder.comment("The odds of a Key Enscriber taking damage upon use, like an anvil, turning into a Used Key Enscriber. Range 0-100.").translation("config.dimdungeons.keyEnscriberDowngradeChanceFull").define("keyEnscriberDowngradeChanceFull", 100);
			keyEnscriberDowngradeChanceUsed = builder.comment("The odds of a Used Key Enscriber taking damage upon use, like an anvil, turning into a Damaged Key Enscriber. Range 0-100.").translation("config.dimdungeons.keyEnscriberDowngradeChanceUsed").define("keyEnscriberDowngradeChanceUsed", 100);
			keyEnscriberDowngradeChanceDamaged = builder.comment("The odds of a Damaged Key Enscriber being destroyed upon use, like a damaged anvil. Range 0-100.").translation("config.dimdungeons.keyEnscriberDowngradeChanceDamaged").define("keyEnscriberDowngradeChanceDamaged", 100);
			logLevel = builder.comment("Can be used to limit log spam. Can be set to 'all', 'warn', or 'error'.").translation("config.dimdungeons.logLevel").define("logLevel", "error");
			worldborderToRespect = builder.comment("Which dimension's worldborder to consider when activating keys. Using dimdungeons:dungeon_dimension may not work for everyone.").translation("config.dimdungeons.worldborderToRespect").define("worldborderToRespect", "dimdungeons:dungeon_dimension");
			chanceForThemeKeys = builder.comment("The chance for an enemy in a basic dungeon to be carrying a theme key.").translation("config.dimdungeons.chanceForThemeKeys").define("chanceForThemeKeys", DEFAULT_CHANCE_FOR_THEME_KEYS);
			dungeonBuildSpeed = builder.comment("The speed at which to build a dungeon. Value corresponds to the number of ticks skipped between chunks, to avoid lag spikes.").translation("config.dimdungeons.dungeonBuildSpeed").define("dungeonBuildSpeed", DEFAULT_BUILD_SPEED);
			builder.pop();
			builder.comment("Options for block behavior in the dungeon dimension.").push("blocks");
			breakingWhitelist = builder.comment("List of blocks which any player should be allowed to break, defying the block protection. (For example, gravestones or death chests.) Default value is empty.").translation("config.dimdungeons.breakingWhitelist").defineList("breakingWhitelist", hardcodedDefaultBreakingWhitelist, o -> o instanceof String);
			interactionBlacklist = builder.comment("List of blocks that players will be unable to interact with. It is strongly recommended to preserve the defaults.").translation("config.dimdungeons.interactionBlacklist").defineList("interactionBlacklist", hardcodedDefaultInteractionBlacklist, o -> o instanceof String);
			blockDropBlacklist = builder.comment("List of blocks that should never drop items if broken by any means in the dungeon dimension.").translation("config.dimdungeons.noDropsBlacklist").defineList("noDropsBlacklist", hardcodedDefaultNoDropsBlacklist, o -> o instanceof String);
			builder.pop();
		}
	}

	public static class ClientConfig
	{
		public final ModConfigSpec.BooleanValue showParticles;
		public final ModConfigSpec.BooleanValue playPortalSounds;

		ClientConfig(ModConfigSpec.Builder builder)
		{
			builder.comment("Options for client-side rendering.").push("render");
			showParticles = builder.comment("If set to FALSE, the portal keyhole block will not emit particles.").translation("config.dimdungeons.showParticles").define("showParticles", true);
			builder.pop();
			builder.comment("Options for client-side sounds.").push("audio");
			playPortalSounds = builder.comment("If set to FALSE, the portal keyhole block will not make ambient noises.").translation("config.dimdungeons.playPortalSounds").define("playPortalSounds", true);
			builder.pop();
		}
	}

	public static List<? extends List<String>> defaultBasicEntrances()
	{
		List<String> temp = Lists.newArrayList();
		List<List<String>> tempBasicEntrances = Lists.newArrayList();
		temp.add("dimdungeons:entrance_1");
		temp.add("dimdungeons:entrance_2");
		temp.add("dimdungeons:entrance_3");
		temp.add("dimdungeons:entrance_4");
		temp.add("dimdungeons:entrance_5");
		temp.add("dimdungeons:entrance_6");
		temp.add("dimdungeons:entrance_7");
		temp.add("dimdungeons:entrance_8");
		temp.add("dimdungeons:entrance_9");
		temp.add("dimdungeons:entrance_bw");
		temp.add("dimdungeons:entrance_firescenic");
		temp.add("dimdungeons:entrance_hokkucave");
		temp.add("dimdungeons:entrance_villagescenic");
		temp.add("dimdungeons:entrance_waterscenic");
		tempBasicEntrances.add(Lists.newArrayList(temp));
		temp.clear();

		return tempBasicEntrances;
	}

	public static List<? extends List<String>> defaultBasicFourways()
	{
		List<String> temp = Lists.newArrayList();
		List<List<String>> tempBasicFourways = Lists.newArrayList();
		temp.add("dimdungeons:fourway_1");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:fourway_2");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:fourway_3");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:fourway_4");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:fourway_5");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:fourway_6");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:combat_1");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:combat_2");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:combat_3");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:combat_4");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:combat_5");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:combat_6");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:farmland_puzzle_1");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:raft_fourway");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:books_2");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:disco_1");
		temp.add("dimdungeons:disco_2");
		temp.add("dimdungeons:disco_3");
		temp.add("dimdungeons:disco_4");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:redstrap_1");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:redore_1");
		temp.add("dimdungeons:redore_2");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hiddenpath_1");
		temp.add("dimdungeons:hiddenpath_2");
		temp.add("dimdungeons:hiddenpath_3");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:chain_1");
		temp.add("dimdungeons:chain_2");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:honeyfall_2");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:4way_firecombat");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:4way_firepuzzle");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:4way_firespecial");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:4way_firetrap");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:4way_waterscenic");
		tempBasicFourways.add(Lists.newArrayList(temp));
		temp.clear();

		return tempBasicFourways;
	}

	public static List<? extends List<String>> defaultBasicThreeways()
	{
		List<String> temp = Lists.newArrayList();
		List<List<String>> tempBasicThreeways = Lists.newArrayList();
		temp.add("dimdungeons:threeway_1");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:threeway_2");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:pistonwall_3");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:threeway_5");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:morethree_1");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:morethree_2");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:morethree_3");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:morethree_4");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:morethree_5");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:dripthree_1");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:tetris_1");
		temp.add("dimdungeons:tetris_2");
		temp.add("dimdungeons:tetris_3");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:redstrap_4");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:chesttrap_3");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:books_1");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:advice_2");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:advice_2"); // intentionally add it a second time to boost its odds a little bit
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:slotmachine_1");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:mazenotfound_2");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:firepath_5");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:honeyfall_4");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:bedroom_1");
		temp.add("dimdungeons:bedroom_2");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:3way_firecombat");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:3way_fireparkour");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:3way_firepuzzle");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:3way_firescenic");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:3way_firetrap");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:3way_waterscenic");
		tempBasicThreeways.add(Lists.newArrayList(temp));
		temp.clear();

		return tempBasicThreeways;
	}

	public static List<? extends List<String>> defaultBasicHallways()
	{
		List<String> temp = Lists.newArrayList();
		List<List<String>> tempBasicHallways = Lists.newArrayList();

		temp.add("dimdungeons:hallway_1");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hallway_2");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hallway_3");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hallway_4");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hallway_5");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hallway_6");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:mossyhall_1");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:redsand_3");
		temp.add("dimdungeons:redsand_4");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:coalhall_1");
		temp.add("dimdungeons:coalhall_2");
		temp.add("dimdungeons:coalhall_3");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:juke_1");
		temp.add("dimdungeons:juke_2");
		temp.add("dimdungeons:juke_3");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:advice_3");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:pistonwall_1");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:library_hall");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:chesttrap_1");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:books_3");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sand_1");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:driphall_1");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:driphall_2");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:moohall_1");
		temp.add("dimdungeons:moohall_2");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:redstrap_2");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:mazenotfound_3");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:crushhall_1");
		temp.add("dimdungeons:crushhall_2");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:tower_1");
		temp.add("dimdungeons:tower_2");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:yinyang_1");
		temp.add("dimdungeons:yinyang_2");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:waterhall_1");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:firepath_4");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:tempt_1");
		temp.add("dimdungeons:tempt_2");
		temp.add("dimdungeons:tempt_3");
		temp.add("dimdungeons:tempt_4");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:extrahall_1");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:extrahall_2");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hall_firecombat");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hall_firepuzzle");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hall_firescenic");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hall_firetrap");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hall_waterscenic");
		tempBasicHallways.add(Lists.newArrayList(temp));
		temp.clear();

		return tempBasicHallways;
	}

	public static List<? extends List<String>> defaultBasicCorners()
	{
		List<String> temp = Lists.newArrayList();
		List<List<String>> tempBasicCorners = Lists.newArrayList();

		temp.add("dimdungeons:corner_1");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_2");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_3");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_4");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_5");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_6");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_7");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_8");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:redsand_1");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:redsand_2");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:longcorner_1");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:longcorner_2");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:longcorner_3");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:longcorner_4");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:longcorner_5");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:icetrap_1");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:icetrap_2");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:redstrap_3");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:mazenotfound_1");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:skullcorner_1");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:easycorner_1");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:easycorner_2");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:easycorner_3");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:easycorner_4");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:easycorner_5");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:easycorner_6");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:firepath_2");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_firecombat");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_fireparkour");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_firepuzzle");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_firescenic");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_firetrap");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_watermaze");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_waterscenic");
		tempBasicCorners.add(Lists.newArrayList(temp));
		temp.clear();

		return tempBasicCorners;
	}

	public static List<? extends List<String>> defaultBasicEnds()
	{
		List<String> temp = Lists.newArrayList();
		List<List<String>> tempBasicEnds = Lists.newArrayList();

		temp.add("dimdungeons:deadend_1");
		temp.add("dimdungeons:deadend_2");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:deadend_3");
		temp.add("dimdungeons:deadend_4");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:coffin_1");
		temp.add("dimdungeons:coffin_2");
		temp.add("dimdungeons:coffin_3");
		temp.add("dimdungeons:coffin_4");
		temp.add("dimdungeons:coffin_5");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:advice_1");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:slotmachine_2");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:fightchest_1");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:portal_puzzle_1");
		temp.add("dimdungeons:portal_puzzle_2");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:magicpuzzle_1");
		temp.add("dimdungeons:magicpuzzle_2");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:speedpuzzle_1");
		temp.add("dimdungeons:speedpuzzle_2");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:restroom_1");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:restroom_2");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:restroom_3");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:restroom_4");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:restroom_5");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:shoutout_1");
		temp.add("dimdungeons:shoutout_2");
		temp.add("dimdungeons:shoutout_3");
		temp.add("dimdungeons:shoutout_4");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:spawner_1");
		temp.add("dimdungeons:spawner_2");
		temp.add("dimdungeons:spawner_3");
		temp.add("dimdungeons:spawner_4");
		temp.add("dimdungeons:spawner_5");
		temp.add("dimdungeons:spawner_6");
		temp.add("dimdungeons:spawner_6");
		temp.add("dimdungeons:spawner_6");
		temp.add("dimdungeons:spawner_6");
		temp.add("dimdungeons:spawner_6");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:redspuzzle_1");
		temp.add("dimdungeons:redspuzzle_2");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:redspuzzle_3");
		temp.add("dimdungeons:redspuzzle_4");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:deathtrap_1");
		temp.add("dimdungeons:deathtrap_2");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:deathtrap_3");
		temp.add("dimdungeons:deathtrap_4");
		temp.add("dimdungeons:deathtrap_5");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:keyroom_1");
		temp.add("dimdungeons:keyroom_2");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:keyroom_1"); // intentional duplicate
		temp.add("dimdungeons:keyroom_2");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:keyroom_3");
		temp.add("dimdungeons:keyroom_4");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:crueltrap_1");
		temp.add("dimdungeons:crueltrap_2");
		temp.add("dimdungeons:crueltrap_3");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:beacon_1");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:freebie_1");
		temp.add("dimdungeons:freebie_2");
		temp.add("dimdungeons:freebie_3");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:chesttrap_2");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:honeytrap_1");
		temp.add("dimdungeons:honeytrap_2");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sand_2");
		temp.add("dimdungeons:sand_3");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:blastchest_1");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:deadend_firecombat");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:deadend_firepuzzle");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:deadend_firesecret");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:deadend_firespecial");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:deadend_firetrap");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:deadend_watermaze");
		temp.add("dimdungeons:deadend_waterscenic");
		tempBasicEnds.add(Lists.newArrayList(temp));
		temp.clear();

		return tempBasicEnds;
	}

	public static List<? extends List<String>> defaultAdvancedEntrances()
	{
		return defaultBasicEntrances();
	}

	public static List<? extends List<String>> defaultAdvancedFourways()
	{
		List<String> temp = Lists.newArrayList();
		List<List<String>> tempAdvancedFourways = Lists.newArrayList();

		temp.add("dimdungeons:fourway_7");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:fourway_8");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:fourway_9");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:books_2");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:combat_1");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:combat_2");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:combat_3");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:combat_4");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:combat_5");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:combat_6");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:raft_fourway");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:books_2");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:disco_1");
		temp.add("dimdungeons:disco_2");
		temp.add("dimdungeons:disco_3");
		temp.add("dimdungeons:disco_4");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:redstrap_1");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:redore_1");
		temp.add("dimdungeons:redore_2");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hiddenpath_1");
		temp.add("dimdungeons:hiddenpath_2");
		temp.add("dimdungeons:hiddenpath_3");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:chain_2");
		temp.add("dimdungeons:chain_3");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:swimmaze_1");
		temp.add("dimdungeons:swimmaze_2");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:honeyfall_1");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:4way_fireparkour");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:4way_firecombat");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:4way_firepuzzle");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:4way_firespecial");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:4way_firetrap");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:4way_waterscenic");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:4way_firescenic");
		tempAdvancedFourways.add(Lists.newArrayList(temp));
		temp.clear();

		return tempAdvancedFourways;
	}

	public static List<? extends List<String>> defaultAdvancedThreeways()
	{
		List<String> temp = Lists.newArrayList();
		List<List<String>> tempAdvancedThreeways = Lists.newArrayList();

		temp.add("dimdungeons:threeway_3");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:threeway_4");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:threeway_5");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:books_1");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:dripthree_2");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:tetris_1");
		temp.add("dimdungeons:tetris_2");
		temp.add("dimdungeons:tetris_3");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:redstrap_4");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:chesttrap_4");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:advice_2");
		temp.add("dimdungeons:advice_5");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:slotmachine_1");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:pistonwall_4");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:firepath_6");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:honeyfall_3");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:bedroom_2");
		temp.add("dimdungeons:bedroom_3");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:morethree_1");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:morethree_2");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:morethree_3");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:morethree_4");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:morethree_5");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:3way_firecombat");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:3way_fireparkour");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:3way_firepuzzle");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:3way_firescenic");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:3way_firetrap");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:3way_waterscenic");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:3way_firespecial");
		tempAdvancedThreeways.add(Lists.newArrayList(temp));
		temp.clear();

		return tempAdvancedThreeways;
	}

	public static List<? extends List<String>> defaultAdvancedHallways()
	{
		List<String> temp = Lists.newArrayList();
		List<List<String>> tempAdvancedHallways = Lists.newArrayList();

		temp.add("dimdungeons:extrahall_1");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:extrahall_2");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:extrahall_3");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:extrahall_4");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:extrahall_5");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:coalhall_1");
		temp.add("dimdungeons:coalhall_2");
		temp.add("dimdungeons:coalhall_3");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:juke_1");
		temp.add("dimdungeons:juke_2");
		temp.add("dimdungeons:juke_3");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:advice_3");
		temp.add("dimdungeons:advice_6");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:chesttrap_1");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:mossyhall_1");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:pistonwall_2");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:books_3");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sand_1");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:driphall_1");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:driphall_2");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:moohall_1");
		temp.add("dimdungeons:moohall_2");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:redstrap_2");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:crushhall_3");
		temp.add("dimdungeons:crushhall_4");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:yinyang_1");
		temp.add("dimdungeons:yinyang_2");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:waterhall_1");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:firepath_1");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:tempt_1");
		temp.add("dimdungeons:tempt_2");
		temp.add("dimdungeons:tempt_3");
		temp.add("dimdungeons:tempt_4");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:tower_1");
		temp.add("dimdungeons:tower_2");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hall_waterparkour");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hall_firecombat");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hall_fireparkour");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hall_firepuzzle");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hall_firescenic");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hall_firetrap");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hall_waterscenic");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hall_firespecial");
		tempAdvancedHallways.add(Lists.newArrayList(temp));
		temp.clear();

		return tempAdvancedHallways;
	}

	public static List<? extends List<String>> defaultAdvancedCorners()
	{
		List<String> temp = Lists.newArrayList();
		List<List<String>> tempAdvancedCorners = Lists.newArrayList();

		temp.add("dimdungeons:corner_1");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_4");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_5");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_6");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_7");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:longcorner_1");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:longcorner_2");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:longcorner_3");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:longcorner_4");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:longcorner_5");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hardcorner_1");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hardcorner_2");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hardcorner_3");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hardcorner_4");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hardcorner_5");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:hardcorner_6");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:firepath_3");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:redsand_2");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:icetrap_2");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:redstrap_3");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:skullcorner_2");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_firecombat");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_fireparkour");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_firepuzzle");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_firescenic");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_firetrap");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_watermaze");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_waterscenic");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:corner_firespecial");
		tempAdvancedCorners.add(Lists.newArrayList(temp));
		temp.clear();

		return tempAdvancedCorners;
	}

	public static List<? extends List<String>> defaultAdvancedEnds()
	{
		List<String> temp = Lists.newArrayList();
		List<List<String>> tempAdvancedEnds = Lists.newArrayList();

		temp.add("dimdungeons:deadend_5");
		temp.add("dimdungeons:deadend_6");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:deadend_7");
		temp.add("dimdungeons:deadend_8");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:advice_1");
		temp.add("dimdungeons:advice_4");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:redspuzzle_1");
		temp.add("dimdungeons:redspuzzle_2");
		temp.add("dimdungeons:redspuzzle_3");
		temp.add("dimdungeons:redspuzzle_4");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:deathtrap_1");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:deathtrap_2");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:deathtrap_3");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:deathtrap_4");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:deathtrap_5");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:keytrap_1");
		temp.add("dimdungeons:keytrap_2");
		temp.add("dimdungeons:keytrap_3");
		temp.add("dimdungeons:keytrap_4");
		temp.add("dimdungeons:keytrap_5");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:library_end");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:magicpuzzle_1");
		temp.add("dimdungeons:magicpuzzle_2");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:magicpuzzle_3");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:speedpuzzle_3");
		temp.add("dimdungeons:speedpuzzle_4");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:endportal_1");
		temp.add("dimdungeons:endportal_2");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:honeytrap_3");
		temp.add("dimdungeons:honeytrap_4");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:beacon_2");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:portal_puzzle_1");
		temp.add("dimdungeons:portal_puzzle_2");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:fightchest_1");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:slotmachine_2");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sand_2");
		temp.add("dimdungeons:sand_3");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:blastchest_1");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:shoutout_1");
		temp.add("dimdungeons:shoutout_2");
		temp.add("dimdungeons:shoutout_3");
		temp.add("dimdungeons:shoutout_4");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:restroom_1");
		temp.add("dimdungeons:restroom_2");
		temp.add("dimdungeons:restroom_3");
		temp.add("dimdungeons:restroom_4");
		temp.add("dimdungeons:restroom_5");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:deadend_firecombat");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:deadend_firemaze");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:deadend_firepuzzle");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:deadend_firesecret");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:deadend_firespecial");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:deadend_firetrap");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:deadend_watermaze");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:deadend_waterscenic");
		tempAdvancedEnds.add(Lists.newArrayList(temp));
		temp.clear();

		return tempAdvancedEnds;
	}

	public static List<? extends List<String>> defaultAdvancedLarge()
	{
		List<String> temp = Lists.newArrayList();
		List<List<String>> tempAdvancedLarge = Lists.newArrayList();
		temp.add("dimdungeons:large_maze");
		temp.add("dimdungeons:large_bricks");
		temp.add("dimdungeons:large_ballroom");
		temp.add("dimdungeons:large_garage");
		temp.add("dimdungeons:large_jetcoaster");
		temp.add("dimdungeons:large_slime");
		temp.add("dimdungeons:large_archery");
		temp.add("dimdungeons:large_hallways");
		tempAdvancedLarge.add(Lists.newArrayList(temp));
		temp.clear();

		return tempAdvancedLarge;
	}

	public static List<? extends String> defaultBasicEnemySet1()
	{
		List<String> temp = Lists.newArrayList();
		temp.add("enemy01");
		temp.add("enemy02");
		temp.add("enemy03");
		temp.add("enemy04");

		return temp;
	}

	public static List<? extends String> defaultBasicEnemySet2()
	{
		List<String> temp = Lists.newArrayList();
		temp.add("enemy05");
		temp.add("enemy06");
		temp.add("enemy07");
		temp.add("enemy08");

		return temp;
	}

	public static List<? extends String> defaultAdvancedEnemySet1()
	{
		List<String> temp = Lists.newArrayList();
		temp.add("enemy17");
		temp.add("enemy10");
		temp.add("enemy11");
		temp.add("enemy12");

		return temp;
	}

	public static List<? extends String> defaultAdvancedEnemySet2()
	{
		List<String> temp = Lists.newArrayList();
		temp.add("enemy13");
		temp.add("enemy14");
		temp.add("enemy15");
		temp.add("enemy16");

		return temp;
	}

	// this takes themeNum as a parameter to make the loop where it is used more readable
	// I'm trying to hardcode initial values for lists of lists of strings in the most concise and readable way possible
	public static List<? extends String> defaultThemeEnemySet1(int themeNum)
	{
		if (themeNum == 1)
		{
			return Lists.newArrayList("enemy13", "enemy13", "enemy09", "enemy09", "enemy14", "enemy18");
		}
		if (themeNum == 2)
		{
			return Lists.newArrayList("enemy03", "enemy19", "enemy09", "enemy20");
		}

		return defaultBasicEnemySet1();
	}

	// this takes themeNum as a parameter to make the loop where it is used more readable
	// I'm trying to hardcode initial values for lists of lists of strings in the most concise and readable way possible
	public static List<? extends String> defaultThemeEnemySet2(int themeNum)
	{
		if (themeNum == 1)
		{
			return Lists.newArrayList("enemy13", "enemy13", "enemy17", "enemy17", "enemy14", "enemy18");
		}
		if (themeNum == 2)
		{
			return Lists.newArrayList("enemy03", "enemy19", "enemy17", "enemy20");
		}

		return defaultBasicEnemySet2();
	}

	public static List<? extends String> defaultSewersEnemySet1()
	{
		return Lists.newArrayList("enemy21", "enemy01", "enemy22");
	}

	public static List<? extends String> defaultSewersEnemySet2()
	{
		return Lists.newArrayList("enemy23");
	}

	// this function is silly in purpose, but it is similar to the other hardcoded functions for the tiered dungeons
	// I just named all the default theme rooms consistently so that this works
	public static List<? extends List<String>> makeDefaultThemeRoomSet(int themeNum, String roomPart, int numRoomsInSet)
	{
		List<List<String>> returnList = Lists.newArrayList();

		// make the room sets have just one room each
		for (int i = 0; i < numRoomsInSet; i++)
		{
			List<String> temp = Lists.newArrayList();
			temp.add("dimdungeons:theme" + themeNum + "_" + roomPart + (i + 1));
			returnList.add(temp);
		}

		return returnList;
	}

	// as an exception to the comment above makeDefaultThemeRoomSet()
	// this function builds a list of rooms with a different naming convention (used in theme2)
	public static List<? extends List<String>> makeDefaultThemeRoomSetAlternate(int themeNum, int numRoomsInSet)
	{
		List<List<String>> returnList = Lists.newArrayList();

		// make the room sets have just one room each
		for (int i = 0; i < numRoomsInSet; i++)
		{
			List<String> temp = Lists.newArrayList();
			temp.add("dimdungeons:theme" + themeNum + "_room" + (i / 10) + "" + (i % 10));
			returnList.add(temp);
		}

		return returnList;
	}

	public static List<? extends List<String>> defaultSewersEntrances()
	{
		List<String> temp = Lists.newArrayList();
		List<List<String>> tempEntrances = Lists.newArrayList();
		temp.add("dimdungeons:sewers_beginroom_base");
		tempEntrances.add(Lists.newArrayList(temp));
		temp.clear();

		return tempEntrances;
	}

	public static List<? extends List<String>> defaultSewersFourways()
	{
		List<String> temp = Lists.newArrayList();
		List<List<String>> tempFourways = Lists.newArrayList();
		temp.add("dimdungeons:sewers_cross_01vf");
		tempFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_cross_01vcf");
		tempFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_cross_02vf");
		tempFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_cross_02vcf");
		tempFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_cross_03vf");
		tempFourways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_cross_03vcf");
		tempFourways.add(Lists.newArrayList(temp));
		temp.clear();

		return tempFourways;
	}

	public static List<? extends List<String>> defaultSewersThreeways()
	{
		List<String> temp = Lists.newArrayList();
		List<List<String>> tempThreeways = Lists.newArrayList();
		temp.add("dimdungeons:sewers_tsection_01vf");
		tempThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_tsection_01vcf");
		tempThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_tsection_02vf");
		tempThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_tsection_02vcf");
		tempThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_tsection_03vf");
		tempThreeways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_tsection_03vcf");
		tempThreeways.add(Lists.newArrayList(temp));
		temp.clear();

		return tempThreeways;
	}

	public static List<? extends List<String>> defaultSewersHallways()
	{
		List<String> temp = Lists.newArrayList();
		List<List<String>> tempHallways = Lists.newArrayList();
		temp.add("dimdungeons:sewers_straight_01vf");
		tempHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_straight_01vcf");
		tempHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_straight_02vf");
		tempHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_straight_02vcf");
		tempHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_straight_03vcf");
		tempHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_straight_03vf");
		tempHallways.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_straight_04vcf");
		tempHallways.add(Lists.newArrayList(temp));
		temp.clear();

		return tempHallways;
	}

	public static List<? extends List<String>> defaultSewersCorners()
	{
		List<String> temp = Lists.newArrayList();
		List<List<String>> tempCorners = Lists.newArrayList();
		temp.add("dimdungeons:sewers_corner_01vf");
		tempCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_corner_01vcf");
		tempCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_corner_02vf");
		tempCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_corner_02vcf");
		tempCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_corner_03vf");
		tempCorners.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_corner_03vcf");
		tempCorners.add(Lists.newArrayList(temp));
		temp.clear();

		return tempCorners;
	}

	public static List<? extends List<String>> defaultSewersEnds()
	{
		List<String> temp = Lists.newArrayList();
		List<List<String>> tempEnds = Lists.newArrayList();
		// sewers_finalboss_01vf?
		temp.add("dimdungeons:sewers_bossroom_01");
		tempEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_bossroom_02");
		tempEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_bossroom_03");
		tempEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_bossroom_04");
		tempEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_bossroom_05");
		tempEnds.add(Lists.newArrayList(temp));
		temp.clear();
		temp.add("dimdungeons:sewers_bossroom_06");
		tempEnds.add(Lists.newArrayList(temp));
		temp.clear();

		return tempEnds;
	}

	// used by buildDefaultEnemyDefinitions() to hardcode default enemy data concisely and clearly
	private static EnemyDefinition makeEnemyDef(String baseEntity, double healthScaling, double speedScaling, double meleeScaling, double scaleScaling, String mainWeapon, String customName, PotionEffectDefinition... effects)
	{
		EnemyDefinition def = new EnemyDefinition();
		def.baseEntity = baseEntity;
		def.healthScaling = healthScaling;
		def.speedScaling = speedScaling;
		def.meleeScaling = meleeScaling;
		def.scaleScaling = scaleScaling;
		def.mainWeapon = mainWeapon;
		def.customName = customName;
		def.potionEffects = new ArrayList<>();
		for (int i = 0; i < 3; i++)
		{
			def.potionEffects.add(i < effects.length ? effects[i] : new PotionEffectDefinition());
		}
		return def;
	}

	private static PotionEffectDefinition makePotionEffect(String effectId, int level, int chance)
	{
		PotionEffectDefinition p = new PotionEffectDefinition();
		p.effectId = effectId;
		p.effectLevel = level;
		p.effectChance = chance;
		return p;
	}

	public static List<EnemyDefinition> buildDefaultEnemyDefinitions()
	{
		List<EnemyDefinition> list = Lists.newArrayList();

		// some hardcoded weapon items for enemies
		String FIREWORKS_CROSSBOW = "{components: {\"minecraft:enchantments\": {\"minecraft:quick_charge\": 2, \"minecraft:multishot\": 1}, \"minecraft:charged_projectiles\": [{components: {\"minecraft:fireworks\": {explosions: [{fade_colors: [8073150], has_trail: 1b, shape: \"star\", colors: [15790320], has_twinkle: 1b}], flight_duration: 2b}, \"minecraft:intangible_projectile\": {}}, id: \"minecraft:firework_rocket\"}, {components: {\"minecraft:fireworks\": {explosions: [{fade_colors: [8073150], has_trail: 1b, shape: \"star\", colors: [15790320], has_twinkle: 1b}], flight_duration: 2b}, \"minecraft:intangible_projectile\": {}}, id: \"minecraft:firework_rocket\"}, {components: {\"minecraft:fireworks\": {explosions: [{fade_colors: [8073150], has_trail: 1b, shape: \"star\", colors: [15790320], has_twinkle: 1b}], flight_duration: 2b}, \"minecraft:intangible_projectile\": {}}, id: \"minecraft:firework_rocket\"}]}, count: 1, id: \"minecraft:crossbow\"}";
		String TRIDENT = "{count: 1, id: \"minecraft:trident\"}";
		String DIAMOND_SWORD = "{components: {\"minecraft:enchantments\": {\"minecraft:sharpness\": 3}}, count: 1, id: \"minecraft:diamond_sword\"}";
		String DIAMOND_AXE = "{components: {\"minecraft:enchantments\": {\"minecraft:sharpness\": 3}}, count: 1, id: \"minecraft:diamond_axe\"}";
		String IRON_SPEAR = "{components: {\"minecraft:enchantments\": {\"minecraft:sharpness\": 3}}, count: 1, id: \"minecraft:iron_spear\"}";

		PotionEffectDefinition SOMETIMES_STRENGTH = makePotionEffect("minecraft:strength", 1, 40);
		PotionEffectDefinition SOMETIMES_INVISIBLE = makePotionEffect("minecraft:invisibility", 1, 40);
		PotionEffectDefinition RARELY_INVISIBLE = makePotionEffect("minecraft:invisibility", 1, 10);
		PotionEffectDefinition SOMETIMES_FAST = makePotionEffect("minecraft:speed", 1, 40);
		PotionEffectDefinition FIRE_IMMUNE = makePotionEffect("minecraft:fire_resistance", 1, 100);
		PotionEffectDefinition EXTRA_FAST = makePotionEffect("minecraft:speed", 2, 100);
		PotionEffectDefinition JUMP_BOOST = makePotionEffect("minecraft:jump_boost", 2, 100);


		// baseEntity, healthScaling, speedScaling, meleeScaling, scaleScaling, mainWeapon, customName
		//                                  entity                  hp,  spd, dam, siz, main
		/* enemy01 */ list.add(makeEnemyDef("minecraft:zombie", 	1.2, 0.8, 1.0, 1.5, "", "enemy.dimdungeons.enemy01", SOMETIMES_STRENGTH));
		/* enemy02 */ list.add(makeEnemyDef("minecraft:pillager", 	1.0, 1.0, 1.0, 1.0, FIREWORKS_CROSSBOW, "enemy.dimdungeons.enemy02", RARELY_INVISIBLE));
		/* enemy03 */ list.add(makeEnemyDef("minecraft:husk", 		1.0, 1.2, 1.0, 1.0, "", "enemy.dimdungeons.enemy03", SOMETIMES_STRENGTH));
		/* enemy04 */ list.add(makeEnemyDef("minecraft:drowned", 	1.0, 1.0, 1.25, 1.0, "", "enemy.dimdungeons.enemy04", RARELY_INVISIBLE));
		/* enemy05 */ list.add(makeEnemyDef("minecraft:skeleton", 	1.0, 1.0, 1.25, 1.0, "", "enemy.dimdungeons.enemy05", RARELY_INVISIBLE));
		/* enemy06 */ list.add(makeEnemyDef("minecraft:stray", 		1.2, 0.8, 1.0, 1.0, "", "enemy.dimdungeons.enemy06", SOMETIMES_FAST, RARELY_INVISIBLE));
		/* enemy07 */ list.add(makeEnemyDef("minecraft:creeper", 	0.8, 1.2, 1.0, 1.0, "", "enemy.dimdungeons.enemy07", SOMETIMES_FAST));
		/* enemy08 */ list.add(makeEnemyDef("minecraft:wither_skeleton", 1.0, 1.0, 1.0, 1.0, "", "enemy.dimdungeons.enemy08", RARELY_INVISIBLE));
		/* enemy09 */ list.add(makeEnemyDef("minecraft:blaze", 		1.0, 1.4, 1.0, 1.0, "", "enemy.dimdungeons.enemy09"));
		/* enemy10 */ list.add(makeEnemyDef("minecraft:ghast", 		2.0, 1.5, 1.0, 0.4, "", "enemy.dimdungeons.enemy10"));
		/* enemy11 */ list.add(makeEnemyDef("minecraft:vex", 		1.0, 1.0, 1.5, 1.4, "", "enemy.dimdungeons.enemy11", FIRE_IMMUNE));
		/* enemy12 */ list.add(makeEnemyDef("minecraft:drowned", 	1.2, 1.1, 1.25, 1.0, TRIDENT, "enemy.dimdungeons.enemy12", FIRE_IMMUNE));
		/* enemy13 */ list.add(makeEnemyDef("minecraft:wither_skeleton", 1.2, 1.4, 1.2, 1.0, DIAMOND_SWORD, "enemy.dimdungeons.enemy13", SOMETIMES_INVISIBLE));
		/* enemy14 */ list.add(makeEnemyDef("minecraft:hoglin", 	1.0, 1.2, 1.0, 1.0, "", "enemy.dimdungeons.enemy14", JUMP_BOOST, FIRE_IMMUNE));
		/* enemy15 */ list.add(makeEnemyDef("minecraft:vindicator", 1.0, 1.2, 1.0, 1.0, "", "enemy.dimdungeons.enemy15", SOMETIMES_STRENGTH, FIRE_IMMUNE));
		/* enemy16 */ list.add(makeEnemyDef("minecraft:witch", 		1.0, 1.2, 1.0, 1.0, "", "enemy.dimdungeons.enemy16", SOMETIMES_INVISIBLE, FIRE_IMMUNE));
		/* enemy17 */ list.add(makeEnemyDef("minecraft:blaze", 		1.5, 1.4, 1.0, 1.0, "", "enemy.dimdungeons.enemy17", SOMETIMES_INVISIBLE));
		/* enemy18 */ list.add(makeEnemyDef("minecraft:piglin_brute", 0.8, 1.0, 1.0, 1.0, DIAMOND_AXE, "enemy.dimdungeons.enemy18", FIRE_IMMUNE));
		/* enemy19 */ list.add(makeEnemyDef("minecraft:magma_cube", 1.0, 2.0, 2.0, 1.5, "", "enemy.dimdungeons.enemy19"));
		/* enemy20 */ list.add(makeEnemyDef("minecraft:parched", 	2.0, 0.7, 3.0, 3.0, "", "enemy.dimdungeons.enemy20", FIRE_IMMUNE));
		/* enemy21 */ list.add(makeEnemyDef("minecraft:bogged", 	1.2, 1.2, 1.5, 1.25, "", "enemy.dimdungeons.enemy21"));
		/* enemy22 */ list.add(makeEnemyDef("minecraft:zombie_villager", 1.2, 1.2, 1.25, 1.0, "", "enemy.dimdungeons.enemy22"));
		/* enemy23 */ list.add(makeEnemyDef("minecraft:slime",		0.8, 2.0, 1.0, 1.5, "", "enemy.dimdungeons.enemy23", EXTRA_FAST));
		/* enemy24 */ list.add(makeEnemyDef("minecraft:guardian", 	0.8, 1.0, 1.0, 1.0, "", "enemy.dimdungeons.enemy24", SOMETIMES_INVISIBLE));
		/* enemy25 */ list.add(makeEnemyDef("minecraft:enderman", 	1.0, 1.0, 1.0, 1.0, "", "enemy.dimdungeons.enemy25"));
		/* enemy26 */ list.add(makeEnemyDef("minecraft:enderman", 	0.8, 1.25, 1.2, 0.4, "", "enemy.dimdungeons.enemy26"));
		/* enemy27 */ list.add(makeEnemyDef("minecraft:zombie", 	1.0, 1.5, 1.0, 1.5, IRON_SPEAR, "enemy.dimdungeons.enemy27"));

		return list;
	}

	// any config that has to deal with datapacks
	public static class CommonConfig
	{
		// tier 1
		public final ModConfigSpec.ConfigValue<List<? extends List<String>>> basicEntrances;
		public final ModConfigSpec.ConfigValue<List<? extends List<String>>> basicFourways;
		public final ModConfigSpec.ConfigValue<List<? extends List<String>>> basicThreeways;
		public final ModConfigSpec.ConfigValue<List<? extends List<String>>> basicHallways;
		public final ModConfigSpec.ConfigValue<List<? extends List<String>>> basicCorners;
		public final ModConfigSpec.ConfigValue<List<? extends List<String>>> basicEnds;

		// tier 2
		public final ModConfigSpec.ConfigValue<List<? extends List<String>>> advancedEntrances;
		public final ModConfigSpec.ConfigValue<List<? extends List<String>>> advancedFourways;
		public final ModConfigSpec.ConfigValue<List<? extends List<String>>> advancedThreeways;
		public final ModConfigSpec.ConfigValue<List<? extends List<String>>> advancedHallways;
		public final ModConfigSpec.ConfigValue<List<? extends List<String>>> advancedCorners;
		public final ModConfigSpec.ConfigValue<List<? extends List<String>>> advancedEnds;
		public final ModConfigSpec.ConfigValue<List<? extends List<String>>> advancedLarge;

		public final ConfigValue<Integer> numberOfThemes;

		public static class ThemeConfigStructure
		{
			public ModConfigSpec.ConfigValue<List<? extends List<String>>> themeEntrances;
			public ModConfigSpec.ConfigValue<List<? extends List<String>>> themeFourways;
			public ModConfigSpec.ConfigValue<List<? extends List<String>>> themeThreeways;
			public ModConfigSpec.ConfigValue<List<? extends List<String>>> themeHallways;
			public ModConfigSpec.ConfigValue<List<? extends List<String>>> themeCorners;
			public ModConfigSpec.ConfigValue<List<? extends List<String>>> themeEnds;
			public ModConfigSpec.ConfigValue<List<? extends String>> themeEnemySet1;
			public ModConfigSpec.ConfigValue<List<? extends String>> themeEnemySet2;
			public ConfigValue<Double> themeEnemyHealthScaling;
			public ConfigValue<Integer> themeDungeonSize;
		}

		// themes
		List<ThemeConfigStructure> allThemeConfigs;

		CommonConfig(ModConfigSpec.Builder builder)
		{
			// room generation for tier 1 dungeons
			builder.comment("Room Selections for Basic Dungeons").push("roomsTier1");
			basicEntrances = builder.translation("config.dimdungeons.basicEntrances").define("basicEntrances", defaultBasicEntrances());
			basicFourways = builder.translation("config.dimdungeons.basicFourways").define("basicFourways", defaultBasicFourways());
			basicThreeways = builder.translation("config.dimdungeons.basicThreeways").define("basicThreeways", defaultBasicThreeways());
			basicHallways = builder.translation("config.dimdungeons.basicHallways").define("basicHallways", defaultBasicHallways());
			basicCorners = builder.translation("config.dimdungeons.basicCorners").define("basicCorners", defaultBasicCorners());
			basicEnds = builder.translation("config.dimdungeons.basicEnds").define("basicEnds", defaultBasicEnds());
			builder.pop();

			// room generation for tier 2 dungeons
			builder.comment("Room Selections for Advanced Dungeons").push("roomsTier2");
			advancedEntrances = builder.translation("config.dimdungeons.advancedEntrances").define("advancedEntrances", defaultAdvancedEntrances());
			advancedFourways = builder.translation("config.dimdungeons.advancedFourways").define("advancedFourways", defaultAdvancedFourways());
			advancedThreeways = builder.translation("config.dimdungeons.advancedThreeways").define("advancedThreeways", defaultAdvancedThreeways());
			advancedHallways = builder.translation("config.dimdungeons.advancedHallways").define("advancedHallways", defaultAdvancedHallways());
			advancedCorners = builder.translation("config.dimdungeons.advancedCorners").define("advancedCorners", defaultAdvancedCorners());
			advancedEnds = builder.translation("config.dimdungeons.advancedEnds").define("advancedEnds", defaultAdvancedEnds());
			advancedLarge = builder.translation("config.dimdungeons.advancedLarge").define("advancedLarge", defaultAdvancedLarge());
			builder.pop();

			// number of themes is now in its own section (now that enemy sets have moved)
			builder.comment("Theme Configs").push("themeConfigs");
			numberOfThemes = builder.comment("The number of themes to expect in the common config.").translation("config.dimdungeons.numberOfThemes").define("numberOfThemes", DEFAULT_NUMBER_OF_THEMES);
			builder.pop();

			//
			// BEGIN DEFAULT THEME CONFIG
			//
			allThemeConfigs = new ArrayList<ThemeConfigStructure>();

			// room generation for theme1
			ThemeConfigStructure theme1 = new ThemeConfigStructure();
			int theme = 1;
			builder.comment("Settings for Theme " + theme).push("dungeonTheme" + theme);
			theme1.themeEntrances = builder.translation("config.dimdungeons.themeEntrances" + theme).define("themeEntrances" + theme, makeDefaultThemeRoomSet(theme, "entrance", 3));
			theme1.themeFourways = builder.translation("config.dimdungeons.themeFourways" + theme).define("themeFourways" + theme, makeDefaultThemeRoomSet(theme, "fourway", 6));
			theme1.themeThreeways = builder.translation("config.dimdungeons.basicThreeways" + theme).define("themeThreeways" + theme, makeDefaultThemeRoomSet(theme, "threeway", 6));
			theme1.themeHallways = builder.translation("config.dimdungeons.basicHallways" + theme).define("themeHallways" + theme, makeDefaultThemeRoomSet(theme, "hallway", 6));
			theme1.themeCorners = builder.translation("config.dimdungeons.basicCorners" + theme).define("themeCorners" + theme, makeDefaultThemeRoomSet(theme, "corner", 6));
			theme1.themeEnds = builder.translation("config.dimdungeons.basicEnds" + theme).define("themeEnds" + theme, makeDefaultThemeRoomSet(theme, "end", 6));
			theme1.themeEnemySet1 = builder.translation("config.dimdungeons.basicEnemySet1_" + theme).define("themeEnemySet1_" + theme, defaultThemeEnemySet1(theme));
			theme1.themeEnemySet2 = builder.translation("config.dimdungeons.basicEnemySet2_" + theme).define("themeEnemySet2_" + theme, defaultThemeEnemySet2(theme));
			theme1.themeEnemyHealthScaling = builder.translation("config.dimdungeons.themeEnemyHealthScaling" + theme).define("themeEnemyHealthScaling" + theme, 1.0);
			theme1.themeDungeonSize = builder.translation("config.dimdungeons.themeDungeonSize" + theme).define("themeDungeonSize" + theme, DEFAULT_THEME_DUNGEON_SIZE);
			builder.pop();
			allThemeConfigs.add(theme - 1, theme1);

			// room generation for theme2
			ThemeConfigStructure theme2 = new ThemeConfigStructure();
			theme = 2;
			builder.comment("Settings for Theme " + theme).push("dungeonTheme" + theme);
			theme2.themeEntrances = builder.translation("config.dimdungeons.themeEntrances" + theme).define("themeEntrances" + theme, makeDefaultThemeRoomSet(theme, "entrance", 4));
			theme2.themeFourways = builder.translation("config.dimdungeons.themeFourways" + theme).define("themeFourways" + theme, makeDefaultThemeRoomSetAlternate(theme, 32));
			theme2.themeThreeways = builder.translation("config.dimdungeons.basicThreeways" + theme).define("themeThreeways" + theme, makeDefaultThemeRoomSet(theme, "threeway", 1));
			theme2.themeHallways = builder.translation("config.dimdungeons.basicHallways" + theme).define("themeHallways" + theme, makeDefaultThemeRoomSet(theme, "hallway", 1));
			theme2.themeCorners = builder.translation("config.dimdungeons.basicCorners" + theme).define("themeCorners" + theme, makeDefaultThemeRoomSet(theme, "corner", 1));
			theme2.themeEnds = builder.translation("config.dimdungeons.basicEnds" + theme).define("themeEnds" + theme, makeDefaultThemeRoomSet(theme, "end", 1));
			theme2.themeEnemySet1 = builder.translation("config.dimdungeons.basicEnemySet1_" + theme).define("themeEnemySet1_" + theme, defaultThemeEnemySet1(theme));
			theme2.themeEnemySet2 = builder.translation("config.dimdungeons.basicEnemySet2_" + theme).define("themeEnemySet2_" + theme, defaultThemeEnemySet2(theme));
			theme2.themeEnemyHealthScaling = builder.translation("config.dimdungeons.themeEnemyHealthScaling" + theme).define("themeEnemyHealthScaling" + theme, 1.0);
			theme2.themeDungeonSize = builder.translation("config.dimdungeons.themeDungeonSize" + theme).define("themeDungeonSize" + theme, DEFAULT_THEME_DUNGEON_SIZE);
			builder.pop();
			allThemeConfigs.add(theme - 1, theme2);

			// room generation for theme3
			ThemeConfigStructure theme3 = new ThemeConfigStructure();
			theme = 3;
			builder.comment("Settings for Theme " + theme).push("dungeonTheme" + theme);
			theme3.themeEntrances = builder.translation("config.dimdungeons.themeEntrances" + theme).define("themeEntrances" + theme, defaultSewersEntrances());
			theme3.themeFourways = builder.translation("config.dimdungeons.themeFourways" + theme).define("themeFourways" + theme, defaultSewersFourways());
			theme3.themeThreeways = builder.translation("config.dimdungeons.basicThreeways" + theme).define("themeThreeways" + theme, defaultSewersThreeways());
			theme3.themeHallways = builder.translation("config.dimdungeons.basicHallways" + theme).define("themeHallways" + theme, defaultSewersHallways());
			theme3.themeCorners = builder.translation("config.dimdungeons.basicCorners" + theme).define("themeCorners" + theme, defaultSewersCorners());
			theme3.themeEnds = builder.translation("config.dimdungeons.basicEnds" + theme).define("themeEnds" + theme, defaultSewersEnds());
			theme3.themeEnemySet1 = builder.translation("config.dimdungeons.basicEnemySet1_" + theme).define("themeEnemySet1_" + theme, defaultSewersEnemySet1());
			theme3.themeEnemySet2 = builder.translation("config.dimdungeons.basicEnemySet2_" + theme).define("themeEnemySet2_" + theme, defaultSewersEnemySet2());
			theme3.themeEnemyHealthScaling = builder.translation("config.dimdungeons.themeEnemyHealthScaling" + theme).define("themeEnemyHealthScaling" + theme, 1.0);
			theme3.themeDungeonSize = builder.translation("config.dimdungeons.themeDungeonSize" + theme).define("themeDungeonSize" + theme, DEFAULT_THEME_DUNGEON_SIZE);
			builder.pop();
			allThemeConfigs.add(theme - 1, theme3);

			// handle each unused theme with a separate section in a loop
			for (int i = 4; i <= MAXIMUM_NUMBER_OF_THEMES; i++)
			{
				int numEntrances = 0;
				int numOtherRooms = 0;

				ThemeConfigStructure temp = new ThemeConfigStructure();
				builder.comment("Settings for Theme " + i).push("dungeonTheme" + i);
				temp.themeEntrances = builder.translation("config.dimdungeons.themeEntrances" + i).define("themeEntrances" + i, makeDefaultThemeRoomSet(i, "entrance", numEntrances));
				temp.themeFourways = builder.translation("config.dimdungeons.themeFourways" + i).define("themeFourways" + i, makeDefaultThemeRoomSet(i, "fourway", numOtherRooms));
				temp.themeThreeways = builder.translation("config.dimdungeons.basicThreeways" + i).define("themeThreeways" + i, makeDefaultThemeRoomSet(i, "threeway", numOtherRooms));
				temp.themeHallways = builder.translation("config.dimdungeons.basicHallways" + i).define("themeHallways" + i, makeDefaultThemeRoomSet(i, "hallway", numOtherRooms));
				temp.themeCorners = builder.translation("config.dimdungeons.basicCorners" + i).define("themeCorners" + i, makeDefaultThemeRoomSet(i, "corner", numOtherRooms));
				temp.themeEnds = builder.translation("config.dimdungeons.basicEnds" + i).define("themeEnds" + i, makeDefaultThemeRoomSet(i, "end", numOtherRooms));
				temp.themeEnemySet1 = builder.translation("config.dimdungeons.basicEnemySet1_" + i).define("themeEnemySet1_" + i, defaultThemeEnemySet1(i));
				temp.themeEnemySet2 = builder.translation("config.dimdungeons.basicEnemySet2_" + i).define("themeEnemySet2_" + i, defaultThemeEnemySet2(i));
				temp.themeEnemyHealthScaling = builder.translation("config.dimdungeons.themeEnemyHealthScaling" + i).define("themeEnemyHealthScaling" + i, 1.0);
				temp.themeDungeonSize = builder.translation("config.dimdungeons.themeDungeonSize" + i).define("themeDungeonSize" + i, DEFAULT_THEME_DUNGEON_SIZE);
				builder.pop();

				allThemeConfigs.add(i - 1, temp);
			}
		}
	}

	public static class EnemyConfig
	{
		public final ModConfigSpec.ConfigValue<List<? extends String>> basicEnemySet1;
		public final ModConfigSpec.ConfigValue<List<? extends String>> basicEnemySet2;
		public final ModConfigSpec.ConfigValue<List<? extends String>> advancedEnemySet1;
		public final ModConfigSpec.ConfigValue<List<? extends String>> advancedEnemySet2;
		public final ConfigValue<Double> basicEnemyHealthScaling;
		public final ConfigValue<Double> advancedEnemyHealthScaling;

		public static class PotionEffectDefinitionConfig
		{
			public ConfigValue<String> effectId;
			public ConfigValue<Integer> effectLevel;
			public ConfigValue<Integer> effectChance;
		}

		public static class EnemyDefinitionConfig
		{
			public ConfigValue<String> baseEntity;
			public ConfigValue<Double> healthScaling;
			public ConfigValue<Double> speedScaling;
			public ConfigValue<Double> meleeScaling;
			public ConfigValue<Double> scaleScaling;
			public ConfigValue<String> mainWeapon;
			public ConfigValue<String> customName;
			public PotionEffectDefinitionConfig potionEffect1;
			public PotionEffectDefinitionConfig potionEffect2;
			public PotionEffectDefinitionConfig potionEffect3;
		}

		List<EnemyDefinitionConfig> allEnemyDefinitionConfigs;

		EnemyConfig(ModConfigSpec.Builder builder)
		{
			builder.comment("Enemy types and health scaling for Basic and Advanced dungeons.").push("enemySets");
			basicEnemySet1 = builder.comment("Pool of enemies used for SummonEnemy1 data blocks in basic dungeons.").translation("config.dimdungeons.basicEnemySet1").define("basicEnemySet1", defaultBasicEnemySet1());
			basicEnemySet2 = builder.comment("Pool of enemies used for SummonEnemy2/SummonKeyholder data blocks in basic dungeons.").translation("config.dimdungeons.basicEnemySet2").define("basicEnemySet2", defaultBasicEnemySet2());
			advancedEnemySet1 = builder.comment("Pool of enemies used for SummonEnemy1 data blocks in advanced dungeons.").translation("config.dimdungeons.advancedEnemySet1").define("advancedEnemySet1", defaultAdvancedEnemySet1());
			advancedEnemySet2 = builder.comment("Pool of enemies used for SummonEnemy2/SummonKeyholder data blocks in advanced dungeons.").translation("config.dimdungeons.advancedEnemySet2").define("advancedEnemySet2", defaultAdvancedEnemySet2());
			basicEnemyHealthScaling = builder.comment("Health multiplier applied to all enemies spawned in basic dungeons.").translation("config.dimdungeons.basicEnemyHealthScaling").define("basicEnemyHealthScaling", 1.0);
			advancedEnemyHealthScaling = builder.comment("Health multiplier applied to all enemies spawned in advanced dungeons.").translation("config.dimdungeons.advancedEnemyHealthScaling").define("advancedEnemyHealthScaling", 2.0);
			builder.pop();

			allEnemyDefinitionConfigs = new ArrayList<EnemyDefinitionConfig>();
			List<EnemyDefinition> presetDefaults = buildDefaultEnemyDefinitions();
			for (int i = 1; i <= MAX_ENEMY_DEFINITIONS; i++)
			{
				EnemyDefinition slotDefault = (i <= presetDefaults.size()) ? presetDefaults.get(i - 1) : new EnemyDefinition();
				String key = String.format("enemy%02d", i);
				EnemyDefinitionConfig def = new EnemyDefinitionConfig();
				builder.comment("Enemy definition slot " + i).push(key);
				def.baseEntity = builder.comment("The entity to spawn. (for example minecraft:zombie)").define("baseEntity", slotDefault.baseEntity);
				def.healthScaling = builder.comment("Multiplier applied to this enemy's max health.").define("healthScaling", slotDefault.healthScaling);
				def.speedScaling = builder.comment("Multiplier applied to this enemy's movement speed.").define("speedScaling", slotDefault.speedScaling);
				def.meleeScaling = builder.comment("Multiplier applied to this enemy's attack damage.").define("meleeScaling", slotDefault.meleeScaling);
				def.scaleScaling = builder.comment("Multiplier applied to this enemy's size scale.").define("scaleScaling", slotDefault.scaleScaling);
				def.mainWeapon = builder.comment("Serialized NBT string for the item placed in this enemy's main hand. Leave empty for no override.").define("mainWeapon", slotDefault.mainWeapon);
				def.customName = builder.comment("Custom display name for this enemy. Leave empty for no custom name-tagging. Can be a translation string.").define("customName", slotDefault.customName);

				PotionEffectDefinitionConfig[] potionConfigs = new PotionEffectDefinitionConfig[3];
				for (int p = 0; p < 3; p++)
				{
					PotionEffectDefinition effectDefault = slotDefault.potionEffects.get(p);
					PotionEffectDefinitionConfig effectCfg = new PotionEffectDefinitionConfig();
					builder.push(String.format("potionEffect%02d", p + 1));
					effectCfg.effectId = builder.comment("Potion effect ID (like minecraft:strength). Leave empty to disable.").define("effectId", effectDefault.effectId);
					effectCfg.effectLevel = builder.comment("Effect level.").define("effectLevel", effectDefault.effectLevel);
					effectCfg.effectChance = builder.comment("Percent chance (0-100) this effect is applied on spawn.").define("effectChance", effectDefault.effectChance);
					builder.pop();
					potionConfigs[p] = effectCfg;
				}
				def.potionEffect1 = potionConfigs[0];
				def.potionEffect2 = potionConfigs[1];
				def.potionEffect3 = potionConfigs[2];

				builder.pop();
				allEnemyDefinitionConfigs.add(def);
			}
		}
	}

	public static void refreshClient()
	{
		showParticles = CLIENT.showParticles.get();
		playPortalSounds = CLIENT.playPortalSounds.get();
	}

	public static void refreshServer()
	{
		// refresh the server config
		configVersion = SERVER.configVersion.get();
		globalBlockProtection = SERVER.globalBlockProtection.get();
		hardcoreMode = SERVER.hardcoreMode.get();
		hardcoreMultiplayerRadius = SERVER.hardcoreMultiplayerRadius.get();
		disablePersonalDimSecurity = SERVER.disablePersonalDimSecurity.get();
		disableAllDungeons = SERVER.disableAllDungeons.get();
		disablePersonalBuildDimension = SERVER.disablePersonalBuildDimension.get();
		enableDebugCheats = SERVER.enableDebugCheats.get();
		portalCooldownTicks = SERVER.portalCooldownTicks.get();
		keyEnscriberDowngradeChanceFull = SERVER.keyEnscriberDowngradeChanceFull.get();
		keyEnscriberDowngradeChanceUsed = SERVER.keyEnscriberDowngradeChanceUsed.get();
		keyEnscriberDowngradeChanceDamaged = SERVER.keyEnscriberDowngradeChanceDamaged.get();
		logLevel = SERVER.logLevel.get();
		worldborderToRespect = SERVER.worldborderToRespect.get();
		chanceForThemeKeys = SERVER.chanceForThemeKeys.get();
		blockBreakWhitelist = SERVER.breakingWhitelist.get().stream().map(DungeonConfig::parseBlock).collect(Collectors.toSet());
		blockInteractBlacklist = SERVER.interactionBlacklist.get().stream().map(DungeonConfig::parseBlock).collect(Collectors.toSet());
		blockDropBlacklist = SERVER.blockDropBlacklist.get().stream().map(DungeonConfig::parseBlock).collect(Collectors.toSet());
		dungeonBuildSpeed = SERVER.dungeonBuildSpeed.get();

		// this is also where the common config is refreshed
		basicEntrances = COMMON.basicEntrances.get();
		basicFourways = COMMON.basicFourways.get();
		basicThreeways = COMMON.basicThreeways.get();
		basicHallways = COMMON.basicHallways.get();
		basicCorners = COMMON.basicCorners.get();
		basicEnds = COMMON.basicEnds.get();

		advancedEntrances = COMMON.advancedEntrances.get();
		advancedFourways = COMMON.advancedFourways.get();
		advancedThreeways = COMMON.advancedThreeways.get();
		advancedHallways = COMMON.advancedHallways.get();
		advancedCorners = COMMON.advancedCorners.get();
		advancedEnds = COMMON.advancedEnds.get();
		advancedLarge = COMMON.advancedLarge.get();

		basicEnemySet1 = ENEMIES.basicEnemySet1.get();
		basicEnemySet2 = ENEMIES.basicEnemySet2.get();
		advancedEnemySet1 = ENEMIES.advancedEnemySet1.get();
		advancedEnemySet2 = ENEMIES.advancedEnemySet2.get();
		basicEnemyHealthScaling = ENEMIES.basicEnemyHealthScaling.get();
		advancedEnemyHealthScaling = ENEMIES.advancedEnemyHealthScaling.get();
		numberOfThemes = COMMON.numberOfThemes.get();

		// refresh all enemy definitions
		enemyDefinitions = new ArrayList<EnemyDefinition>();
		for (int i = 0; i < MAX_ENEMY_DEFINITIONS; i++)
		{
			EnemyDefinition def = new EnemyDefinition();
			EnemyConfig.EnemyDefinitionConfig cfg = ENEMIES.allEnemyDefinitionConfigs.get(i);
			def.baseEntity = cfg.baseEntity.get();
			def.healthScaling = cfg.healthScaling.get();
			def.speedScaling = cfg.speedScaling.get();
			def.meleeScaling = cfg.meleeScaling.get();
			def.scaleScaling = cfg.scaleScaling.get();
			def.mainWeapon = cfg.mainWeapon.get();
			def.customName = cfg.customName.get();
			def.potionEffects = new ArrayList<>();
			def.potionEffects.add(readPotionEffect(cfg.potionEffect1));
			def.potionEffects.add(readPotionEffect(cfg.potionEffect2));
			def.potionEffects.add(readPotionEffect(cfg.potionEffect3));
			enemyDefinitions.add(def);
		}

		// refresh all theme configs
		themeSettings = new ArrayList<ThemeStructure>();
		for (int i = 0; i < DungeonConfig.numberOfThemes; i++)
		{
			ThemeStructure tempStructure = new ThemeStructure();
			tempStructure.themeEntrances = COMMON.allThemeConfigs.get(i).themeEntrances.get();
			tempStructure.themeFourways = COMMON.allThemeConfigs.get(i).themeFourways.get();
			tempStructure.themeThreeways = COMMON.allThemeConfigs.get(i).themeThreeways.get();
			tempStructure.themeHallways = COMMON.allThemeConfigs.get(i).themeHallways.get();
			tempStructure.themeCorners = COMMON.allThemeConfigs.get(i).themeCorners.get();
			tempStructure.themeEnds = COMMON.allThemeConfigs.get(i).themeEnds.get();
			tempStructure.themeEnemySet1 = COMMON.allThemeConfigs.get(i).themeEnemySet1.get();
			tempStructure.themeEnemySet2 = COMMON.allThemeConfigs.get(i).themeEnemySet2.get();
			tempStructure.themeEnemyHealthScaling = COMMON.allThemeConfigs.get(i).themeEnemyHealthScaling.get();
			tempStructure.themeDungeonSize = COMMON.allThemeConfigs.get(i).themeDungeonSize.get();
			themeSettings.add(i, tempStructure);
		}
	}

	private static PotionEffectDefinition readPotionEffect(EnemyConfig.PotionEffectDefinitionConfig cfg)
	{
		PotionEffectDefinition p = new PotionEffectDefinition();
		p.effectId = cfg.effectId.get();
		p.effectLevel = cfg.effectLevel.get();
		p.effectChance = cfg.effectChance.get();
		return p;
	}

	// a helper function for translating Identifier strings (such as minecraft:chest) into blocks
	private static Block parseBlock(String location)
	{
		Identifier rl = Identifier.parse(location);

		if ( BuiltInRegistries.BLOCK.get(rl).isEmpty() )
		{
			DimDungeons.logMessageWarn("dimdungeons: blacklist/whitelist could not find block " + location);
			return Blocks.VOID_AIR; // a block that will do nothing in either the whitelist or blacklist
		}
		else
		{
			return BuiltInRegistries.BLOCK.get(rl).get().value();
		}
	}

	public static int getDungeonBuildSpeed()
	{
		return dungeonBuildSpeed;
	}

	public static boolean isModInstalled(String namespace)
	{
		return ModList.get().isLoaded(namespace);
	}
}