package dev.happyspeed;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;

/**
 * Happy Speed.
 *
 * O encantamento, as trocas com aldeão (librarian) e as tabelas de loot dos livros
 * são todos data-driven (JSON). Aqui só "plugamos" as tabelas de loot do mod
 * dentro do escambo do piglin e dos baús do bastião, sem substituir as tabelas vanilla.
 */
public class HappySpeedMod implements ModInitializer {
	public static final String MOD_ID = "happyspeed";

	private static ResourceKey<LootTable> table(String path) {
		return ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(MOD_ID, path));
	}

	// Piglin: 5% de chance (definido no JSON) de entregar o livro além do item normal
	private static final ResourceKey<LootTable> BOOK_BARTER = table("book_barter");
	// Bastião
	private static final ResourceKey<LootTable> BOOK_BASTION_TREASURE = table("book_bastion_treasure");
	private static final ResourceKey<LootTable> BOOK_BASTION_COMMON = table("book_bastion_common");

	@Override
	public void onInitialize() {
		LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
			if (key.equals(BuiltInLootTables.PIGLIN_BARTERING)) {
				tableBuilder.withPool(LootPool.lootPool().add(NestedLootTable.lootTableReference(BOOK_BARTER)));
			} else if (key.equals(BuiltInLootTables.BASTION_TREASURE)) {
				tableBuilder.withPool(LootPool.lootPool().add(NestedLootTable.lootTableReference(BOOK_BASTION_TREASURE)));
			} else if (key.equals(BuiltInLootTables.BASTION_OTHER)
				|| key.equals(BuiltInLootTables.BASTION_BRIDGE)
				|| key.equals(BuiltInLootTables.BASTION_HOGLIN_STABLE)) {
				tableBuilder.withPool(LootPool.lootPool().add(NestedLootTable.lootTableReference(BOOK_BASTION_COMMON)));
			}
		});
	}
}
