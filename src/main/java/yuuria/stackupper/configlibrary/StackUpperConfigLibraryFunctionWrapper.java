package yuuria.stackupper.configlibrary;

import yuuria.stackupper.configlibrary.core.interfaces.StackRule;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;

public class StackUpperConfigLibraryFunctionWrapper {
//    private static Function<String, Optional<Integer>> getDefaultStack = null;
//    public static void setGetDefaultStack(Function<String, Optional<Integer>> func) { StackUpperConfigLibraryFunctionWrapper.getDefaultStack = func; }
//    public static Optional<Integer> callGetDefaultStack(String item_resource) { return StackUpperConfigLibraryFunctionWrapper.getDefaultStack.apply(item_resource); }
//
//    private static Function<?, Map<String, String[]>> getItemData = null;
//    public static void  setGetItemData(Function<?, Map<String, String[]>> func) { StackUpperConfigLibraryFunctionWrapper.getItemData = func; }
//    public static Map<String, String[]> callGetItemData() { return StackUpperConfigLibraryFunctionWrapper.getItemData.apply(null); }

    private static Consumer<List<StackRule>> processRules = null;
    public static void setProcessRules(Consumer<List<StackRule>> func) { processRules = func; }
    public static void callProcessRules(List<StackRule> rules) { processRules.accept(rules); }
}
