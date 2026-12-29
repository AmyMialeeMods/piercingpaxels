package xyz.amymialee.piercingpaxels.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;

public record PaxelComponent(ItemStack ability, ItemStack passive, ItemStack utility, ItemStack durability) {
	public static final Codec<PaxelComponent> CODEC = RecordCodecBuilder.create(i -> i.group(
			ItemStack.OPTIONAL_CODEC.fieldOf("ability").forGetter(PaxelComponent::ability),
			ItemStack.OPTIONAL_CODEC.fieldOf("passive").forGetter(PaxelComponent::passive),
			ItemStack.OPTIONAL_CODEC.fieldOf("utility").forGetter(PaxelComponent::utility),
			ItemStack.OPTIONAL_CODEC.fieldOf("durability").forGetter(PaxelComponent::durability)
	).apply(i, PaxelComponent::new));

	public static final PacketCodec<RegistryByteBuf, PaxelComponent> PACKET_CODEC = PacketCodec.tuple(
			ItemStack.OPTIONAL_PACKET_CODEC,
			PaxelComponent::ability,
			ItemStack.OPTIONAL_PACKET_CODEC,
			PaxelComponent::passive,
			ItemStack.OPTIONAL_PACKET_CODEC,
			PaxelComponent::utility,
			ItemStack.OPTIONAL_PACKET_CODEC,
			PaxelComponent::durability,
			PaxelComponent::new
	);
}
