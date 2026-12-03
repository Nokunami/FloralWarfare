package nokunami.floral_warfare.common.command;

import com.google.common.collect.ImmutableList;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.arguments.ResourceLocationArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.common.registries.FWRegistries;
import nokunami.floral_warfare.common.statusBuff.BuffStatus;
import nokunami.floral_warfare.common.statusBuff.BuffStatusInstance;

import javax.annotation.Nullable;
import java.util.Collection;

import static nokunami.floral_warfare.common.capability.statusEffects.BuffStatusData.statusData;

public class BuffStatusCommand {
    private static final SimpleCommandExceptionType ERROR_GIVE_FAILED = new SimpleCommandExceptionType(Component.translatable("commands.effect.give.failed"));
    private static final SimpleCommandExceptionType ERROR_CLEAR_EVERYTHING_FAILED = new SimpleCommandExceptionType(Component.translatable("commands.effect.clear.everything.failed"));
    private static final SimpleCommandExceptionType ERROR_CLEAR_SPECIFIC_FAILED = new SimpleCommandExceptionType(Component.translatable("commands.effect.clear.specific.failed"));

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext context) {
        dispatcher.register(Commands.literal("buff_status").requires((p_136958_) -> {
            return p_136958_.hasPermission(2);
        }).then(Commands.literal("clear").executes((p_136984_) -> {
            return clearEffects(p_136984_.getSource(), ImmutableList.of(p_136984_.getSource().getEntityOrException()));
        }).then(Commands.argument("targets", EntityArgument.entities()).executes((p_136982_) -> {
            return clearEffects(p_136982_.getSource(), EntityArgument.getEntities(p_136982_, "targets"));
        })
//                        .then(Commands.argument("effect", ResourceArgument.resource(context, FWRegistries.STATUS_EFFECTS.getRegistryKey())).executes((p_248126_) -> {
//            return clearEffect(p_248126_.getSource(), EntityArgument.getEntities(p_248126_, "targets"), getStatusEffect(p_248126_, "effect"));
//        }))
                .then(Commands.argument("effect", ResourceLocationArgument.id())
                        .suggests((ctx, builder) -> SharedSuggestionProvider.suggestResource(FWRegistries.statusEffects().getKeys(), builder))
                        .executes((ctx) -> {
                            return clearEffect(ctx.getSource(), EntityArgument.getEntities(ctx, "targets"),
                                    getStatusEffect(ctx, "effect"));
                        })
                )
        )).then(Commands.literal("apply").then(Commands.argument("targets", EntityArgument.entities())
//                .then(Commands.argument("effect", ResourceArgument.resource(context, FWRegistries.Keys.STATUS_EFFECT)).executes((p_248127_) -> {
//            return giveEffect(p_248127_.getSource(), EntityArgument.getEntities(p_248127_, "targets"), getStatusEffect(p_248127_, "effect"), null, 0, true);
//        }).then(Commands.argument("seconds", IntegerArgumentType.integer(1, 1000000)).executes((p_248124_) -> {
//            return giveEffect(p_248124_.getSource(), EntityArgument.getEntities(p_248124_, "targets"), getStatusEffect(p_248124_, "effect"), IntegerArgumentType.getInteger(p_248124_, "seconds"), 0, true);
//        }).then(Commands.argument("amplifier", IntegerArgumentType.integer(0, 255)).executes((p_248123_) -> {
//            return giveEffect(p_248123_.getSource(), EntityArgument.getEntities(p_248123_, "targets"), getStatusEffect(p_248123_, "effect"), IntegerArgumentType.getInteger(p_248123_, "seconds"), IntegerArgumentType.getInteger(p_248123_, "amplifier"), true);
//        }).then(Commands.argument("hideParticles", BoolArgumentType.bool()).executes((p_248125_) -> {
//            return giveEffect(p_248125_.getSource(), EntityArgument.getEntities(p_248125_, "targets"), getStatusEffect(p_248125_, "effect"), IntegerArgumentType.getInteger(p_248125_, "seconds"), IntegerArgumentType.getInteger(p_248125_, "amplifier"), !BoolArgumentType.getBool(p_248125_, "hideParticles"));
//        })))).then(Commands.literal("infinite").executes((p_267907_) -> {
//            return giveEffect(p_267907_.getSource(), EntityArgument.getEntities(p_267907_, "targets"), getStatusEffect(p_267907_, "effect"), -1, 0, true);
//        }).then(Commands.argument("amplifier", IntegerArgumentType.integer(0, 255)).executes((p_267908_) -> {
//            return giveEffect(p_267908_.getSource(), EntityArgument.getEntities(p_267908_, "targets"), getStatusEffect(p_267908_, "effect"), -1, IntegerArgumentType.getInteger(p_267908_, "amplifier"), true);
//        }).then(Commands.argument("hideParticles", BoolArgumentType.bool()).executes((p_267909_) -> {
//            return giveEffect(p_267909_.getSource(), EntityArgument.getEntities(p_267909_, "targets"), getStatusEffect(p_267909_, "effect"), -1, IntegerArgumentType.getInteger(p_267909_, "amplifier"), !BoolArgumentType.getBool(p_267909_, "hideParticles"));
//        })))))
                .then(Commands.argument("effect", ResourceLocationArgument.id())
                        .suggests((ctx, builder) -> SharedSuggestionProvider.suggestResource(FWRegistries.statusEffects().getKeys(), builder))
                        .executes(p_248127_ -> {
            return giveEffect(p_248127_.getSource(), EntityArgument.getEntities(p_248127_, "targets"), getStatusEffect(p_248127_, "effect"), null, 0, true);
        }).then(Commands.argument("seconds", IntegerArgumentType.integer(1, 1000000)).executes((p_248124_) -> {
            return giveEffect(p_248124_.getSource(), EntityArgument.getEntities(p_248124_, "targets"), getStatusEffect(p_248124_, "effect"), IntegerArgumentType.getInteger(p_248124_, "seconds"), 0, true);
        }).then(Commands.argument("amplifier", IntegerArgumentType.integer(0/*, 255*/)).executes((p_248123_) -> {
            return giveEffect(p_248123_.getSource(), EntityArgument.getEntities(p_248123_, "targets"), getStatusEffect(p_248123_, "effect"), IntegerArgumentType.getInteger(p_248123_, "seconds"), IntegerArgumentType.getInteger(p_248123_, "amplifier"), true);
        }).then(Commands.argument("hideParticles", BoolArgumentType.bool()).executes((p_248125_) -> {
            return giveEffect(p_248125_.getSource(), EntityArgument.getEntities(p_248125_, "targets"), getStatusEffect(p_248125_, "effect"), IntegerArgumentType.getInteger(p_248125_, "seconds"), IntegerArgumentType.getInteger(p_248125_, "amplifier"), !BoolArgumentType.getBool(p_248125_, "hideParticles"));
        })))).then(Commands.literal("infinite").executes((p_267907_) -> {
            return giveEffect(p_267907_.getSource(), EntityArgument.getEntities(p_267907_, "targets"), getStatusEffect(p_267907_, "effect"), -1, 0, true);
        }).then(Commands.argument("amplifier", IntegerArgumentType.integer(0/*, 255*/)).executes((p_267908_) -> {
            return giveEffect(p_267908_.getSource(), EntityArgument.getEntities(p_267908_, "targets"), getStatusEffect(p_267908_, "effect"), -1, IntegerArgumentType.getInteger(p_267908_, "amplifier"), true);
        }).then(Commands.argument("hideParticles", BoolArgumentType.bool()).executes((p_267909_) -> {
            return giveEffect(p_267909_.getSource(), EntityArgument.getEntities(p_267909_, "targets"), getStatusEffect(p_267909_, "effect"), -1, IntegerArgumentType.getInteger(p_267909_, "amplifier"), !BoolArgumentType.getBool(p_267909_, "hideParticles"));
        })))))
        )));
    }

