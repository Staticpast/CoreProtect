package net.coreprotect.bukkit;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.type.IceCrystal;
import org.bukkit.block.data.type.Speleothem;

import net.coreprotect.model.BlockGroup;

/**
 * Bukkit adapter implementation for Minecraft 26.4.
 */
public class Bukkit_v26_4 extends Bukkit_v26_3 {

    public Bukkit_v26_4() {
        initializeBlockGroups();
    }

    private void initializeBlockGroups() {
        // Grows on any face of a block, like an amethyst cluster.
        BlockGroup.TRACK_ANY.add(Material.ICE_CRYSTAL);
        BlockGroup.UPDATE_STATE.add(Material.ICE_CRYSTAL);
        BlockGroup.NON_ATTACHABLE.add(Material.ICE_CRYSTAL);

        // Hangs from or stands on a block, like pointed dripstone.
        BlockGroup.TRACK_TOP_BOTTOM.add(Material.ICICLE);
        BlockGroup.VERTICAL_TOP_BOTTOM.add(Material.ICICLE);
        BlockGroup.NON_ATTACHABLE.add(Material.ICICLE);
    }

    @Override
    public boolean isAttached(Block block, Block scanBlock, BlockData blockData, int scanMin) {
        BlockFace facing = null;
        if (blockData instanceof Speleothem) {
            facing = ((Speleothem) blockData).getVerticalDirection();
        }
        else if (blockData instanceof IceCrystal) {
            facing = ((IceCrystal) blockData).getFacing();
        }

        if (facing != null) {
            return scanBlock.getRelative(facing.getOppositeFace()).getLocation().equals(block.getLocation());
        }

        return super.isAttached(block, scanBlock, blockData, scanMin);
    }

}
