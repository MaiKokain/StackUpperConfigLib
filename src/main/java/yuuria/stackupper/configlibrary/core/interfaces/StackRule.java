package yuuria.stackupper.configlibrary.core.interfaces;

import yuuria.stackupper.configlibrary.core.enums.AssignOperator;
import yuuria.stackupper.configlibrary.core.enums.CompareOperator;

public sealed interface StackRule {
    record IdRule(String resource_id, AssignOperator assign_op, Number assign_op_input, Boolean is_regex) implements StackRule {}
    record SizeRule(CompareOperator compare_op, AssignOperator assign_op, Number assign_op_input, Number compare_op_input) implements StackRule {}
    record TagRule(String tag, AssignOperator assign_op, Number assign_op_input, Boolean is_regex) implements StackRule {}
}
