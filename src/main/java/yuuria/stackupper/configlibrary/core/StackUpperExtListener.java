package yuuria.stackupper.configlibrary.core;

import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.TerminalNode;
import yuuria.stackupper.configlibrary.StackUpperConfigLibrary;
import yuuria.stackupper.configlibrary.StackUpperConfigLibraryFunctionWrapper;
import yuuria.stackupper.configlibrary.core.interfaces.StackRule;
import yuuria.stackupper.language.*;
import yuuria.stackupper.configlibrary.core.enums.*;

import java.util.ArrayList;
import java.util.List;

public class StackUpperExtListener extends StackUpperBaseListener {
    private final List<StackRule> rules = new ArrayList<>();
    @Override
    public void exitStart(StackUpperParser.StartContext ctx) {
        if (ctx.getStop().getType() == Token.EOF) {
            if (rules.isEmpty()) {
                StackUpperConfigLibrary.LOGGER.info("No rules parsed");
                return;
            }

            StackUpperConfigLibraryFunctionWrapper.callProcessRules(rules);
            rules.clear();
        }
    }

    @Override
    public void exitIdStatement(StackUpperParser.IdStatementContext ctx) {
        StackUpperParser.ProgramStatementsContext parent = (StackUpperParser.ProgramStatementsContext) ctx.getParent();
        TerminalNode _id = ctx.getToken(StackUpperParser.STRING, 0);
        String id = _id.getText().replaceAll("['\"]", "");
        AssignOperator assign_op = AssignOperator.from(parent.assignOp().getText());
        Number assign_op_input = Long.parseLong(parent.NUMBER().getText());
        boolean is_regex = ctx.TILDE() != null;
        if (is_regex) {
            id = id.replaceAll("\\*", ".*");
        }

        rules.add(new StackRule.IdRule(id, assign_op, assign_op_input, is_regex));
    }

    @Override
    public void exitTagStatement(StackUpperParser.TagStatementContext ctx) {
        StackUpperParser.ProgramStatementsContext parent = (StackUpperParser.ProgramStatementsContext) ctx.getParent();
        String tag_input = ctx.STRING().getText().replaceAll("[\"'#]", "");
        AssignOperator assign_op = AssignOperator.from(parent.assignOp().getText());
        Number assign_op_input = Long.parseLong(parent.NUMBER().getText());
        boolean is_regex = ctx.TILDE() != null;

        if (is_regex) {
            tag_input = tag_input.replaceAll("\\*", ".*");
        }

        rules.add(new StackRule.TagRule(tag_input, assign_op, assign_op_input, is_regex));
    }

    @Override
    public void exitSizeStatement(StackUpperParser.SizeStatementContext ctx) {
        StackUpperParser.ProgramStatementsContext parent = (StackUpperParser.ProgramStatementsContext) ctx.getParent();
        CompareOperator compare_op = CompareOperator.from(ctx.compareOp().getText());
        Number compare_op_input = Long.parseLong(ctx.NUMBER().getText());
        AssignOperator assign_op = AssignOperator.from(parent.assignOp().getText());
        Number assign_op_input = Long.parseLong(parent.NUMBER().getText());

        rules.add(new StackRule.SizeRule(compare_op, assign_op, assign_op_input, compare_op_input));
    }
}
