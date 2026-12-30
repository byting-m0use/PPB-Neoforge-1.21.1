package com.blueprint_studios.ppb.common.blocks.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

import java.util.List;

public class VariantTextureBlock extends Block implements WrenchInteractable {
    public static final IntegerProperty TEXTURE = IntegerProperty.create("texture", 0, 15);

    private List<String> textures;

    public VariantTextureBlock(Properties properties, List<String> textures) {
        super(properties);

        if(textures == null || textures.isEmpty()){
            throw new IllegalArgumentException("A VariantTextureBlock must have at least on texture.");
        }

        if(textures.size() > 16){
            throw new IllegalArgumentException("A VariantTextureBlock cannot have more than 16 textures.");
        }

        this.textures = List.copyOf(textures);

        registerDefaultState(this.getStateDefinition().any().setValue(TEXTURE, 0));
    }


    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(TEXTURE);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.add(Component.translatable("tooltip.ppb.variants", textures.size()));
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }

    @Override
    public void wrenchInteract(Level level, BlockPos pos, BlockState state) {
        int value = state.getValue(TEXTURE);
        int next = (value + 1) % textures.size();

        BlockState newState = state.setValue(TEXTURE, next);
        level.setBlock(pos, newState, 3);
    }

    public List<String> getTextures() {
        return List.copyOf(textures);
    }


}
