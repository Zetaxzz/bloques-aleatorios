package bloquesaleatorios;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod(modid = "bloquesaleatorios", name = "Bloques Aleatorios", version = "1.0")
public class BloquesAleatorios {

    private final Random random = new Random();
    private final List<Item> bloques = new ArrayList<Item>();

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        // Guarda todos los bloques que existen como objeto
        for (Object objeto : Block.blockRegistry) {
            Item item = Item.getItemFromBlock((Block) objeto);
            if (item != null) {
                bloques.add(item);
            }
        }
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void alRomper(BlockEvent.HarvestDropsEvent event) {
        // Solo cuando rompe un jugador (no explosiones ni agua)
        if (event.world.isRemote || event.harvester == null) {
            return;
        }
        Item elegido = bloques.get(random.nextInt(bloques.size()));
        event.drops.clear();
        event.drops.add(new ItemStack(elegido));
        event.dropChance = 1.0F;
    }
}
