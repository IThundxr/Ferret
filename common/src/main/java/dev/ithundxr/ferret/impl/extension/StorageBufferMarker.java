package dev.ithundxr.ferret.impl.extension;

public interface StorageBufferMarker {
	boolean ferret$isStorageBuffer();
	
	void ferret$markAsStorageBuffer();
	
	static boolean isStorageBuffer(Object o) {
		return ((StorageBufferMarker) o).ferret$isStorageBuffer();
	}
}