//    public static Holder.Reference<BuffStatus> getStatusEffect(CommandContext<CommandSourceStack> pContext, String pArgument) throws CommandSyntaxException {
//        return getResource(pContext, pArgument, FWRegistries.Keys.STATUS_EFFECT);
//    }
    public static BuffStatus getStatusEffect(CommandContext<CommandSourceStack> pContext, String pArgument) throws CommandSyntaxException {
        ResourceLocation id = ResourceLocationArgument.getId(pContext, pArgument);
//        BuffStatus effect = FWRegistries.STATUS_EFFECTS.getValue(id);
        BuffStatus effect = FWRegistries.statusEffects().getValue(id);
        if (effect == null) {
            throw ERROR_GIVE_FAILED.create(); // or a dedicated "unknown effect" exception
        }
        return effect;
//        ResourceLocation id = ResourceLocationArgument.getId(pContext, pArgument);
//        var i = RegistryManager.ACTIVE.getRegistry(FWRegistries.Keys.STATUS_EFFECT).getEntries();
//        var e = i.stream().filter(p -> p.getValue().getDescriptionId().equals(id.toString())).findAny();
//        if (e.isEmpty()) throw ERROR_GIVE_FAILED.create();
//        return e.get().getValue();
    }

//    private static int giveEffect(CommandSourceStack pSource, Collection<? extends EntityInteractIds> pTargets, Holder<BuffStatus> buff, @Nullable Integer pSeconds, int pAmplifier, boolean pShowParticles) throws CommandSyntaxException {
//        BuffStatus mobeffect = buff.value();
//        int i = 0;
//        int j;
//        if (pSeconds != null) {
//            if (mobeffect.isInstantenous()) {
//                j = pSeconds;
//            } else if (pSeconds == -1) {
//                j = -1;
//            } else {
//                j = pSeconds * 20;
//            }
//        } else if (mobeffect.isInstantenous()) {
//            j = 1;
//        } else {
//            j = 600;
//        }
//
//        for(EntityInteractIds entity : pTargets) {
//            if (entity instanceof LivingEntity living) {
//                BuffStatusInstance instance = new BuffStatusInstance(mobeffect, j, pAmplifier, false, pShowParticles);
//                if (statusData(living).addEffect(instance, pSource.getEntity())) {
//                    ++i;
//                }
//            }
//        }
//
//        if (i == 0) {
//            throw ERROR_GIVE_FAILED.create();
//        } else {
//            if (pTargets.size() == 1) {
//                pSource.sendSuccess(() -> {
//                    return Component.translatable("commands.effect.give.success.single", mobeffect.getDisplayName(), pTargets.iterator().next().getDisplayName(), j / 20);
//                }, true);
//            } else {
//                pSource.sendSuccess(() -> {
//                    return Component.translatable("commands.effect.give.success.multiple", mobeffect.getDisplayName(), pTargets.size(), j / 20);
//                }, true);
//            }
//
//            return i;
//        }
//    }
    private static int giveEffect(CommandSourceStack pSource, Collection<? extends Entity> pTargets, BuffStatus buff, @Nullable Integer pSeconds, int pAmplifier, boolean pShowParticles) throws CommandSyntaxException {
        int i = 0;
        int duration;
        if (pSeconds != null) {
            if (buff.isInstantenous()) {
                duration = pSeconds;
            } else if (pSeconds == -1) {
                duration = -1;
            } else {
                duration = pSeconds * 20;
            }
        } else if (buff.isInstantenous()) {
            duration = 1;
        } else {
            duration = 600;
        }

        for(Entity entity : pTargets) {
            if (entity instanceof LivingEntity living) {
                BuffStatusInstance instance = new BuffStatusInstance(buff, duration, pAmplifier, pShowParticles);
//                if (living.addEffect(instance, pSource.getEntity())) {
                if (statusData(living).addBuff(instance, pSource.getEntity())) {
                    ++i;
                }
            }
        }

        if (i == 0) {
            throw ERROR_GIVE_FAILED.create();
        } else {
            if (pTargets.size() == 1) {
                pSource.sendSuccess(() -> {
                    return Component.translatable("commands.effect.give.success.single", buff.getDisplayName(), pTargets.iterator().next().getDisplayName(), duration / 20);
                }, true);
            } else {
                pSource.sendSuccess(() -> {
                    return Component.translatable("commands.effect.give.success.multiple", buff.getDisplayName(), pTargets.size(), duration / 20);
                }, true);
            }

            return i;
        }
    }

    private static int clearEffects(CommandSourceStack pSource, Collection<? extends Entity> pTargets) throws CommandSyntaxException {
        int i = 0;

        for(Entity entity : pTargets) {
            if (entity instanceof LivingEntity living && statusData(living).removeAllEffects()) {
                ++i;
            }
        }

        if (i == 0) {
            throw ERROR_CLEAR_EVERYTHING_FAILED.create();
        } else {
            if (pTargets.size() == 1) {
                pSource.sendSuccess(() -> {
                    return Component.translatable("commands.effect.clear.everything.success.single", pTargets.iterator().next().getDisplayName());
                }, true);
            } else {
                pSource.sendSuccess(() -> {
                    return Component.translatable("commands.effect.clear.everything.success.multiple", pTargets.size());
                }, true);
            }

            return i;
        }
    }

