package io.dockcfg.dockenv;

import io.dockcfg.DockCfgException;
import java.util.ArrayDeque;
import java.util.Deque;

public final class DockenvIncludeStack {
    private final Deque<String> stack = new ArrayDeque<>();

    public void push(String source) throws DockCfgException {
        if (stack.contains(source)) throw new DockCfgException("include cycle: " + source);
        stack.push(source);
    }

    public void pop() { if (!stack.isEmpty()) stack.pop(); }

    public int depth() { return stack.size(); }

    public boolean contains(String source) { return stack.contains(source); }
}
