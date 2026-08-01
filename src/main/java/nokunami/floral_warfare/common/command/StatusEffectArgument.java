package nokunami.floral_warfare.common.command;

//public class StatusEffectArgument implements ArgumentType<BuffStatus> {
//    private static final Collection<String> EXAMPLES = Arrays.asList("magical", "wings");
//    public static final DynamicCommandExceptionType ERROR_UNKNOWN_WING = new DynamicCommandExceptionType(e -> Component.translatable("wings.wingsNotFound", e));
//
//    public StatusEffectArgument() { }
//
//    @Nonnull
//    public static StatusEffectArgument wings() {
//        return new StatusEffectArgument();
//    }
//
//    @Nonnull
//    public static BuffStatus getWings(@Nonnull CommandContext<CommandSourceStack> ctx, @Nonnull String value) throws CommandSyntaxException {
//        return Objects.requireNonNull(ctx.getArgument(value, BuffStatus.class));
//    }
//
//    @Override
//    @Nonnull
//    public BuffStatus parse(StringReader reader) throws CommandSyntaxException {
//        ResourceLocation key = ResourceLocation.read(Objects.requireNonNull(reader));
////        return Objects.requireNonNull(WingsMod.WINGS.getOptional(key).orElseThrow(() -> ERROR_UNKNOWN_WING.create(key)));
//        return Objects.requireNonNull(R.getOptional(key).orElseThrow(() -> ERROR_UNKNOWN_WING.create(key)));
//    }
//
//    @Override
//    @Nonnull
//    public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> ctx, SuggestionsBuilder builder) {
//        return Objects.requireNonNull(SharedSuggestionProvider.suggestResource(Objects.requireNonNull(WingsMod.WINGS.keySet()), Objects.requireNonNull(builder)));
//    }
//
//    @Override
//    @Nonnull
//    public Collection<String> getExamples() {
//        return Objects.requireNonNull(EXAMPLES);
//    }
//}