//    private static int clearEffect(CommandSourceStack pSource, Collection<? extends EntityInteractIds> pTargets, Holder<BuffStatus> pEffect) throws CommandSyntaxException {
//        BuffStatus mobeffect = pEffect.value();
//        int i = 0;
//
//        for(EntityInteractIds entity : pTargets) {
//            if (entity instanceof LivingEntity living && statusData(living).removeEffect(mobeffect)) {
//                ++i;
//            }
//        }
//
//        if (i == 0) {
//            throw ERROR_CLEAR_SPECIFIC_FAILED.create();
//        } else {
//            if (pTargets.size() == 1) {
//                pSource.sendSuccess(() -> {
//                    return Component.translatable("commands.effect.clear.specific.success.single", mobeffect.getDisplayName(), pTargets.iterator().next().getDisplayName());
//                }, true);
//            } else {
//                pSource.sendSuccess(() -> {
//                    return Component.translatable("commands.effect.clear.specific.success.multiple", mobeffect.getDisplayName(), pTargets.size());
//                }, true);
//            }
//
//            return i;
//        }
//    }
    private static int clearEffect(CommandSourceStack pSource, Collection<? extends Entity> pTargets, BuffStatus pEffect) throws CommandSyntaxException {
        int i = 0;

        for(Entity entity : pTargets) {
//            if (entity instanceof LivingEntity living && living.removeEffect(mobeffect)) {
            if (entity instanceof LivingEntity living && statusData(living).removeBuff(pEffect)) {
                ++i;
            }
        }

        if (i == 0) {
            throw ERROR_CLEAR_SPECIFIC_FAILED.create();
        } else {
            if (pTargets.size() == 1) {
                pSource.sendSuccess(() -> {
                    return Component.translatable("commands.effect.clear.specific.success.single", pEffect.getDisplayName(), pTargets.iterator().next().getDisplayName());
                }, true);
            } else {
                pSource.sendSuccess(() -> {
                    return Component.translatable("commands.effect.clear.specific.success.multiple", pEffect.getDisplayName(), pTargets.size());
                }, true);
            }

            return i;
        }
    }
}
