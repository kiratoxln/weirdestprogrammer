package com.clumps.manager;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import com.google.gson.*;
import com.clumps.macro.Macro;
import com.clumps.Clumps;

public class MacroManager {
	private static final String MACROS_FOLDER = "clumps/macros";
	private Path macrosPath;
	private Map<String, Macro> loadedMacros = new HashMap<>();
	private Gson gson = new GsonBuilder().setPrettyPrinting().create();

	public void initialize() {
		try {
			macrosPath = Paths.get(MACROS_FOLDER);
			Files.createDirectories(macrosPath);
			loadAllMacros();
			Clumps.LOGGER.info("MacroManager initialized with {} macros", loadedMacros.size());
		} catch (IOException e) {
			Clumps.LOGGER.error("Failed to initialize MacroManager", e);
		}
	}

	public void loadAllMacros() {
		loadedMacros.clear();
		try {
			Files.list(macrosPath)
				.filter(path -> path.toString().endsWith(".macro"))
				.forEach(path -> {
					try {
						String name = path.getFileName().toString().replace(".macro", "");
						Macro macro = loadMacro(name);
						if (macro != null) {
							loadedMacros.put(name, macro);
						}
					} catch (Exception e) {
						Clumps.LOGGER.warn("Failed to load macro from {}", path, e);
					}
				});
		} catch (IOException e) {
			Clumps.LOGGER.error("Failed to load macros", e);
		}
	}

	public Macro loadMacro(String name) throws IOException {
		Path macroFile = macrosPath.resolve(name + ".macro");
		if (!Files.exists(macroFile)) {
			return null;
		}
		String json = Files.readString(macroFile);
		return gson.fromJson(json, Macro.class);
	}

	public void saveMacro(Macro macro) throws IOException {
		Path macroFile = macrosPath.resolve(macro.getName() + ".macro");
		String json = gson.toJson(macro);
		Files.writeString(macroFile, json);
		loadedMacros.put(macro.getName(), macro);
		Clumps.LOGGER.info("Saved macro: {}", macro.getName());
	}

	public void deleteMacro(String name) throws IOException {
		Path macroFile = macrosPath.resolve(name + ".macro");
		Files.deleteIfExists(macroFile);
		loadedMacros.remove(name);
		Clumps.LOGGER.info("Deleted macro: {}", name);
	}

	public void exportMacro(String name, Path exportPath) throws IOException {
		Macro macro = loadedMacros.get(name);
		if (macro == null) {
			throw new FileNotFoundException("Macro not found: " + name);
		}
		String json = gson.toJson(macro);
		Files.writeString(exportPath, json);
		Clumps.LOGGER.info("Exported macro: {} to {}", name, exportPath);
	}

	public void importMacro(Path importPath) throws IOException {
		String json = Files.readString(importPath);
		Macro macro = gson.fromJson(json, Macro.class);
		saveMacro(macro);
		Clumps.LOGGER.info("Imported macro: {}", macro.getName());
	}

	public Map<String, Macro> getLoadedMacros() {
		return new HashMap<>(loadedMacros);
	}

	public Macro getMacro(String name) {
		return loadedMacros.get(name);
	}

	public Path getMacrosPath() {
		return macrosPath;
	}
}