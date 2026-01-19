package com.skritch.villagermarket;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Minimal "Market" block:
 * - Right-click opens a screen
 * - Screen lists nearby villagers' trade offers (read-only MVP)
 */
public class MarketBlock extends Block {
    public MarketBlock(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (world.isClient) {
            return ActionResult.SUCCESS;
        }

        List<String> lines = collectTradeLines(world, pos);
        NamedScreenHandlerFactory factory = new MarketScreenFactory(lines);
        player.openHandledScreen(factory);
        return ActionResult.CONSUME;
    }

    private static List<String> collectTradeLines(World world, BlockPos pos) {
        // "Good enough" radius. The original mod tries to use village boundaries; MVP just scans nearby.
        double r = 32.0;
        Box box = new Box(pos).expand(r);

        List<VillagerEntity> villagers = world.getEntitiesByClass(VillagerEntity.class, box, Entity::isAlive);
        villagers.sort(Comparator.comparingInt(v -> v.getBlockPos().getSquaredDistance(pos)));

        List<String> out = new ArrayList<>();
        if (villagers.isEmpty()) {
            out.add("No villagers found nearby.");
            return out;
        }

        int villagerIndex = 1;
        for (VillagerEntity v : villagers) {
            out.add("--- Villager #" + villagerIndex + " ---");

            // Offers can be empty if not fully initialized yet.
            var offers = v.getOffers();
            if (offers == null || offers.isEmpty()) {
                out.add("(no trades)");
                villagerIndex++;
                continue;
            }

            for (int i = 0; i < offers.size(); i++) {
                var offer = offers.get(i);
                ItemStack buyA = offer.getOriginalFirstBuyItem();
                ItemStack buyB = offer.getSecondBuyItem();
                ItemStack sell = offer.getSellItem();

                String left = formatStack(buyA);
                if (!buyB.isEmpty()) {
                    left = left + " + " + formatStack(buyB);
                }
                String right = formatStack(sell);

                out.add(left + " -> " + right);
            }

            villagerIndex++;
        }

        // Soft cap so packet doesn't get ridiculous.
        int maxLines = 300;
        if (out.size() > maxLines) {
            out = new ArrayList<>(out.subList(0, maxLines));
            out.add("... (truncated)");
        }

        return out;
    }

    private static String formatStack(ItemStack stack) {
        if (stack.isEmpty()) return "(empty)";
        Text name = stack.getName();
        int count = stack.getCount();
        return count + "x " + name.getString();
    }
}
