package main.prac_6.number_12;

import java.util.Stack;

abstract class Command {
    protected StringBuilder preStr;
    protected StringBuilderBoost curStr;

    public Command(StringBuilderBoost str) {
        this.curStr = str;
    }

    public void save() {
        this.preStr = new StringBuilder(curStr.getContent().toString());
    }

    abstract void execute();
}

class AppendCommand extends Command {
    private String newText;

    public AppendCommand(StringBuilderBoost content, String newText) {
        super(content);
        this.newText = newText;
    }

    @Override
    void execute() {
        curStr.getContent().append(this.newText);
    }
}

class InsertCommand extends Command {
    private String newData;
    private int pos;

    public InsertCommand(StringBuilderBoost str, String newData, int pos) {
        super(str);
        this.newData = newData;
        this.pos = pos;
    }

    @Override
    void execute() {
        curStr.getContent().insert(pos, newData);
    }
}

class DeleteCommand extends Command {
    private int start;
    private int end;

    public DeleteCommand(StringBuilderBoost str, int start, int end) {
        super(str);
        this.start = start;
        this.end = end;
    }

    @Override
    void execute() {
        curStr.getContent().delete(start, end);
    }
}

class UndoCommand extends Command {
    public UndoCommand(StringBuilderBoost str) {
        super(str);
    }

    @Override
    void execute() {
        if (curStr.getStack().size() > 0) {
            curStr.getContent().setLength(0);
            curStr.getContent().append(curStr.getStack().pop().preStr);
        }
    }
}


class StringBuilderBoost {
    private StringBuilder content;
    private Stack<Command> commands;

    public StringBuilderBoost(StringBuilder content) {
        this.content = content;
        this.commands = new Stack<>();
    }

    public StringBuilderBoost() {
        this.content = new StringBuilder();
        this.commands = new Stack<>();
    }

    public void append(String text) { executeCommand(new AppendCommand(this, text)); }
    public void insert(int pos, String text) { executeCommand(new InsertCommand(this, text, pos));  }
    public void delete(int start, int end) { executeCommand(new DeleteCommand(this, start, end)); }
    public void undo() { executeCommand(new UndoCommand(this)); }

    public StringBuilder getContent() { return content; }
    public Stack<Command> getStack() { return this.commands; }

    private void executeCommand(Command com) {
        if (!(com instanceof UndoCommand)) {
            commands.push(com);
            com.save();
        }
        com.execute();
    }

}

public class Main {
    public static void main(String[] args) {
        StringBuilderBoost str = new StringBuilderBoost();
        str.append("Hello");
        str.append("World");
        str.append("!!!!");
        System.out.println(str.getContent().toString());
        str.undo();
        System.out.println(str.getContent().toString());
        str.delete(3,5);
        System.out.println(str.getContent().toString());
        str.undo();
        System.out.println(str.getContent().toString());
        str.undo();
        System.out.println(str.getContent().toString());
    }
}
