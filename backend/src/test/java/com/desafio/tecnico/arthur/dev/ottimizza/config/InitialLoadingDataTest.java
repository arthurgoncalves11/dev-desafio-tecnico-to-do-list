package com.desafio.tecnico.arthur.dev.ottimizza.config;

import com.desafio.tecnico.arthur.dev.ottimizza.repository.BoardRepository;
import com.desafio.tecnico.arthur.dev.ottimizza.repository.ColumnRepository;
import com.desafio.tecnico.arthur.dev.ottimizza.repository.TagRepository;
import com.desafio.tecnico.arthur.dev.ottimizza.repository.TaskRepository;
import org.junit.jupiter.api.Test;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class InitialLoadingDataTest {

    static class RecordingHandler implements InvocationHandler {
        final Map<String, Object> state;

        RecordingHandler(Map<String, Object> state) {
            this.state = state;
        }

        @Override
        public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
            String name = method.getName();
            // handle count()
            if ("count".equals(name) && (args == null || args.length == 0)) {
                Object v = state.get("countReturn");
                return v == null ? 0L : v;
            }

            if ("saveAll".equals(name)) {
                state.put("saveAllCalled", true);
                state.put("lastSaveAllArg", args != null && args.length > 0 ? args[0] : null);
                return args != null && args.length > 0 ? args[0] : null;
            }

            if ("save".equals(name)) {
                state.put("saveCalled", true);
                state.put("lastSaveArg", args != null && args.length > 0 ? args[0] : null);
                return args != null && args.length > 0 ? args[0] : null;
            }

            // default returns sensible values for common return types
            Class<?> ret = method.getReturnType();
            if (ret == boolean.class || ret == Boolean.class) return false;
            if (ret == long.class || ret == Long.class) return 0L;
            if (ret == int.class || ret == Integer.class) return 0;
            return null;
        }
    }

    @SuppressWarnings("unchecked")
    private <T> T proxyFor(Class<T> repoInterface, RecordingHandler handler) {
        return (T) Proxy.newProxyInstance(repoInterface.getClassLoader(), new Class[]{repoInterface}, handler);
    }

    @Test
    void init_doesNotInsert_whenBoardCountNotZero() throws Exception {
        // boardRepository.count() will return 1 -> no inserts should happen
        var boardState = new java.util.HashMap<String, Object>();
        boardState.put("countReturn", 1L);
        RecordingHandler boardHandler = new RecordingHandler(boardState);
        BoardRepository boardRepo = proxyFor(BoardRepository.class, boardHandler);

        var tagState = new java.util.HashMap<String, Object>();
        RecordingHandler tagHandler = new RecordingHandler(tagState);
        TagRepository tagRepo = proxyFor(TagRepository.class, tagHandler);

        var columnState = new java.util.HashMap<String, Object>();
        RecordingHandler columnHandler = new RecordingHandler(columnState);
        ColumnRepository columnRepo = proxyFor(ColumnRepository.class, columnHandler);

        var taskState = new java.util.HashMap<String, Object>();
        RecordingHandler taskHandler = new RecordingHandler(taskState);
        TaskRepository taskRepo = proxyFor(TaskRepository.class, taskHandler);

        InitialLoadingData loader = new InitialLoadingData(boardRepo, taskRepo, columnRepo, tagRepo);
        var runner = loader.init();

        // run the command line runner (simulates app start)
        runner.run();

        // verify no save/saveAll were invoked on any repo
        assertNull(boardState.get("saveCalled"));
        assertNull(boardState.get("saveAllCalled"));
        assertNull(tagState.get("saveAllCalled"));
        assertNull(columnState.get("saveAllCalled"));
        assertNull(taskState.get("saveAllCalled"));
    }

    @Test
    void init_inserts_whenBoardCountZero() throws Exception {
        // boardRepository.count() will return 0 -> inserts should happen (but via proxies, so safe)
        var boardState = new java.util.HashMap<String, Object>();
        boardState.put("countReturn", 0L);
        RecordingHandler boardHandler = new RecordingHandler(boardState);
        BoardRepository boardRepo = proxyFor(BoardRepository.class, boardHandler);

        var tagState = new java.util.HashMap<String, Object>();
        RecordingHandler tagHandler = new RecordingHandler(tagState);
        TagRepository tagRepo = proxyFor(TagRepository.class, tagHandler);

        var columnState = new java.util.HashMap<String, Object>();
        RecordingHandler columnHandler = new RecordingHandler(columnState);
        ColumnRepository columnRepo = proxyFor(ColumnRepository.class, columnHandler);

        var taskState = new java.util.HashMap<String, Object>();
        RecordingHandler taskHandler = new RecordingHandler(taskState);
        TaskRepository taskRepo = proxyFor(TaskRepository.class, taskHandler);

        InitialLoadingData loader = new InitialLoadingData(boardRepo, taskRepo, columnRepo, tagRepo);
        var runner = loader.init();

        // run the command line runner
        runner.run();

        // verify saves were invoked (through proxies)
        assertTrue(Boolean.TRUE.equals(tagState.get("saveAllCalled")), "tags should be saved when count == 0");
        assertTrue(Boolean.TRUE.equals(columnState.get("saveAllCalled")), "columns should be saved when count == 0");
        assertTrue(Boolean.TRUE.equals(taskState.get("saveAllCalled")), "tasks should be saved when count == 0");
        assertTrue(Boolean.TRUE.equals(boardState.get("saveCalled")) || Boolean.TRUE.equals(boardState.get("saveAllCalled")), "board should be saved when count == 0");
    }
}